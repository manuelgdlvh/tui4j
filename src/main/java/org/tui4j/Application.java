package org.tui4j;

public interface Application<M> {

    Widget view();

    void update(M message);
}
