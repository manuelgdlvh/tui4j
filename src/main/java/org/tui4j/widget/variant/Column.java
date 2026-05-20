package org.tui4j.widget.variant;

import org.tui4j.Event;
import org.tui4j.ShellEvent;
import org.tui4j.Widget;
import org.tui4j.error.LayoutError;
import org.tui4j.renderer.variant.BoxRenderer;
import org.tui4j.support.Option;
import org.tui4j.support.Streams;
import org.tui4j.widget.*;

import java.util.ArrayList;
import java.util.List;


public class Column<M> implements Widget<M> {

    private final boolean border;
    private List<Widget<M>> children;

    private Column(final boolean border) {
        this.children = List.of();
        this.border = border;
    }


    public static <M> Column<M> instance() {
        return new Column<>(false);
    }

    public static <M> Column<M> bordered() {
        return new Column<>(true);
    }

    public Column<M> withChild(final Widget<M> child) {

        if (this.children.isEmpty()) {
            this.children = new ArrayList<>();
        }

        this.children.add(child);
        return this;
    }


    public static class State implements org.tui4j.widget.State {
        private static final State INSTANCE = new State();
    }


    @Override
    public void draw(State.Tree tree, Layout layout) throws LayoutError {

        final Size size = layout.size();
        final Point topLeftPoint = Point.zero();
        if (this.border) {
            new BoxRenderer()
                    .withColor(Color.WHITE)
                    .render(layout);
        }

        if (this.children.isEmpty()) {
            return;
        }

        final Size assignedWidgetSize = Size.of((size.getRows() - 2) / this.children.size(), size.getColumns() - 2).unwrap();
        Point origin = topLeftPoint.moveRight()
                .andThen(Point::moveDown).unwrap();
        for (int childIdx = 0; childIdx < this.children.size(); childIdx++) {
            final Widget<M> widget = this.children.get(childIdx);
            final State.Tree childTree = tree.children().get(childIdx);

            final Layout assignedLayout = layout.split(origin, assignedWidgetSize)
                    .unwrap();
            final Layout childLayout = widget.adjust(assignedLayout);
            widget.draw(childTree, childLayout);

            origin = origin.moveDown(assignedWidgetSize.getRows()).unwrap();
        }
    }

    @Override
    public Option<Event<M>> onShellEvent(State.Tree tree, ShellEvent event) {

        switch (event) {
            case ShellEvent.Exit _, ShellEvent.KeyHit _ -> {
                return Streams.zip(tree.children(), this.children, (treeChild, widget) -> widget.onShellEvent(treeChild, event))
                        .filter(Option::isSome)
                        .findFirst()
                        .orElse(Option.none());
            }
            case ShellEvent.WindowResize _ -> {
                //noinspection unchecked
                return Option.some((Event<M>) Event.Redraw.INSTANCE);
            }
        }
    }

    @Override
    public State.Tree tree() {
        final Class<?> id = this.getClass();
        final List<State.Tree> childrenTree = this.children.stream()
                .map(Widget::tree)
                .toList();
        return new State.Tree(id, State.INSTANCE, childrenTree);
    }

    @Override
    public Layout adjust(Layout layout) throws LayoutError {
        return layout;
    }

    @Override
    public org.tui4j.widget.State state() {
        return State.INSTANCE;
    }

    @Override
    public Class<?> id() {
        return this.getClass();
    }

    @Override
    public List<Widget<M>> children() {
        return this.children;
    }

}

