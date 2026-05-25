package org.petitparser.parser.primitive;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * Parses a sequence of characters.
 */
public class StringParser extends Parser {

    /**
     * Construct a parser that accepts the provides {@link String} {@code value}.
     */
    public static Parser of(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a parser that accepts the provides {@link String} {@code value },
     * and that fails with the error provided error {@code message}.
     */
    public static Parser of(String value, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a parser that accepts the provides {@link String} {@code value }
     * case insensitive.
     */
    public static Parser ofIgnoringCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a parser that accepts the provides {@link String} {@code value }
     * case insensitive, and that fails with the error provided error {@code
     * message}.
     */
    public static Parser ofIgnoringCase(String value, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final int size;

    private final Predicate<String> predicate;

    private final String message;

    private StringParser(int size, Predicate<String> predicate, String message) {
        this.size = size;
        this.predicate = Objects.requireNonNull(predicate, "Undefined predicate");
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
    protected boolean hasEqualProperties(Parser other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
