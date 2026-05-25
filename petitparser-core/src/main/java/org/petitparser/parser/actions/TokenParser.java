package org.petitparser.parser.actions;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.context.Token;
import org.petitparser.parser.Parser;
import org.petitparser.parser.combinators.DelegateParser;

/**
 * A parser that creates a token from the parsed input.
 */
public class TokenParser extends DelegateParser {

    public TokenParser(Parser delegate) {
        super(delegate);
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
    public TokenParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
