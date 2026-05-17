package org.tui4j;

import org.jline.terminal.Size;

public class Window {

    private static final ThreadLocal<Size> SIZE = new ThreadLocal<>();


    public static void updateSize(final Size size) {
        SIZE.set(size);
    }

    public static Size getSize(final Size size) {
        return SIZE.get();
    }


}
