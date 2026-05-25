package org.petitparser.grammar.xml.ast;

import org.petitparser.grammar.xml.XmlDefinition;

/**
 * An XML comment node.
 */
public class XmlComment extends XmlData {

    public XmlComment(String data) {
        super(data);
    }

    @Override
    public void writeTo(StringBuilder buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
