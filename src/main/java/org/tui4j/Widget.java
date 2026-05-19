package org.tui4j;

import org.tui4j.error.RenderError;
import org.tui4j.support.Option;
import org.tui4j.widget.State;
import org.tui4j.widget.Layout;

import java.util.List;

public interface Widget<M> {

    void draw(State.Tree tree, Layout layout) throws RenderError;

    Option<Event<M>> onShellEvent(State.Tree tree, ShellEvent event);

    State.Tree tree();

    State state();

    Class<?> id();

    List<Widget<M>> children();

}
