package org.tui4j;


import org.tui4j.widget.Column;
import org.tui4j.widget.Row;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) throws IOException, InterruptedException {


        final Application<String> application = new Application<>() {
            @Override
            public Widget view() {

                return new Column()
                        .withBorder(false)
                        .withChild(new Row())
                        .withChild(new Row()
                                .withBorder(false)
                                .withChild(new Row())
                                .withChild(new Row()));

            }

            @Override
            public void update(String message) {

            }
        };


        final Runner<String> runner = new Runner<>(application);
        runner.run();


    }
}
