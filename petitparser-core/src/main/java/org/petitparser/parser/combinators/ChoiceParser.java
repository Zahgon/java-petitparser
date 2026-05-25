package org.petitparser.parser.combinators;

import org.petitparser.context.Context;
import org.petitparser.context.Failure;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import org.petitparser.utils.FailureJoiner;
import java.util.Arrays;

/**
 * A parser that uses the first parser that succeeds.
 */
public class ChoiceParser extends ListParser {

    protected final FailureJoiner failureJoiner;

    public ChoiceParser(Parser... parsers) {
        this(new FailureJoiner.SelectLast(), parsers);
    }

    public ChoiceParser(FailureJoiner failureJoiner, Parser... parsers) {
        super(parsers);
        this.failureJoiner = failureJoiner;
        if (parsers.length == 0) {
            throw new IllegalArgumentException("Choice parser cannot be empty.");
        }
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
    public ChoiceParser or(FailureJoiner failureJoiner, Parser... others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ChoiceParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
