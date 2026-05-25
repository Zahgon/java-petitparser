package org.petitparser.utils;

import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Profiles the run-time of parsers.
 */
public class Profiler {

    private Profiler() {
    }

    /**
     * Returns a parser that calls the provided consumer with a {@link Profile} of
     * every parser.
     */
    public static Parser on(Parser source, Consumer<Profile> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The profile information about a parser.
     */
    public static class Profile {

        /**
         * The parser being profiled.
         */
        public final Parser parser;

        /**
         * The number of times the parser got activated on the top-level.
         */
        public final int activationCount;

        /**
         * The number of times the parser got activated in total (including nested
         * calls).
         */
        public final int totalActivationCount;

        /**
         * The total time this parser or any of its children has been active.
         */
        public final long elapsedNanoseconds;

        private Profile(Parser parser, int activationCount, int totalActivationCount, long elapsedNanoseconds) {
            this.parser = parser;
            this.activationCount = activationCount;
            this.totalActivationCount = totalActivationCount;
            this.elapsedNanoseconds = elapsedNanoseconds;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Internal builder for profile information.
     */
    private static class ProfileBuilder {

        private final Parser parser;

        private int activationCount;

        private int totalActivationCount;

        private long elapsedNanoseconds;

        private int nestingLevel;

        private long startTime;

        private ProfileBuilder(Parser parser) {
            this.parser = parser;
        }

        private void reset() {
            activationCount = 0;
            totalActivationCount = 0;
            elapsedNanoseconds = 0;
            nestingLevel = 0;
            startTime = 0;
        }

        private void start() {
            nestingLevel++;
            totalActivationCount++;
            if (nestingLevel == 1) {
                activationCount++;
                startTime = System.nanoTime();
            }
        }

        private void stop() {
            if (nestingLevel == 1) {
                elapsedNanoseconds += System.nanoTime() - startTime;
            }
            nestingLevel--;
        }

        private Profile build() {
            return new Profile(parser, activationCount, totalActivationCount, elapsedNanoseconds);
        }
    }
}
