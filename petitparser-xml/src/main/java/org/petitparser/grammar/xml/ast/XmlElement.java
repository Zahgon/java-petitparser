package org.petitparser.grammar.xml.ast;

import org.petitparser.grammar.xml.XmlDefinition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * XML element node.
 */
public class XmlElement extends XmlParent {

    private final XmlName name;

    private final List<XmlAttribute> attributes;

    public XmlElement(XmlName name, Collection<XmlAttribute> attributes, Collection<XmlNode> children) {
        super(children);
        this.name = name;
        this.attributes = new ArrayList<>(attributes);
        for (XmlAttribute attribute : attributes) {
            attribute.setParent(this);
        }
    }

    public XmlName getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<XmlAttribute> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAttribute(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XmlAttribute getAttributeNode(String key) {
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
