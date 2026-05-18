package org.tui4j.widget;

import org.jline.terminal.Size;

import java.util.Arrays;

public record Layout(
        Cell[][] matrix,
        Point offset,
        Size size
) {


    public record Cell(Color color, char value) {

    }


    public static Layout empty(final Size size) {

        if (size.getRows() <= 0 || size.getColumns() <= 0) {
            throw new IllegalArgumentException();
        }

        final Cell[][] matrix = new Cell[size.getRows()][size.getColumns()];
        for (int rowIdx = 0; rowIdx < size.getRows(); rowIdx++) {
            Arrays.fill(matrix[rowIdx], new Cell(Color.WHITE, ' '));
        }

        final Point offset = Point.zero();
        return new Layout(
                matrix,
                offset,
                size
        );
    }

    public void setPoint(final Point point, final Cell cell) {

        final int rowIdx = this.offset.rowIdx() + point.rowIdx();
        final int columnIdx = this.offset.columnIdx() + point.columnIdx();
        if (rowIdx >= matrix.length || columnIdx >= matrix[0].length) {
            throw new IllegalArgumentException();
        }

        this.matrix[rowIdx][columnIdx] = cell;
    }

    public void setLine(final Line line, final Cell cell) {

        final Point origin = line.origin();
        for (int i = 0; i < line.size(); i++) {
            final Point point = switch (line) {
                case Line.Horizontal _ -> new Point(origin.rowIdx(), origin.columnIdx() + i);
                case Line.Vertical _ -> new Point(origin.rowIdx() + i, origin.columnIdx());
            };

            this.setPoint(point, cell);
        }

    }


    public Layout split(Point topLeft, Size size) {

        if (size.getRows() <= 0 || size.getColumns() <= 0) {
            throw new IllegalArgumentException();
        }

        final Point offset = new Point(
                this.offset.rowIdx() + topLeft.rowIdx(),
                this.offset.columnIdx() + topLeft.columnIdx()
        );

        if (offset.rowIdx() + size.getRows() > matrix.length || offset.columnIdx() + size.getColumns() > matrix[0].length) {
            throw new IllegalArgumentException();
        }

        return new Layout(
                this.matrix,
                offset,
                size
        );
    }


    public String frame() {
        final StringBuilder frame = new StringBuilder(
                this.size.getRows() * this.size.getColumns()
        );

        for (int rowIdx = this.offset.rowIdx(); rowIdx < this.offset.rowIdx() + this.size.getRows(); rowIdx++) {
            for (int columnIdx = this.offset.columnIdx(); columnIdx < this.offset.columnIdx() + this.size.getColumns(); columnIdx++) {
                final Cell cell = this.matrix[rowIdx][columnIdx];
                frame.append(cell.color.code())
                        .append(cell.value)
                        .append("\u001B[0m");
            }
        }

        return frame.toString();
    }

    public Size size() {
        return this.size;
    }

}
