package org.petitparser.grammar.xml.ast;

import org.petitparser.grammar.xml.XmlDefinition;

/**
 * XML text node.
 */
public class XmlCdata extends XmlData {

    public XmlCdata(String data) {
        super(data);
    }

    @Override
    public void writeTo(StringBuilder buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
