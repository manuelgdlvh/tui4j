package org.tui4j;


import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.InfoCmp;
import org.tui4j.event.EventStream;
import org.tui4j.event.source.KeyReader;
import org.tui4j.event.source.SignalHandler;
import org.tui4j.widget.core.Layout;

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
        this.draw();
        while (!Thread.currentThread().isInterrupted()) {

            final Event event = this.eventSink.poll();
            switch (event) {
                case Event.KeyHit keyHit -> {

                    // Add listeners of this event?

                }
                case Event.WindowResize windowResize -> this.draw();
                case Event.Exit exit -> {
                    return;
                }
            }
        }
    }


    public void draw() {

        final Layout layout = Layout.empty(this.terminal.getSize());
        this.app.view().render(layout);

        final PrintWriter writer = this.terminal.writer();

        this.terminal.puts(InfoCmp.Capability.cursor_invisible);
        this.terminal.puts(InfoCmp.Capability.cursor_home);

        writer.write(layout.frame());
        writer.flush();
        this.terminal.puts(InfoCmp.Capability.cursor_visible);
    }


}
