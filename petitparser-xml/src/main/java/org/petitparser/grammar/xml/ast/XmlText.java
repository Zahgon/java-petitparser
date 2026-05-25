package org.petitparser.grammar.xml.ast;

import org.petitparser.grammar.xml.XmlCharacterParser;

/**
 * XML text node.
 */
public class XmlText extends XmlData {

    public XmlText(String data) {
        super(data);
    }

    @Override
    public void writeTo(StringBuilder buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
