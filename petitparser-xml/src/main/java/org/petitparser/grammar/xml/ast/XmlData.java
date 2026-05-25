package org.petitparser.grammar.xml.ast;

import java.util.Objects;

/**
 * Abstract XML data node.
 */
public abstract class XmlData extends XmlNode {

    private final String data;

    public XmlData(String data) {
        this.data = data;
    }

    public String getData() {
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
