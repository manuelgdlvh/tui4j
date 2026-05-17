package org.tui4j;

import org.tui4j.key.Key;

public sealed interface Event {

    record KeyHit(Key key) implements Event {

    }

    record WindowResize() implements Event {
        public static final WindowResize INSTANCE = new WindowResize();
    }

    record Exit() implements Event {
        public static final Exit INSTANCE = new Exit();
    }
}
