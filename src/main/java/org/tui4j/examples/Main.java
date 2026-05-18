package org.tui4j.examples;


import org.tui4j.Application;
import org.tui4j.Runner;
import org.tui4j.Widget;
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

            private String fieldText = "Heey";

            @Override
            public Widget<Message> view() {

                final Row<Message> root = new Row<Message>()
                        .withBorder(false)
                        .withChild(new TextArea<Message>()
                                .withTitle("Text Input 1")
                                .withContent(this.fieldText)
                                .onInput(Message.TextChanged::new))
                        .withChild(new TextArea<Message>()
                                .withTitle("Text Input 2")
                                .withContent(this.fieldText));

                if (this.fieldText.isEmpty()) {
                    root.withChild(new TextArea<Message>()
                            .withTitle("Text Input 3")
                            .withContent(this.fieldText));
                }
                return root;

            }

            @Override
            public void update(Message message) {
                switch (message) {
                    case Message.TextChanged textChanged -> this.fieldText = textChanged.value;
                }
            }
        };

        final Runner<Message> runner = new Runner<>(application);
        runner.run();
    }
}
