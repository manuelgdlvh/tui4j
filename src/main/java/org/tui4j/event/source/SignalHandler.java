package org.tui4j.event.source;

import org.jline.terminal.Terminal;
import org.tui4j.ShellEvent;
import org.tui4j.event.EventStream;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class SignalHandler implements Terminal.SignalHandler, EventStream.Source {

    private final BlockingQueue<ShellEvent> signalShellEvents = new LinkedBlockingQueue<>();

    @Override
    public void handle(Terminal.Signal signal) {

        switch (signal) {
            case INFO, CONT -> {
            }
            case INT, QUIT, TSTP -> this.signalShellEvents.add(ShellEvent.Exit.INSTANCE);
            case WINCH -> this.signalShellEvents.add(ShellEvent.WindowResize.INSTANCE);
        }

    }

    @Override
    public ShellEvent poll() throws InterruptedException {
        return signalShellEvents.take();
    }
}
