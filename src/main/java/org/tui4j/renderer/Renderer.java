package org.tui4j.renderer;

import org.tui4j.error.RenderError;
import org.tui4j.widget.Layout;

public interface Renderer {

    void render(Layout layout) throws RenderError;
}
