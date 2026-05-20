package org.tui4j.widget;

import org.tui4j.error.LayoutError;
import org.tui4j.support.Result;

import java.util.Arrays;

public record Layout(
        Cell[][] matrix,
        Point offset,
        Size size
) {


    public record Cell(Color color, char value) {

    }


    public static Layout empty(final Size size) {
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

    public Result<Result.Void, LayoutError.PointOutOfBounds> setPoint(final Point point, final Cell cell) {

        final int rowIdx = this.offset.rowIdx() + point.rowIdx();
        final int columnIdx = this.offset.columnIdx() + point.columnIdx();
        if (rowIdx >= matrix.length || columnIdx >= matrix[0].length) {
            return Result.err(new LayoutError.PointOutOfBounds(point.rowIdx(), point.columnIdx()));
        }

        this.matrix[rowIdx][columnIdx] = cell;
        return Result.empty();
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


    public Result<Layout, LayoutError> split(Point topLeft, Size size) {

        // TODO: Probably do this with map_err conversions and so on
        final Result<Point, LayoutError.PointOutOfBounds> offset = Point.of(
                this.offset.rowIdx() + topLeft.rowIdx(),
                this.offset.columnIdx() + topLeft.columnIdx()
        );
        switch (offset) {
            case Result.Err<Point, LayoutError.PointOutOfBounds>(var error) -> {
                return Result.err(error);
            }
            case Result.Ok<Point, LayoutError.PointOutOfBounds>(Point value) -> {
                if (value.rowIdx() + size.getRows() > matrix.length || value.columnIdx() + size.getColumns() > matrix[0].length) {
                    return Result.err(new LayoutError.InvalidSize());
                }

                return Result.ok(new Layout(
                        this.matrix,
                        value,
                        size
                ));
            }
        }
    }

    public Layout constrained(Size size) {
        return new Layout(
                this.matrix,
                this.offset,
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
