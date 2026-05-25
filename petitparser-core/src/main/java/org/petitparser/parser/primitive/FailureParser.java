package org.petitparser.parser.primitive;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.Objects;

/**
 * A parser that consumes nothing and always fails.
 */
public class FailureParser extends Parser {

    /**
     * Construct a {@link FailureParser} that fails with the supplied {@code
     * message}.
     */
    public static Parser withMessage(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String message;

    private FailureParser(String message) {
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
    public FailureParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
