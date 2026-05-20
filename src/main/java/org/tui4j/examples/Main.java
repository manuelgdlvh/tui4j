package org.tui4j.examples;


import org.tui4j.Application;
import org.tui4j.Runner;
import org.tui4j.Widget;
import org.tui4j.widget.Alignment;
import org.tui4j.widget.variant.Column;
import org.tui4j.widget.variant.Row;
import org.tui4j.widget.variant.TextArea;

import java.io.IOException;


public class Main {

    public sealed interface Message {

        record TextChanged(String value) implements Message {

        }
    }


    static void main(String[] args) throws IOException, InterruptedException {


        final Application<Message> application = new Application<>() {

            private String content = "Heey";

            @Override
            public Widget<Message> view() {
                return Row.<Message>bordered()
                        .withChild(Column.bordered())
                        .withChild(Column.<Message>bordered()
                                .withChild(TextArea.<Message>withContent(this.content)
                                        .withTitle("Text Area", Alignment.Horizontal.LEFT)
                                        .withHeight(1)
                                        .onInput(Message.TextChanged::new))
                                .withChild(TextArea.<Message>withContent(this.content)
                                        .withTitle("Text Area", Alignment.Horizontal.CENTER)
                                        .withHeight(4)
                                        .onInput(Message.TextChanged::new))
                                .withChild(TextArea.<Message>withContent(this.content)
                                        .withTitle("Text Area", Alignment.Horizontal.RIGHT)
                                        .withHeight(5)
                                        .onInput(Message.TextChanged::new)));

            }

            @Override
            public void update(Message message) {
                switch (message) {
                    case Message.TextChanged(String val) -> this.content = val;
                }
            }
        };

        final Runner<Message> runner = new Runner<>(application);
        runner.run();
    }
}
