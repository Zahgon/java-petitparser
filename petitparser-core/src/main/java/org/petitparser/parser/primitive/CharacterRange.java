package org.petitparser.parser.primitive;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Internal class to build an optimized {@link CharacterPredicate} from single
 * characters or ranges of characters.
 */
class CharacterRange {

    static final Comparator<CharacterRange> CHARACTER_RANGE_COMPARATOR = Comparator.comparing((CharacterRange range) -> range.start).thenComparing((CharacterRange range) -> range.stop);

    static CharacterPredicate toCharacterPredicate(List<CharacterRange> ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final char start;

    private final char stop;

    CharacterRange(char start, char stop) {
        this.start = start;
        this.stop = stop;
    }
}
