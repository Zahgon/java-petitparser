package org.petitparser.parser.primitive;

import org.petitparser.parser.Parser;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Character predicate.
 */
@FunctionalInterface
public interface CharacterPredicate {

    /**
     * Returns a character predicate that matches any character.
     */
    static CharacterPredicate any() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a character predicate that matches any of the characters in {@code
     * string}.
     */
    static CharacterPredicate anyOf(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a character predicate that matches no character.
     */
    static CharacterPredicate none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a character predicate that matches none of the characters in {@code
     * string}.
     */
    static CharacterPredicate noneOf(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a character predicate that matches the given {@code character}.
     */
    static CharacterPredicate of(char character) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a character predicate that matches any character between {@code
     * start} and {@code stop}.
     */
    static CharacterPredicate range(char start, char stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a character predicate that matches character ranges between {@code
     * starts} and {@code stops}.
     */
    static CharacterPredicate ranges(char[] starts, char[] stops) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a character predicate that matches the provided pattern.
     */
    static CharacterPredicate pattern(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class PatternParser {

        static final Parser PATTERN_SIMPLE = CharacterParser.any().map((Character value) -> new CharacterRange(value, value));

        static final Parser PATTERN_RANGE = CharacterParser.any().seq(CharacterParser.of('-')).seq(CharacterParser.any()).map((List<Character> values) -> new CharacterRange(values.get(0), values.get(2)));

        static final Parser PATTERN_POSITIVE = PATTERN_RANGE.or(PATTERN_SIMPLE).star().map(CharacterRange::toCharacterPredicate);

        static final Parser PATTERN = CharacterParser.of('^').optional().seq(PATTERN_POSITIVE).map((List<CharacterPredicate> predicate) -> {
            return predicate.get(0) == null ? predicate.get(1) : predicate.get(1).not();
        }).end();
    }

    /**
     * Tests if the character predicate is satisfied.
     */
    boolean test(char value);

    /**
     * Negates this character predicate.
     */
    default CharacterPredicate not() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The negated character predicate.
     */
    class NotCharacterPredicate implements CharacterPredicate {

        private final CharacterPredicate predicate;

        public NotCharacterPredicate(CharacterPredicate predicate) {
            this.predicate = predicate;
        }

        @Override
        public boolean test(char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CharacterPredicate not() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
