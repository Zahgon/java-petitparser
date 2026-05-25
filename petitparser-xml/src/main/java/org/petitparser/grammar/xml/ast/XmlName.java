package org.petitparser.grammar.xml.ast;

import java.util.Objects;

/**
 * XML entity name.
 */
public class XmlName implements Cloneable {

    private final String prefix;

    private final String local;

    public XmlName(String name) {
        int index = name.indexOf(':');
        if (index < 0) {
            this.prefix = null;
            this.local = name;
        } else {
            this.prefix = name.substring(0, index);
            this.local = name.substring(index + 1, name.length());
        }
    }

    public String getLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQualified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toXmlString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
