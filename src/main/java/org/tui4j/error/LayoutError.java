package org.tui4j.error;

public abstract sealed class LayoutError extends Exception {

    public static final class PointOutOfBounds extends LayoutError {

        private final int rowIdx;
        private final int columnIdx;

        public PointOutOfBounds(int rowIdx, int columnIdx) {
            this.rowIdx = rowIdx;
            this.columnIdx = columnIdx;
        }
    }

    public static final class InvalidSize extends LayoutError {

        public InvalidSize() {
        }
    }
}
