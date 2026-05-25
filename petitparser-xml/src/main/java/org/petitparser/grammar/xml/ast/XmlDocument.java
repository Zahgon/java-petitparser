package org.petitparser.grammar.xml.ast;

import java.util.Collection;

/**
 * XML document node.
 */
public class XmlDocument extends XmlParent {

    public XmlDocument(Collection<XmlNode> children) {
        super(children);
    }

    @Override
    public XmlDocument getDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XmlElement getRootElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
