package org.tui4j;


import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.InfoCmp;
import org.tui4j.event.EventStream;
import org.tui4j.event.source.KeyReader;
import org.tui4j.event.source.SignalHandler;
import org.tui4j.key.Key;
import org.tui4j.widget.Layout;
import org.tui4j.widget.NavMap;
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
        final NavMap navMap = new NavMap(tree);

        this.draw(tree, view);
        while (!Thread.currentThread().isInterrupted()) {

            final ShellEvent shellEvent = this.eventSink.poll();
            switch (shellEvent) {
                case ShellEvent.Exit _ -> {
                    return;
                }
                case ShellEvent.KeyHit keyHit when keyHit.key().equals(Key.TAB) -> navMap.move();
                case ShellEvent.KeyHit keyHit when keyHit.key().equals(Key.ESC) -> navMap.jumpUp();
                case ShellEvent.KeyHit _, ShellEvent.WindowResize _ -> {
                    final Event<M> event = view.onShellEvent(tree, shellEvent);
                    if (event == null) {
                        continue;
                    }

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

            this.draw(tree, view);
        }
    }


    public void draw(final State.Tree tree, final Widget<M> view) {

        final Layout layout = Layout.empty(this.terminal.getSize());
        view.draw(tree, layout);

        final PrintWriter writer = this.terminal.writer();

        this.terminal.puts(InfoCmp.Capability.cursor_invisible);
        this.terminal.puts(InfoCmp.Capability.cursor_home);

        writer.write(layout.frame());
        writer.flush();
        this.terminal.puts(InfoCmp.Capability.cursor_visible);
    }


}
