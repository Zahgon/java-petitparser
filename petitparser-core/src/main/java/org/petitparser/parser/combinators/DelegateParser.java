package org.petitparser.parser.combinators;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * A parser that delegates to another one.
 */
public class DelegateParser extends Parser {

    protected Parser delegate;

    public DelegateParser(Parser delegate) {
        this.delegate = Objects.requireNonNull(delegate, "Undefined delegate parser");
    }

    @Override
    public Result parseOn(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void replace(Parser source, Parser target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Parser> getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DelegateParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
