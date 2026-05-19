package org.tui4j.widget;

import org.jline.terminal.Sized;
import org.tui4j.error.RenderError;
import org.tui4j.support.Result;

public class Size implements Sized {

    private final int rows;
    private final int columns;

    private Size(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
    }

    public static Result<Size, RenderError.InvalidLayoutSize> of(int rows, int columns) {
        if (rows <= 0 || columns <= 0) {
            return Result.err(new RenderError.InvalidLayoutSize());
        }

        return Result.ok(new Size(rows, columns));
    }

    @Override
    public int getColumns() {
        return columns;
    }

    @Override
    public int getRows() {
        return rows;
    }
}
