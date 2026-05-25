package org.petitparser.grammar.xml.ast;

import org.petitparser.grammar.xml.XmlCharacterParser;
import org.petitparser.grammar.xml.XmlDefinition;
import java.util.Objects;

/**
 * XML attribute node.
 */
public class XmlAttribute extends XmlNode {

    private final XmlName name;

    private final String value;

    public XmlAttribute(XmlName name, String value) {
        this.name = name;
        this.value = value;
    }

    public XmlName getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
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
