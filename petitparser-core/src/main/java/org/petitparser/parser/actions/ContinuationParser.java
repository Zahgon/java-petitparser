package org.petitparser.parser.actions;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import org.petitparser.parser.combinators.DelegateParser;
import java.util.Objects;
import java.util.function.Function;

/**
 * Continuation parser that when activated captures a continuation function and
 * passes it together with the current context into the handler.
 */
public class ContinuationParser extends DelegateParser {

    @FunctionalInterface
    public interface ContinuationHandler {

        Result apply(Function<Context, Result> continuation, Context context);
    }

    private final ContinuationHandler handler;

    public ContinuationParser(Parser delegate, ContinuationHandler handler) {
        super(delegate);
        this.handler = Objects.requireNonNull(handler, "Undefined handler");
    }

    @Override
    public Result parseOn(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean hasEqualProperties(Parser other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContinuationParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
