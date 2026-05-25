package org.petitparser.context;

/**
 * An immutable parse context.
 */
public class Context {

    /**
     * The input buffer.
     */
    protected final String buffer;

    /**
     * The current position.
     */
    protected final int position;

    /**
     * Constructs an immutable parse context.
     *
     * @param buffer   the buffer this context is using
     * @param position the position this context is pointing at
     */
    public Context(String buffer, int position) {
        this.buffer = buffer;
        this.position = position;
    }

    /**
     * Returns the input buffer.
     */
    public String getBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the current position.
     */
    public int getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a successful parse result at the current position.
     *
     * @param value the value of the parse result
     */
    public Success success(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a successful parse result.
     *
     * @param value    the value of the parse result
     * @param position the position of the parse result
     */
    public Success success(Object value, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a parse failure at the current position.
     *
     * @param message the error message of the parse result
     */
    public Failure failure(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a successful parse result.
     *
     * @param message  the error message of the parse result
     * @param position the position of the parse result
     */
    public Failure failure(String message, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
