package org.tui4j.error;

public abstract sealed class RenderError extends Exception {

    public static final class PointOutOfBounds extends RenderError {

        private final int rowIdx;
        private final int columnIdx;

        public PointOutOfBounds(int rowIdx, int columnIdx) {
            this.rowIdx = rowIdx;
            this.columnIdx = columnIdx;
        }
    }

    public static final class InvalidLayoutSize extends RenderError {

        public InvalidLayoutSize() {
        }
    }
}
