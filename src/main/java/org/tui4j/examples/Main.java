package org.tui4j.examples;


import org.tui4j.Application;
import org.tui4j.Runner;
import org.tui4j.Widget;
import org.tui4j.widget.variant.Column;
import org.tui4j.widget.variant.Row;
import org.tui4j.widget.variant.TextArea;

import java.io.IOException;
import java.util.function.Function;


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


                return Row.<Message>instance()
                        .withChild(Column.instance())
                        .withChild(Column.<Message>instance()
                                .withChild(Row.instance())
                                .withChild(Row.<Message>instance()
                                        .withChild(TextArea.<Message>withContent(this.fieldText)
                                                .withTitle(this.fieldText)
                                                .onInput(Message.TextChanged::new)))
                                .withChild(Row.instance()))
                        .withChild(Column.instance());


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
