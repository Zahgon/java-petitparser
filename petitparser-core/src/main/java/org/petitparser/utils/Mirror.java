package org.petitparser.utils;

import org.petitparser.parser.Parser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * A reflective parser mirror.
 */
public class Mirror implements Iterable<Parser> {

    /**
     * Constructs a mirror of the provided {@code parser}.
     */
    public static Mirror of(Parser parser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Parser parser;

    private Mirror(Parser parser) {
        this.parser = Objects.requireNonNull(parser, "Undefined parser");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an {@link Iterator} over {@code parser} and all its reachable
     * descendants.
     */
    @Override
    public Iterator<Parser> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ParserIterator implements Iterator<Parser> {

        private final List<Parser> todo = new ArrayList<>();

        private final Set<Parser> seen = new HashSet<>();

        private ParserIterator(Parser root) {
            todo.add(root);
            seen.add(root);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Parser next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Returns a {@link Stream} over {@code parser} and all its reachable
     * descendants.
     */
    public Stream<Parser> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a transformed copy of all parsers reachable from {@code parser}.
     */
    public Parser transform(Function<Parser, Parser> transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
