package org.tui4j.widget;

import org.tui4j.error.LayoutError;
import org.tui4j.support.Result;

public record Point(int rowIdx, int columnIdx) {

    public Point {
        if (rowIdx < 0 || columnIdx < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static Result<Point, LayoutError.PointOutOfBounds> of(final int rowIdx, int columnIdx) {
        if (rowIdx < 0 || columnIdx < 0) {
            return Result.err(new LayoutError.PointOutOfBounds(rowIdx, columnIdx));
        }

        return Result.ok(new Point(rowIdx, columnIdx));
    }

    public static Point zero() {
        return new Point(0, 0);
    }

    public Result<Point, LayoutError.PointOutOfBounds> moveRight(final int movements) {
        return of(this.rowIdx, this.columnIdx + movements);
    }

    public Result<Point, LayoutError.PointOutOfBounds> moveRight() {
        return this.moveRight(1);
    }


    public Result<Point, LayoutError.PointOutOfBounds> moveLeft(final int movements) {
        return of(this.rowIdx, this.columnIdx - movements);
    }

    public Result<Point, LayoutError.PointOutOfBounds> moveDown(final int movements) {
        return of(this.rowIdx + movements, this.columnIdx);
    }

    public Result<Point, LayoutError.PointOutOfBounds> moveDown() {
        return this.moveDown(1);
    }
}
