package org.tui4j.widget;

import org.tui4j.error.RenderError;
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

    public Result<Result.Void, RenderError.PointOutOfBounds> setPoint(final Point point, final Cell cell) {

        final int rowIdx = this.offset.rowIdx() + point.rowIdx();
        final int columnIdx = this.offset.columnIdx() + point.columnIdx();
        if (rowIdx >= matrix.length || columnIdx >= matrix[0].length) {
            return Result.err(new RenderError.PointOutOfBounds(point.rowIdx(), point.columnIdx()));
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


    public Result<Layout, RenderError> split(Point topLeft, Size size) {

        if (size.getRows() <= 0 || size.getColumns() <= 0) {
            throw new IllegalArgumentException();
        }

        // TODO: Probably do this with map_err conversions and so on
        final Result<Point, RenderError.PointOutOfBounds> offset = Point.of(
                this.offset.rowIdx() + topLeft.rowIdx(),
                this.offset.columnIdx() + topLeft.columnIdx()
        );
        switch (offset) {
            case Result.Err<Point, RenderError.PointOutOfBounds>(var error) -> {
                return Result.err(error);
            }
            case Result.Ok<Point, RenderError.PointOutOfBounds>(Point value) -> {
                if (value.rowIdx() + size.getRows() > matrix.length || value.columnIdx() + size.getColumns() > matrix[0].length) {
                    return Result.err(new RenderError.InvalidLayoutSize());
                }

                return Result.ok(new Layout(
                        this.matrix,
                        value,
                        size
                ));
            }
        }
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
