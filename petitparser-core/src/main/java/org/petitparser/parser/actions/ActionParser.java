package org.petitparser.parser.actions;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import org.petitparser.parser.combinators.DelegateParser;
import java.util.Objects;
import java.util.function.Function;

/**
 * A parser that performs a transformation with a given function on the
 * successful parse result of the delegate.
 *
 * @param <T> The type of the function argument.
 * @param <R> The type of the function result.
 */
public class ActionParser<T, R> extends DelegateParser {

    protected final Function<T, R> function;

    protected final boolean hasSideEffects;

    public ActionParser(Parser delegate, Function<T, R> function) {
        this(delegate, function, false);
    }

    public ActionParser(Parser delegate, Function<T, R> function, boolean hasSideEffects) {
        super(delegate);
        this.function = Objects.requireNonNull(function, "Undefined function");
        this.hasSideEffects = hasSideEffects;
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
    public ActionParser<T, R> copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
