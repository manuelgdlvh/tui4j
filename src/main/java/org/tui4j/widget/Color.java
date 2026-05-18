package org.tui4j.widget;

public enum Color {

    WHITE("\u001B[37m"),
    RED("\u001B[31m");


    Color(final String code) {
        this.code = code;
    }

    private final String code;

    public String code() {
        return this.code;
    }
}
