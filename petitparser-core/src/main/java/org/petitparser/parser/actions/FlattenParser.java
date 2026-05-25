package org.petitparser.parser.actions;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import org.petitparser.parser.combinators.DelegateParser;

/**
 * A parser that answers a flat copy of the range my delegate parses.
 */
public class FlattenParser extends DelegateParser {

    protected final String message;

    public FlattenParser(Parser delegate) {
        this(delegate, null);
    }

    public FlattenParser(Parser delegate, String message) {
        super(delegate);
        this.message = message;
    }

    @Override
    public Result parseOn(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FlattenParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
