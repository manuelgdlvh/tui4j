package org.tui4j.widget.core;

public record Point(int rowIdx, int columnIdx) {

    public Point {
        if (rowIdx < 0 || columnIdx < 0) {
            throw new IllegalArgumentException();
        }
    }

    public Point moveRight(final int movements) {
        return new Point(this.rowIdx, this.columnIdx + movements);
    }

    public Point moveRight() {
        return this.moveRight(1);
    }

    public Point moveLeft() {
        return new Point(this.rowIdx, this.columnIdx - 1);
    }

    public Point moveUp() {
        return new Point(this.rowIdx - 1, this.columnIdx);
    }

    public Point moveDown(final int movements) {
        return new Point(this.rowIdx + movements, this.columnIdx);
    }

    public Point moveDown() {
        return this.moveDown(1);
    }
}
