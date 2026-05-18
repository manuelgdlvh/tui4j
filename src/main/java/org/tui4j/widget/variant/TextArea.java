package org.tui4j.widget.variant;

import org.jline.terminal.Size;
import org.tui4j.Event;
import org.tui4j.ShellEvent;
import org.tui4j.Widget;
import org.tui4j.renderer.variant.BoxRenderer;
import org.tui4j.renderer.variant.TextRenderer;
import org.tui4j.widget.Color;
import org.tui4j.widget.Layout;
import org.tui4j.widget.Point;
import org.tui4j.widget.State;

import java.util.List;
import java.util.function.Function;


public class TextArea<M> implements Widget<M> {


    private String title = "";
    private String content = "";

    // TODO: Add Option
    private Function<String, M> onInput = null;
    private Function<String, M> onSubmit = null;


    public TextArea<M> withTitle(String value) {
        if (value != null) {
            this.title = value;
        }
        return this;
    }

    public TextArea<M> withContent(String value) {
        if (value != null) {
            this.content = value;
        }
        return this;
    }

    public TextArea<M> onInput(Function<String, M> fn) {
        this.onInput = fn;
        return this;
    }

    public TextArea<M> onSubmit(Function<String, M> fn) {
        this.onSubmit = fn;
        return this;
    }


    public static class State<M> implements org.tui4j.widget.State.Focusable {

        private boolean focus = false;
        private int cursorPosition = 0;


        @Override
        public boolean isFocused() {
            return this.focus;
        }

        @Override
        public void focus() {
            this.focus = true;

        }

        @Override
        public void unfocus() {
            this.focus = false;
        }
    }


    @Override
    public void draw(State.Tree tree, Layout layout) {

        //noinspection unchecked
        final State<M> state = (State<M>) tree.state();
        final Size size = layout.size();
        new BoxRenderer()
                .withColor(state.isFocused() ? Color.RED : Color.WHITE)
                .render(layout);

        final Point titleOffset = Point.zero()
                .moveRight((size.getColumns() - this.title.length()) / 2);
        final Layout textLayout = layout.split(titleOffset, Size.of(this.title.length(), 1));
        new TextRenderer(this.title)
                .render(textLayout);

        final Point contentOffset = Point.zero()
                .moveRight().moveDown();
        final Layout contentLayout = layout.split(contentOffset, Size.of(size.getColumns() - 2, size.getRows() - 2));
        new TextRenderer(this.content)
                .render(contentLayout);

    }

    @Override
    public Event<M> onShellEvent(State.Tree tree, ShellEvent event) {

        //noinspection unchecked
        final State<M> state = (State<M>) tree.state();
        if (!state.isFocused()) {
            return null;
        }

        switch (event) {
            case ShellEvent.Exit _ -> {
            }
            case ShellEvent.KeyHit keyHit -> {

                switch (keyHit.key().type()) {
                    case CHAR -> {
                        if (this.onInput != null) {
                            final String content = this.content.concat(keyHit.key().value().toString());
                            return new Event.Update<>(this.onInput.apply(content));
                        }
                    }
                    case CONTROL -> {
                        switch (keyHit.key()) {
                            case ENTER -> {
                                if (this.onSubmit != null) {
                                    return new Event.Update<>(this.onSubmit.apply(this.content));
                                }

                            }
                            case BACKSPACE -> {
                                if (!this.content.isEmpty() && this.onInput != null) {
                                    final StringBuilder content = new StringBuilder(this.content);
                                    content.deleteCharAt(content.length() - 1);
                                    return new Event.Update<>(this.onInput.apply(content.toString()));
                                }

                            }
                            default -> {

                            }
                        }
                    }
                }
            }
            case ShellEvent.WindowResize _ -> {
                //noinspection unchecked
                return (Event<M>) Event.Redraw.INSTANCE;
            }
        }

        return null;
    }

    @Override
    public State.Tree tree() {
        final Class<?> id = this.getClass();
        final State<M> state = new State<>();
        return new State.Tree(id, state, List.of());
    }

    @Override
    public org.tui4j.widget.State state() {
        return new State<>();
    }

    @Override
    public Class<?> id() {
        return this.getClass();
    }

    @Override
    public List<Widget<M>> children() {
        return List.of();
    }

}

