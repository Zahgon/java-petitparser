package org.petitparser.utils;

import org.petitparser.parser.Parser;
import org.petitparser.parser.combinators.DelegateParser;
import org.petitparser.parser.combinators.SettableParser;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

/**
 * Tools to transform and optimize parser graphs.
 */
public class Optimizer {

    private final List<Function<Parser, Parser>> transformers = new ArrayList<>();

    /**
     * Adds a generic transformer.
     */
    public Optimizer add(Function<Parser, Parser> transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a transformer that removes unnecessary delegates.
     */
    public Optimizer removeDelegates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a transformer that collapses unnecessary copies of parsers.
     */
    public Optimizer removeDuplicates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Transforms the provided parsers using the selected optimizations.
     */
    public Parser transform(Parser parser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
