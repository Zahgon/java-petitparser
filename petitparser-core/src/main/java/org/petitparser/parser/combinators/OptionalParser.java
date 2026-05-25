package org.petitparser.parser.combinators;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.Objects;

/**
 * A parser that optionally parsers its delegate, or answers nil.
 */
public class OptionalParser extends DelegateParser {

    protected final Object otherwise;

    public OptionalParser(Parser delegate, /*@Nullable*/
    Object otherwise) {
        super(delegate);
        this.otherwise = otherwise;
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
    public OptionalParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
