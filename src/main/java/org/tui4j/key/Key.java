package org.tui4j.key;

public enum Key {

    // Uppercase
    UPPER_A(Type.CHAR, "A"),
    UPPER_B(Type.CHAR, "B"),
    UPPER_C(Type.CHAR, "C"),
    UPPER_D(Type.CHAR, "D"),
    UPPER_E(Type.CHAR, "E"),
    UPPER_F(Type.CHAR, "F"),
    UPPER_G(Type.CHAR, "G"),
    UPPER_H(Type.CHAR, "H"),
    UPPER_I(Type.CHAR, "I"),
    UPPER_J(Type.CHAR, "J"),
    UPPER_K(Type.CHAR, "K"),
    UPPER_L(Type.CHAR, "L"),
    UPPER_M(Type.CHAR, "M"),
    UPPER_N(Type.CHAR, "N"),
    UPPER_O(Type.CHAR, "O"),
    UPPER_P(Type.CHAR, "P"),
    UPPER_Q(Type.CHAR, "Q"),
    UPPER_R(Type.CHAR, "R"),
    UPPER_S(Type.CHAR, "S"),
    UPPER_T(Type.CHAR, "T"),
    UPPER_U(Type.CHAR, "U"),
    UPPER_V(Type.CHAR, "V"),
    UPPER_W(Type.CHAR, "W"),
    UPPER_X(Type.CHAR, "X"),
    UPPER_Y(Type.CHAR, "Y"),
    UPPER_Z(Type.CHAR, "Z"),

    // Lowercase
    LOWER_A(Type.CHAR, "a"),
    LOWER_B(Type.CHAR, "b"),
    LOWER_C(Type.CHAR, "c"),
    LOWER_D(Type.CHAR, "d"),
    LOWER_E(Type.CHAR, "e"),
    LOWER_F(Type.CHAR, "f"),
    LOWER_G(Type.CHAR, "g"),
    LOWER_H(Type.CHAR, "h"),
    LOWER_I(Type.CHAR, "i"),
    LOWER_J(Type.CHAR, "j"),
    LOWER_K(Type.CHAR, "k"),
    LOWER_L(Type.CHAR, "l"),
    LOWER_M(Type.CHAR, "m"),
    LOWER_N(Type.CHAR, "n"),
    LOWER_O(Type.CHAR, "o"),
    LOWER_P(Type.CHAR, "p"),
    LOWER_Q(Type.CHAR, "q"),
    LOWER_R(Type.CHAR, "r"),
    LOWER_S(Type.CHAR, "s"),
    LOWER_T(Type.CHAR, "t"),
    LOWER_U(Type.CHAR, "u"),
    LOWER_V(Type.CHAR, "v"),
    LOWER_W(Type.CHAR, "w"),
    LOWER_X(Type.CHAR, "x"),
    LOWER_Y(Type.CHAR, "y"),
    LOWER_Z(Type.CHAR, "z"),

    // Digits
    DIGIT_0(Type.CHAR, "0"),
    DIGIT_1(Type.CHAR, "1"),
    DIGIT_2(Type.CHAR, "2"),
    DIGIT_3(Type.CHAR, "3"),
    DIGIT_4(Type.CHAR, "4"),
    DIGIT_5(Type.CHAR, "5"),
    DIGIT_6(Type.CHAR, "6"),
    DIGIT_7(Type.CHAR, "7"),
    DIGIT_8(Type.CHAR, "8"),
    DIGIT_9(Type.CHAR, "9"),
    SPACE(Type.CHAR, " "),

    // Controls
    ESC(Type.CONTROL, "\u001B"),
    ENTER(Type.CONTROL, "\r"),
    TAB(Type.CONTROL, "\t"),
    BACKSPACE(Type.CONTROL, "\u007F"),

    // ANSI Arrows
    ARROW_UP(Type.CONTROL, "\u001B[A"),
    ARROW_DOWN(Type.CONTROL, "\u001B[B"),
    ARROW_LEFT(Type.CONTROL, "\u001B[D"),
    ARROW_RIGHT(Type.CONTROL, "\u001B[C");


    private final Type type;
    private final CharSequence value;


    Key(Type type, CharSequence value) {
        this.type = type;
        this.value = value;
    }

    public enum Type {
        CHAR,
        CONTROL
    }

    public CharSequence value() {
        return this.value;
    }

    public Type type() {
        return this.type;
    }

}