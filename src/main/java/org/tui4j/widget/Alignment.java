package org.tui4j.widget;

public sealed interface Alignment {


    enum Vertical implements Alignment {
        TOP,
        CENTER,
        BOTTOM
    }

    enum Horizontal implements Alignment {
        LEFT,
        CENTER,
        RIGHT
    }

}
