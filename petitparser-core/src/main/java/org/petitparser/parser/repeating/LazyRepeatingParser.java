package org.petitparser.parser.repeating;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.ArrayList;
import java.util.List;

/**
 * A lazy repeating parser, commonly seen in regular expression implementations.
 * It limits its consumption to meet the 'limit' condition as early as
 * possible.
 */
public class LazyRepeatingParser extends LimitedRepeatingParser {

    public LazyRepeatingParser(Parser delegate, Parser limit, int min, int max) {
        super(delegate, limit, min, max);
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
    public LazyRepeatingParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
