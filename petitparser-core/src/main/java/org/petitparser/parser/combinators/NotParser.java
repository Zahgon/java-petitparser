package org.petitparser.parser.combinators;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.Objects;

/**
 * The not-predicate, a parser that succeeds whenever its delegate does not, but
 * consumes no input [Parr 1994, 1995].
 */
public class NotParser extends DelegateParser {

    protected final String message;

    public NotParser(Parser delegate, String message) {
        super(delegate);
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
    public NotParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
