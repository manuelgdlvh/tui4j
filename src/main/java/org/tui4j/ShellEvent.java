package org.tui4j;

import org.tui4j.key.Key;

public sealed interface ShellEvent {

    record KeyHit(Key key) implements ShellEvent {

    }

    record WindowResize() implements ShellEvent {
        public static final WindowResize INSTANCE = new WindowResize();
    }

    record Exit() implements ShellEvent {
        public static final Exit INSTANCE = new Exit();
    }
}
