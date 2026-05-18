package org.tui4j;


public sealed interface Event<M>{



    record Update<M>(M message) implements Event<M> {

    }

    record Redraw<M>() implements Event<M> {
        public static final Redraw<?> INSTANCE = new Redraw<>();
    }
}
