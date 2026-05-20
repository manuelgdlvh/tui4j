package org.tui4j.widget.variant;

import org.tui4j.Event;
import org.tui4j.ShellEvent;
import org.tui4j.Widget;
import org.tui4j.error.LayoutError;
import org.tui4j.renderer.variant.BoxRenderer;
import org.tui4j.renderer.variant.TextRenderer;
import org.tui4j.support.Option;
import org.tui4j.widget.*;

import java.util.List;
import java.util.function.Function;


public class TextArea<M> implements Widget<M> {

    private static final int MIN_HEIGHT_SIZE = 3;


    private Option<String> title;
    private Option<Alignment.Horizontal> titleAlignment;

    private final String content;
    private Option<String> placeholder;

    private Option<Integer> height;
    private Option<Integer> width;

    private Option<Function<String, M>> onInput;
    private Option<Function<String, M>> onSubmit;


    private TextArea(final String content) {
        this.title = Option.none();
        this.titleAlignment = Option.none();

        this.content = content;
        this.placeholder = Option.none();
        this.onInput = Option.none();
        this.onSubmit = Option.none();
        this.height = Option.none();
        this.width = Option.none();
    }

    public static <M> TextArea<M> withContent(String value) {
        return new TextArea<>(value);
    }

    public TextArea<M> withTitle(String value) {
        this.title = Option.some(value);
        return this;
    }

    public TextArea<M> withTitle(String value, Alignment.Horizontal alignment) {
        this.title = Option.some(value);
        this.titleAlignment = Option.some(alignment);
        return this;
    }

    public TextArea<M> withPlaceHolder(String value) {
        this.placeholder = Option.some(value);
        return this;
    }

    public TextArea<M> withHeight(final int height) {
        this.height = Option.some(Math.max(MIN_HEIGHT_SIZE, height));
        return this;
    }

    public TextArea<M> withWidth(final int width) {
        if (width > 0) {
            this.width = Option.some(width);
        }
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
    public void draw(State.Tree tree, Layout layout) throws LayoutError {

        //noinspection unchecked
        final State<M> state = (State<M>) tree.state();
        new BoxRenderer()
                .withColor(state.isFocused() ? Color.RED : Color.WHITE)
                .render(layout);

        if (this.title instanceof Option.Some<String>(String value)) {
            final Point titleOffset = Point.zero().moveRight().unwrap();
            final Layout textLayout = Size.of(1, layout.size().getColumns() - 1)
                    .andThen(textSize -> layout.split(titleOffset, textSize))
                    .unwrap();
            new TextRenderer(value)
                    .withAlignment(this.titleAlignment.orElse(Alignment.Horizontal.CENTER))
                    .render(textLayout);
        }

        final String text = switch (this.content) {
            case String value when !value.isEmpty() -> value;
            case String _ -> switch (this.placeholder) {
                case Option.None<String> _ -> "";
                case Option.Some<String>(String value) -> value;
            };
        };

        final Point contentOffset = Point.zero()
                .moveRight().andThen(Point::moveDown)
                .unwrap();
        final Layout contentLayout = Size.of(layout.size().getRows() - 2, layout.size().getColumns() - 2)
                .andThen(contentSize -> layout.split(contentOffset, contentSize))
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
    public Layout adjust(Layout layout) throws LayoutError {
        final Size layoutSize = layout.size();
        // TODO: support percentage?
        final int height = Math.min(layoutSize.getRows(), this.height.orElse(layoutSize.getRows()));
        final int width = Math.min(layoutSize.getColumns(), this.width.orElse(layoutSize.getColumns()));
        return layout.constrained(Size.of(height, width).unwrap());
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

