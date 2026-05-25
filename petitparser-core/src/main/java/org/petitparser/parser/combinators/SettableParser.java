package org.petitparser.parser.combinators;

import org.petitparser.parser.Parser;
import org.petitparser.parser.primitive.FailureParser;

/**
 * A parser that can be set to behave like another parser.
 */
public class SettableParser extends DelegateParser {

    /**
     * Constructs a {@link SettableParser} that currently refers to an {@link
     * FailureParser}.
     */
    public static SettableParser undefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs a {@link SettableParser} that currently refers to an {@link
     * FailureParser} with the provided {@code message}.
     */
    public static SettableParser undefined(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs a {@link SettableParser} referring to the supplied {@code
     * parser}.
     */
    public static SettableParser with(Parser parser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SettableParser(Parser delegate) {
        super(delegate);
    }

    @Override
    public int fastParseOn(String buffer, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the current referred parser.
     */
    public Parser get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Replace the current referred parser with a new {@code delegate}.
     */
    public void set(Parser delegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SettableParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
