package org.petitparser.grammar.xml.ast;

import org.petitparser.grammar.xml.XmlDefinition;

/**
 * XML doctype node.
 */
public class XmlDoctype extends XmlData {

    public XmlDoctype(String data) {
        super(data);
    }

    @Override
    public void writeTo(StringBuilder buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
