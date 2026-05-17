package org.tui4j.key;

public enum Key {

    // Uppercase
    UPPER_A("A"),
    UPPER_B("B"),
    UPPER_C("C"),
    UPPER_D("D"),
    UPPER_E("E"),
    UPPER_F("F"),
    UPPER_G("G"),
    UPPER_H("H"),
    UPPER_I("I"),
    UPPER_J("J"),
    UPPER_K("K"),
    UPPER_L("L"),
    UPPER_M("M"),
    UPPER_N("N"),
    UPPER_O("O"),
    UPPER_P("P"),
    UPPER_Q("Q"),
    UPPER_R("R"),
    UPPER_S("S"),
    UPPER_T("T"),
    UPPER_U("U"),
    UPPER_V("V"),
    UPPER_W("W"),
    UPPER_X("X"),
    UPPER_Y("Y"),
    UPPER_Z("Z"),

    // Lowercase
    LOWER_A("a"),
    LOWER_B("b"),
    LOWER_C("c"),
    LOWER_D("d"),
    LOWER_E("e"),
    LOWER_F("f"),
    LOWER_G("g"),
    LOWER_H("h"),
    LOWER_I("i"),
    LOWER_J("j"),
    LOWER_K("k"),
    LOWER_L("l"),
    LOWER_M("m"),
    LOWER_N("n"),
    LOWER_O("o"),
    LOWER_P("p"),
    LOWER_Q("q"),
    LOWER_R("r"),
    LOWER_S("s"),
    LOWER_T("t"),
    LOWER_U("u"),
    LOWER_V("v"),
    LOWER_W("w"),
    LOWER_X("x"),
    LOWER_Y("y"),
    LOWER_Z("z"),

    // Digits
    DIGIT_0("0"),
    DIGIT_1("1"),
    DIGIT_2("2"),
    DIGIT_3("3"),
    DIGIT_4("4"),
    DIGIT_5("5"),
    DIGIT_6("6"),
    DIGIT_7("7"),
    DIGIT_8("8"),
    DIGIT_9("9"),

    // Controls
    ESC("\u001B"),
    ENTER("\n"),
    TAB("\t"),
    BACKSPACE("\u007F"),

    // ANSI Arrows
    ARROW_UP("\u001B[A"),
    ARROW_DOWN("\u001B[B"),
    ARROW_LEFT("\u001B[D"),
    ARROW_RIGHT("\u001B[C");

    private final CharSequence sequence;

    Key(CharSequence sequence) {
        this.sequence = sequence;
    }

    public CharSequence sequence() {
        return sequence;
    }
}