package org.petitparser.parser.primitive;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.Objects;

/**
 * Parses a single character.
 */
public class CharacterParser extends Parser {

    /**
     * Returns a parser that accepts a specific {@link CharacterPredicate}.
     */
    public static CharacterParser of(CharacterPredicate predicate, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts a specific {@code character}.
     */
    public static CharacterParser of(char character) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser of(char character, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts any character.
     */
    public static CharacterParser any() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser any(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts any of the provided characters.
     */
    public static CharacterParser anyOf(String characters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser anyOf(String chars, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts no character.
     */
    public static CharacterParser none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser none(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts none of the provided characters.
     */
    public static CharacterParser noneOf(String characters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser noneOf(String chars, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts a single digit.
     */
    public static CharacterParser digit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser digit(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts a single letter.
     */
    public static CharacterParser letter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser letter(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts an lower-case letter.
     */
    public static CharacterParser lowerCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser lowerCase(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts a specific character pattern.
     *
     * <p>Characters match themselves. A dash {@code -} between two characters
     * matches the range of those characters. A caret {@code ^} at the
     * beginning negates the pattern.
     */
    public static CharacterParser pattern(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser pattern(String pattern, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts a specific character range.
     */
    public static CharacterParser range(char start, char stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser range(char start, char stop, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts an upper-case letter.
     */
    public static CharacterParser upperCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser upperCase(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts a single whitespace.
     */
    public static CharacterParser whitespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser whitespace(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser that accepts a single letter or digit.
     */
    public static CharacterParser word() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CharacterParser word(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final CharacterPredicate matcher;

    private final String message;

    private CharacterParser(CharacterPredicate matcher, String message) {
        this.matcher = Objects.requireNonNull(matcher, "Undefined matcher");
        this.message = Objects.requireNonNull(message, "Undefined message");
    }

    @Override
    public Result parseOn(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int fastParseOn(String buffer, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharacterParser neg(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean hasEqualProperties(Parser other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharacterParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String toReadableString(String characters) {
        StringBuilder buffer = new StringBuilder();
        for (int i = 0; i < characters.length(); i++) {
            buffer.append(toReadableString(characters.charAt(i)));
        }
        return buffer.toString();
    }

    private static String toReadableString(char character) {
        switch(character) {
            case '\b':
                // backspace
                return "\\b";
            case '\t':
                // horizontal tab
                return "\\t";
            case '\n':
                // new line
                return "\\n";
            case '\f':
                // form feed
                return "\\f";
            case '\r':
                // carriage return
                return "\\r";
        }
        if (Character.isISOControl(character)) {
            String escape = Integer.toHexString(character);
            while (escape.length() < 4) {
                escape = "0" + escape;
            }
            return "\\u" + escape;
        }
        return Character.toString(character);
    }
}
