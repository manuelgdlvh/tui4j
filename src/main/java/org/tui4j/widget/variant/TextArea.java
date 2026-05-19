package org.tui4j.widget.variant;

import org.tui4j.Event;
import org.tui4j.ShellEvent;
import org.tui4j.Widget;
import org.tui4j.error.RenderError;
import org.tui4j.renderer.variant.BoxRenderer;
import org.tui4j.renderer.variant.TextRenderer;
import org.tui4j.support.Option;
import org.tui4j.widget.Color;
import org.tui4j.widget.Layout;
import org.tui4j.widget.Point;
import org.tui4j.widget.Size;

import java.util.List;
import java.util.function.Function;


public class TextArea<M> implements Widget<M> {


    private Option<String> title;
    private final String content;
    private Option<String> placeholder;

    private Option<Function<String, M>> onInput;
    private Option<Function<String, M>> onSubmit;


    private TextArea(final String content) {
        this.title = Option.none();
        this.content = content;
        this.placeholder = Option.none();
        this.onInput = Option.none();
        this.onSubmit = Option.none();
    }

    public static <M> TextArea<M> withContent(String value) {
        return new TextArea<>(value);
    }

    public TextArea<M> withTitle(String value) {
        this.title = Option.some(value);
        return this;
    }

    public TextArea<M> withPlaceHolder(String value) {

        this.placeholder = Option.some(value);
        return this;
    }

    public TextArea<M> onInput(Function<String, M> fn) {
        this.onInput = Option.some(fn);
        return this;
    }

    public TextArea<M> onSubmit(Function<String, M> fn) {
        this.onSubmit = Option.some(fn);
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
    public void draw(State.Tree tree, Layout layout) throws RenderError {

        //noinspection unchecked
        final State<M> state = (State<M>) tree.state();
        final Size size = layout.size();
        new BoxRenderer()
                .withColor(state.isFocused() ? Color.RED : Color.WHITE)
                .render(layout);


        if (this.title instanceof Option.Some<String>(String value)) {
            final Point titleOffset = Point.zero()
                    .moveRight((size.getColumns() - value.length()) / 2).unwrap();
            final Layout textLayout = layout.split(titleOffset, Size.of(1, value.length()).unwrap())
                    .unwrap();
            new TextRenderer(value)
                    .render(textLayout);
        }

        final String text = switch (this.title) {
            case Option.Some<String>(String value) when !value.isEmpty() -> value;
            case Option.Some<String> _, Option.None<String> _ -> switch (this.placeholder) {
                case Option.None<String> _ -> "";
                case Option.Some<String>(String value) -> value;
            };
        };

        final Point contentOffset = Point.zero()
                .moveRight().unwrap().moveDown().unwrap();
        final Layout contentLayout = layout.split(contentOffset, Size.of(size.getRows() - 2, size.getColumns() - 2).unwrap())
                .unwrap();
        new TextRenderer(text)
                .render(contentLayout);
    }

    @Override
    public Option<Event<M>> onShellEvent(State.Tree tree, ShellEvent event) {

        //noinspection unchecked
        final State<M> state = (State<M>) tree.state();
        if (!state.isFocused()) {
            return Option.none();
        }

        switch (event) {
            case ShellEvent.Exit _ -> {
            }
            case ShellEvent.KeyHit keyHit -> {

                switch (keyHit.key().type()) {
                    case CHAR -> {
                        if (this.onInput instanceof Option.Some<Function<String, M>>(Function<String, M> fn)) {
                            final String content = this.content.concat(keyHit.key().value().toString());
                            return Option.some(new Event.Update<>(fn.apply(content)));
                        }
                    }
                    case CONTROL -> {
                        switch (keyHit.key()) {
                            case ENTER -> {
                                if (this.onSubmit instanceof Option.Some<Function<String, M>>(Function<String, M> fn)) {
                                    return Option.some(new Event.Update<>(fn.apply(this.content)));
                                }
                            }
                            case BACKSPACE -> {
                                if (!this.content.isEmpty() && this.onInput instanceof Option.Some<Function<String, M>>(
                                        Function<String, M> fn
                                )) {
                                    final StringBuilder content = new StringBuilder(this.content);
                                    content.deleteCharAt(content.length() - 1);
                                    return Option.some(new Event.Update<>(fn.apply(content.toString())));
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
                return Option.some((Event<M>) Event.Redraw.INSTANCE);
            }
        }

        return Option.none();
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

