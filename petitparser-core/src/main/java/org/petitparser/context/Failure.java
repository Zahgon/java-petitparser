package org.petitparser.context;

/**
 * An immutable parse failure.
 */
public class Failure extends Result {

    private final String message;

    public Failure(String buffer, int position, String message) {
        super(buffer, position);
        this.message = message;
    }

    @Override
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
