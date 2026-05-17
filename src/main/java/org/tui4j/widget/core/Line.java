package org.tui4j.widget.core;

public sealed interface Line {


    Point origin();
    int size();


    record Vertical(Point origin, int size) implements Line {
        public Vertical {
            if (size <= 0) {
                throw new IllegalArgumentException();
            }
        }
    }


    record Horizontal(Point origin, int size) implements Line {
        public Horizontal {
            if (size <= 0) {
                throw new IllegalArgumentException();
            }
        }
    }


}
