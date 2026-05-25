package org.petitparser.utils;

import org.petitparser.context.Context;
import org.petitparser.context.Result;
import org.petitparser.parser.Parser;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Traces the activation and return of parsers.
 */
public class Tracer {

    /**
     * Returns a parser that calls the provided consumer with a {@link TraceEvent}
     * whenever a parser is activated or returning.
     */
    public static Parser on(Parser source, Consumer<TraceEvent> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The trace event type differentiating between activation and return.
     */
    public enum TraceEventType {

        ENTER, EXIT
    }

    /**
     * The trace event holding all relevant data.
     */
    public static class TraceEvent {

        /**
         * The type of this event.
         */
        public final TraceEventType type;

        /**
         * The parent of this event.
         */
        public final TraceEvent parent;

        /**
         * The parser being traced.
         */
        public final Parser parser;

        /**
         * The current parser context.
         */
        public final Context context;

        /**
         * The current invocation level.
         */
        public int getLevel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private TraceEvent(TraceEventType type, TraceEvent parent, Parser parser, Context context) {
            this.type = type;
            this.parent = parent;
            this.parser = parser;
            this.context = context;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
