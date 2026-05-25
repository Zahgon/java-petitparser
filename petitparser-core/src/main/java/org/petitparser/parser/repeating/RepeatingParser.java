package org.petitparser.parser.repeating;

import org.petitparser.parser.Parser;
import org.petitparser.parser.combinators.DelegateParser;
import java.util.Objects;

/**
 * An abstract parser that repeatedly parses between 'min' and 'max' instances
 * of its delegate.
 */
public abstract class RepeatingParser extends DelegateParser {

    public static final int UNBOUNDED = -1;

    protected final int min;

    protected final int max;

    public RepeatingParser(Parser delegate, int min, int max) {
        super(delegate);
        this.min = min;
        this.max = max;
        if (min < 0) {
            throw new IllegalArgumentException("Invalid min repetitions: " + getRange());
        }
        if (max != UNBOUNDED && min > max) {
            throw new IllegalArgumentException("Invalid max repetitions: " + getRange());
        }
    }

    @Override
    public boolean hasEqualProperties(Parser other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getRange() {
        return min + ".." + (max == UNBOUNDED ? "*" : max);
    }
}
