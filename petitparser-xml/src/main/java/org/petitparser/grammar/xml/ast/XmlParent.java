package org.petitparser.grammar.xml.ast;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * Abstract XML node with actual children.
 */
public abstract class XmlParent extends XmlNode {

    private final List<XmlNode> children;

    public XmlParent(Collection<XmlNode> children) {
        this.children = new ArrayList<>(children);
        for (XmlNode child : children) {
            child.setParent(this);
        }
    }

    @Override
    public List<XmlNode> getChildren() {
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
