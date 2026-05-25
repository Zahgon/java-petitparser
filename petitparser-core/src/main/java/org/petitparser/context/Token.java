package org.petitparser.context;

import org.petitparser.parser.Parser;
import java.util.List;
import java.util.Objects;
import static org.petitparser.parser.primitive.CharacterParser.of;

/**
 * A immutable token represents a parsed part of the input.
 *
 * <p>The token holds the resulting value of the input, the input buffer, and
 * the start and stop position in the input buffer. It provides many convenience
 * methods to access the state of the token.
 */
public class Token {

    /**
     * The backing buffer of the token.
     */
    private final String buffer;

    /**
     * The start position of the token in the buffer.
     */
    private final int start;

    /**
     * The stop position of the token in the buffer.
     */
    private final int stop;

    /**
     * The parsed value of the token.
     */
    private final Object value;

    /**
     * Constructs a token from the parsed value, the input buffer, and the start
     * and stop position in the input buffer.
     */
    public Token(String buffer, int start, int stop, Object value) {
        this.buffer = buffer;
        this.start = start;
        this.stop = stop;
        this.value = value;
    }

    /**
     * The backing buffer of the token.
     */
    public String getBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The consumed input of the token.
     */
    public String getInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The consumed input length of the token.
     */
    public int getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The start position of the token in the buffer.
     */
    public int getStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The stop position of the token in the buffer.
     */
    public int getStop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The resulting value of the token.
     */
    @SuppressWarnings("unchecked")
    public <T> T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The line number of the token.
     */
    public int getLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The column number of this token.
     */
    public int getColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parser for that detects newlines platform independently.
     */
    public static final Parser NEWLINE_PARSER = of('\n').or(of('\r').seq(of('\n').optional()));

    /**
     * Converts the {@code position} index in a {@code buffer} to a line and
     * column tuple.
     */
    public static int[] lineAndColumnOf(String buffer, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
