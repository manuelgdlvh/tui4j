package org.tui4j;

public interface Application<M> {

    Widget<M> view();

    void update(M message);
}
