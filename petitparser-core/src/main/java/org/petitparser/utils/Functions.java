package org.petitparser.utils;

import org.petitparser.parser.Parser;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Constructor and utility methods for functions.
 */
public class Functions {

    private Functions() {
    }

    /**
     * Returns a function that returns the first value of a list.
     */
    public static <T> Function<List<T>, T> firstOfList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a function that returns the last value of a list.
     */
    public static <T> Function<List<T>, T> lastOfList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a function that returns the value at the given index. Negative
     * indexes are counted from the end of the list.
     */
    public static <T> Function<List<T>, T> nthOfList(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a function that returns the permutation of a given list. Negative
     * indexes are counted from the end of the list.
     */
    public static <T> Function<List<T>, List<T>> permutationOfList(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a function that skips the separators of a given list, see {@link
     * Parser#separatedBy(Parser)}.
     */
    public static <T> Function<List<T>, List<T>> withoutSeparators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a function that returns a constant value.
     */
    public static <T> Function<Object, T> constant(T output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
