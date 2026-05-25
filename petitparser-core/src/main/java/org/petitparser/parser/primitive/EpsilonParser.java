package org.petitparser.parser.primitive;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;

/**
 * A parser that consumes nothing and always succeeds.
 */
public class EpsilonParser extends Parser {

    @Override
    public Result parseOn(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int fastParseOn(String buffer, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EpsilonParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
