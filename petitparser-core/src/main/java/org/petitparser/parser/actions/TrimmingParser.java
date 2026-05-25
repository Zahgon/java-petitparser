package org.petitparser.parser.actions;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import org.petitparser.parser.combinators.DelegateParser;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * A parser that silently consumes a before and after the delegate parser.
 */
public class TrimmingParser extends DelegateParser {

    private Parser left;

    private Parser right;

    public TrimmingParser(Parser delegate, Parser left, Parser right) {
        super(delegate);
        this.left = Objects.requireNonNull(left, "Undefined left trimming parser");
        this.right = Objects.requireNonNull(right, "Undefined right trimming parser");
    }

    @Override
    public Result parseOn(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int fastParseOn(String buffer, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int consume(Parser parser, String buffer, int position) {
        for (; ; ) {
            int result = parser.fastParseOn(buffer, position);
            if (result < 0) {
                return position;
            }
            position = result;
        }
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
    public TrimmingParser copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
