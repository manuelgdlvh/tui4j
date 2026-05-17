package org.tui4j.widget;

import org.jline.terminal.Size;
import org.tui4j.Widget;
import org.tui4j.widget.core.Layout;
import org.tui4j.widget.core.Line;
import org.tui4j.widget.core.Point;

import java.util.ArrayList;
import java.util.List;


// TODO: Check all type safe places where think about and maybe box with Direction for children's?
public class Row implements Widget {


    // TODO: Maybe Style's? and Border be one of them
    private boolean border;
    private List<Widget> children;

    public Row() {
        this.children = List.of();
        this.border = true;
    }

    public Row withBorder(final boolean value) {
        this.border = value;
        return this;
    }

    public Row withChild(final Widget child) {

        if (this.children.isEmpty()) {
            this.children = new ArrayList<>();
        }

        this.children.add(child);
        return this;
    }

    @Override
    public void render(Layout layout) {

        final Size size = layout.size();
        final Point topLeftPoint = new Point(0, 0);
        if (this.border) {
            final Point bottomLeftPoint = new Point(size.getRows() - 1, 0);
            final Point topRightPoint = new Point(0, size.getColumns() - 1);
            final Point bottomRightPoint = new Point(size.getRows() - 1, size.getColumns() - 1);

            final Line leftLine = new Line.Vertical(topLeftPoint.moveDown(), size.getRows() - 2);
            final Line rightLine = new Line.Vertical(topRightPoint.moveDown(), size.getRows() - 2);
            final Line topLine = new Line.Horizontal(topLeftPoint.moveRight(), size.getColumns() - 2);
            final Line bottomLine = new Line.Horizontal(bottomLeftPoint.moveRight(), size.getColumns() - 2);

            layout.setPoint(topLeftPoint, '┌');
            layout.setPoint(bottomLeftPoint, '└');
            layout.setPoint(topRightPoint, '┐');
            layout.setPoint(bottomRightPoint, '┘');

            layout.setLine(leftLine, '│');
            layout.setLine(rightLine, '│');
            layout.setLine(topLine, '─');
            layout.setLine(bottomLine, '─');
        }


        if (this.children.isEmpty()) {
            return;
        }

        final Size remainingSize = Size.of(size.getColumns() - 2, size.getRows() - 2);
        final Size sizePerWidget = Size.of(remainingSize.getColumns() / this.children.size(), remainingSize.getRows());
        Point origin = topLeftPoint.moveRight()
                .moveDown();
        for (final Widget widget : this.children) {
            final Layout innerLayout = layout.split(origin, sizePerWidget);
            widget.render(innerLayout);

            origin = origin.moveRight(sizePerWidget.getColumns());
        }
    }

    public enum Direction {
        HORIZONTAL,
        VERTICAL
    }



    public static class Style {

    }
}
