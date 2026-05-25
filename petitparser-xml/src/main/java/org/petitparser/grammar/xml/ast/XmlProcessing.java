package org.petitparser.grammar.xml.ast;

import org.petitparser.grammar.xml.XmlDefinition;
import java.util.Objects;

/**
 * XML processing instruction.
 */
public class XmlProcessing extends XmlData {

    private final String target;

    public XmlProcessing(String target, String data) {
        super(data);
        this.target = target;
    }

    public String getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(StringBuilder buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
