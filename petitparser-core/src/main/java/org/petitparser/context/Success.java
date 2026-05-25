package org.petitparser.context;

/**
 * An immutable parse success.
 */
public class Success extends Result {

    private final Object result;

    public Success(String buffer, int position, Object result) {
        super(buffer, position);
        this.result = result;
    }

    @Override
    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
