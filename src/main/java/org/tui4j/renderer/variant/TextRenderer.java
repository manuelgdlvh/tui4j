package org.tui4j.renderer.variant;

import org.tui4j.error.LayoutError;
import org.tui4j.renderer.Renderer;
import org.tui4j.widget.Alignment;
import org.tui4j.widget.Color;
import org.tui4j.widget.Layout;
import org.tui4j.widget.Point;

public class TextRenderer implements Renderer {


    private final String content;
    private Alignment.Horizontal alignment;
    private Color color;


    public TextRenderer(final String content) {
        this.content = content;
        this.color = Color.WHITE;
        this.alignment = Alignment.Horizontal.LEFT;
    }

    public TextRenderer withAlignment(final Alignment.Horizontal alignment) {
        this.alignment = alignment;
        return this;
    }

    public TextRenderer withColor(final Color color) {
        this.color = color;
        return this;
    }


    @Override
    public void render(Layout layout) throws LayoutError {

        if (this.content.isBlank()) {
            return;
        }

        Point point = switch (this.alignment) {
            case LEFT -> Point.zero();
            case CENTER -> {
                final int columnId = (layout.size().getColumns() - this.content.length()) / 2;
                yield Point.of(0, columnId).unwrap();
            }
            case RIGHT -> {
                final int columnId = layout.size().getColumns() - this.content.length() - 1;
                yield Point.of(0, columnId).unwrap();
            }
        };

        final int maxCharsPerLine = layout.size().getColumns() - 1;
        final int maxChars = layout.size().getColumns() * layout.size().getRows();

        int startIndex = 0;
        if (this.content.length() > maxChars) {
            startIndex = this.content.length() - maxChars;
        }

        // TODO: Add offset for alignment
        int currentChars = 0;
        for (int index = startIndex; index < this.content.length(); index++) {

            final char item = this.content.charAt(index);
            layout.setPoint(point, new Layout.Cell(this.color, item));
            if (currentChars >= maxCharsPerLine) {
                currentChars = 0;
                point = point.moveDown()
                        .andThen(p -> p.moveLeft(maxCharsPerLine))
                        .unwrap();
            } else {
                point = point.moveRight().unwrap();
                currentChars++;
            }

        }
    }
}
