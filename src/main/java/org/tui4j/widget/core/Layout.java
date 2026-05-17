package org.tui4j.widget.core;

import org.jline.terminal.Size;

import java.util.Arrays;

public record Layout(
        char[][] matrix,
        Point offset,
        Size size
) {

    public static Layout empty(final Size size) {

        if (size.getRows() <= 0 || size.getColumns() <= 0) {
            throw new IllegalArgumentException();
        }

        final char[][] matrix = new char[size.getRows()][size.getColumns()];
        for (int rowIdx = 0; rowIdx < size.getRows(); rowIdx++) {
            Arrays.fill(matrix[rowIdx], ' ');
        }

        final Point offset = new Point(0, 0);
        return new Layout(
                matrix,
                offset,
                size
        );
    }

    public void setPoint(final Point point, final char value) {

        final int rowIdx = this.offset.rowIdx() + point.rowIdx();
        final int columnIdx = this.offset.columnIdx() + point.columnIdx();
        if (rowIdx >= matrix.length || columnIdx >= matrix[0].length) {
            throw new IllegalArgumentException();
        }

        this.matrix[rowIdx][columnIdx] = value;
    }

    public void setLine(final Line line, final char value) {

        final Point origin = line.origin();
        for (int i = 0; i < line.size(); i++) {
            final Point point = switch (line) {
                case Line.Horizontal _ -> new Point(origin.rowIdx(), origin.columnIdx() + i);
                case Line.Vertical _ -> new Point(origin.rowIdx() + i, origin.columnIdx());
            };

            this.setPoint(point, value);
        }

    }


    public Layout split(Point topLef, Size size) {

        if (size.getRows() <= 0 || size.getColumns() <= 0) {
            throw new IllegalArgumentException();
        }

        final Point offset = new Point(
                this.offset.rowIdx() + topLef.rowIdx(),
                this.offset.columnIdx() + topLef.columnIdx()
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

        for (int rowIdx = 0; rowIdx < this.size.getRows(); rowIdx++) {
            frame.append(
                    this.matrix[this.offset.rowIdx() + rowIdx],
                    this.offset.columnIdx(),
                    this.size.getColumns()
            );
        }

        return frame.toString();
    }

    public Size size() {
        return this.size;
    }

}
