package org.tui4j.widget.variant;

import org.jline.terminal.Size;
import org.tui4j.Event;
import org.tui4j.ShellEvent;
import org.tui4j.Widget;
import org.tui4j.renderer.variant.BoxRenderer;
import org.tui4j.widget.Color;
import org.tui4j.widget.Layout;
import org.tui4j.widget.Point;
import org.tui4j.widget.State;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;


// TODO: Check all type safe places where think about and maybe box with Direction for children's?
public class Row<M> implements Widget<M> {


    // TODO: Maybe Style's? and Border be one of them
    private boolean border;
    private List<Widget<M>> children;

    public Row() {
        this.children = List.of();
        this.border = true;
    }


    public static class State implements org.tui4j.widget.State {
        private static final State INSTANCE = new State();
    }


    public Row<M> withBorder(final boolean value) {
        this.border = value;
        return this;
    }

    public Row<M> withChild(final Widget<M> child) {

        if (this.children.isEmpty()) {
            this.children = new ArrayList<>();
        }

        this.children.add(child);
        return this;
    }

    @Override
    public void draw(State.Tree tree, Layout layout) {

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

        final Size remainingSize = Size.of(size.getColumns() - 2, size.getRows() - 2);
        final Size sizePerWidget = Size.of(remainingSize.getColumns() / this.children.size(), remainingSize.getRows());
        Point origin = topLeftPoint.moveRight()
                .moveDown();
        for (int childIdx = 0; childIdx < this.children.size(); childIdx++) {
            final Widget<M> widget = this.children.get(childIdx);
            final State.Tree childTree = tree.children().get(childIdx);

            final Layout childLayout = layout.split(origin, sizePerWidget);
            widget.draw(childTree, childLayout);

            origin = origin.moveRight(sizePerWidget.getColumns());
        }
    }

    @Override
    public Event<M> onShellEvent(State.Tree tree, ShellEvent event) {
        switch (event) {
            case ShellEvent.Exit _, ShellEvent.KeyHit _ -> {
                final List<State.Tree> treeChildren = tree.children();
                return IntStream.range(0, this.children.size()).boxed()
                        .map(childIdx -> {
                            final Widget<M> view = children.get(childIdx);
                            final State.Tree treeChild = treeChildren.get(childIdx);
                            return view.onShellEvent(treeChild, event);
                        })
                        .filter(Objects::nonNull)
                        .findFirst()
                        .orElse(null);
            }
            case ShellEvent.WindowResize windowResize -> {
                //noinspection unchecked
                return (Event<M>) Event.Redraw.INSTANCE;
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
