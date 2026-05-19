package org.tui4j.renderer.variant;

import org.tui4j.error.RenderError;
import org.tui4j.renderer.Renderer;
import org.tui4j.widget.Color;
import org.tui4j.widget.Layout;
import org.tui4j.widget.Point;

public class TextRenderer implements Renderer {


    private final String content;

    private Color color = Color.WHITE;

    public TextRenderer withColor(final Color color) {
        this.color = color;
        return this;
    }

    public TextRenderer(String content) {
        this.content = content;
    }

    // TODO: Handle text overflow
    @Override
    public void render(Layout layout) throws RenderError {

        final char[] chars = this.content.toCharArray();
        Point point = Point.zero();

        final int maxCharsPerLine = layout.size().getColumns() - 1;
        int currentChars = 0;
        for (char item : chars) {
            layout.setPoint(point, new Layout.Cell(this.color, item));
            if (currentChars >= maxCharsPerLine) {
                currentChars = 0;
                point = point.moveDown().unwrap()
                        .moveLeft(maxCharsPerLine).unwrap();
            } else {
                point = point.moveRight().unwrap();
                currentChars++;
            }
        }
    }
}
