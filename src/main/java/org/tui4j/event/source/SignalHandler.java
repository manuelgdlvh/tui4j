package org.tui4j.event.source;

import org.jline.terminal.Terminal;
import org.tui4j.Event;
import org.tui4j.event.EventStream;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class SignalHandler implements Terminal.SignalHandler, EventStream.Source {

    private final BlockingQueue<Event> signalEvents = new LinkedBlockingQueue<>();

    @Override
    public void handle(Terminal.Signal signal) {

        switch (signal) {
            case INFO, CONT -> {
            }
            case INT, QUIT, TSTP -> this.signalEvents.add(Event.Exit.INSTANCE);
            case WINCH -> this.signalEvents.add(Event.WindowResize.INSTANCE);
        }

    }

    @Override
    public Event poll() throws InterruptedException {
        return signalEvents.take();
    }
}
