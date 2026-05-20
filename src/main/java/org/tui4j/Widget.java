package org.tui4j;

import org.tui4j.error.LayoutError;
import org.tui4j.support.Option;
import org.tui4j.widget.State;
import org.tui4j.widget.Layout;

import java.util.List;

public interface Widget<M> {

    void draw(State.Tree tree, Layout layout) throws LayoutError;

    Option<Event<M>> onShellEvent(State.Tree tree, ShellEvent event);

    State.Tree tree();

    Layout adjust(Layout layout) throws LayoutError;

    State state();

    Class<?> id();

    List<Widget<M>> children();

}
