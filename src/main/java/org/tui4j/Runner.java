package org.tui4j;


import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.InfoCmp;
import org.tui4j.error.RenderError;
import org.tui4j.event.EventStream;
import org.tui4j.event.source.KeyReader;
import org.tui4j.event.source.SignalHandler;
import org.tui4j.key.Key;
import org.tui4j.support.Option;
import org.tui4j.support.Result;
import org.tui4j.widget.Layout;
import org.tui4j.widget.NavMap;
import org.tui4j.widget.Size;
import org.tui4j.widget.State;

import java.io.IOException;
import java.io.PrintWriter;

public final class Runner<M> {

    private final EventStream eventSink = new EventStream();
    private final Terminal terminal;
    private final SignalHandler signalHandler = new SignalHandler();

    private final Application<M> app;

    public Runner(final Application<M> app) throws IOException {
        this.app = app;
        this.terminal = TerminalBuilder.builder()
                .system(true)
                .signalHandler(this.signalHandler)
                .build();
        this.addEventSources();
    }

    private void addEventSources() {
        this.eventSink.addSource(new KeyReader(this.terminal.reader()));
        this.eventSink.addSource(this.signalHandler);
    }

    public void run() throws InterruptedException {
        this.terminal.enterRawMode();

        Widget<M> view = this.app.view();
        final State.Tree tree = view.tree();
        final NavMap navMap = NavMap.from(tree);

        this.draw(tree, view);
        while (!Thread.currentThread().isInterrupted()) {

            final ShellEvent shellEvent = this.eventSink.poll();
            switch (shellEvent) {
                case ShellEvent.Exit _ -> {
                    return;
                }
                case ShellEvent.KeyHit(Key key) when key.equals(Key.TAB) -> navMap.rotate();
                case ShellEvent.KeyHit(Key key) when key.equals(Key.ESC) -> navMap.jumpUp();
                case ShellEvent.KeyHit _, ShellEvent.WindowResize _ -> {
                    switch (view.onShellEvent(tree, shellEvent)) {
                        case Option.None<Event<M>> _ -> {
                            continue;
                        }
                        case Option.Some<Event<M>>(Event<M> event) -> {
                            switch (event) {
                                case Event.Update<M> update -> {
                                    this.app.update(update.message());
                                    view = this.app.view();
                                    if (tree.reconcile(view)) {
                                        navMap.reconcile(tree);
                                    }
                                }
                                case Event.Redraw<M> _ -> {
                                }
                            }
                        }
                    }
                }
            }

            this.draw(tree, view);
        }
    }


    public void draw(final State.Tree tree, final Widget<M> view) {

        final PrintWriter writer = this.terminal.writer();

        this.terminal.puts(InfoCmp.Capability.cursor_invisible);
        this.terminal.puts(InfoCmp.Capability.cursor_home);

        switch (Size.of(this.terminal.getRows(), this.terminal.getColumns())) {
            case Result.Err<Size, RenderError.InvalidLayoutSize> _ -> {
                return;
            }
            case Result.Ok<Size, RenderError.InvalidLayoutSize>(Size size) -> {
                final Layout layout = Layout.empty(size);
                if (Result.catching(RenderError.class, () -> view.draw(tree, layout)).isErr()) {
                    final Layout emptyLayout = Layout.empty(size);
                    writer.write(emptyLayout.frame());
                } else {
                    writer.write(layout.frame());
                }

            }
        }

        writer.flush();
        this.terminal.puts(InfoCmp.Capability.cursor_visible);
    }


}
