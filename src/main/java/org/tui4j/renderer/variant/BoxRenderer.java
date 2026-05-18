package org.tui4j.renderer.variant;

import org.jline.terminal.Size;
import org.tui4j.renderer.Renderer;
import org.tui4j.widget.Color;
import org.tui4j.widget.Layout;
import org.tui4j.widget.Line;
import org.tui4j.widget.Point;


// TODO: Maybe Line as renderer? and move the logic outside Layout
public class BoxRenderer implements Renderer {

    private Color color = Color.WHITE;


    public BoxRenderer withColor(final Color color) {
        this.color = color;
        return this;
    }

    @Override
    public void render(Layout layout) {

        final Point topLeftPoint = Point.zero();
        final Size size = layout.size();

        final Point bottomLeftPoint = new Point(size.getRows() - 1, 0);
        final Point topRightPoint = new Point(0, size.getColumns() - 1);
        final Point bottomRightPoint = new Point(size.getRows() - 1, size.getColumns() - 1);

        final Line leftLine = new Line.Vertical(topLeftPoint.moveDown(), size.getRows() - 2);
        final Line rightLine = new Line.Vertical(topRightPoint.moveDown(), size.getRows() - 2);
        final Line topLine = new Line.Horizontal(topLeftPoint.moveRight(), size.getColumns() - 2);
        final Line bottomLine = new Line.Horizontal(bottomLeftPoint.moveRight(), size.getColumns() - 2);

        layout.setPoint(topLeftPoint, new Layout.Cell(color, '┌'));
        layout.setPoint(bottomLeftPoint, new Layout.Cell(color, '└'));
        layout.setPoint(topRightPoint, new Layout.Cell(color, '┐'));
        layout.setPoint(bottomRightPoint, new Layout.Cell(color, '┘'));

        layout.setLine(leftLine, new Layout.Cell(color, '│'));
        layout.setLine(rightLine, new Layout.Cell(color, '│'));
        layout.setLine(topLine, new Layout.Cell(color, '─'));
        layout.setLine(bottomLine, new Layout.Cell(color, '─'));

    }
}
