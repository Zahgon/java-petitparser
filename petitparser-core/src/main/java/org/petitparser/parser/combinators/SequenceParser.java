package org.petitparser.parser.combinators;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A parser that parses a sequence of parsers.
 */
public class SequenceParser extends ListParser {

    public SequenceParser(Parser... parsers) {
        super(parsers);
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
    public SequenceParser seq(Parser... others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SequenceParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
