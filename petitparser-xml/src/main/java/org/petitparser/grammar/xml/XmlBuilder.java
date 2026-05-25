package org.petitparser.grammar.xml;

import org.petitparser.grammar.xml.ast.XmlAttribute;
import org.petitparser.grammar.xml.ast.XmlCdata;
import org.petitparser.grammar.xml.ast.XmlComment;
import org.petitparser.grammar.xml.ast.XmlDoctype;
import org.petitparser.grammar.xml.ast.XmlDocument;
import org.petitparser.grammar.xml.ast.XmlElement;
import org.petitparser.grammar.xml.ast.XmlName;
import org.petitparser.grammar.xml.ast.XmlNode;
import org.petitparser.grammar.xml.ast.XmlProcessing;
import org.petitparser.grammar.xml.ast.XmlText;
import java.util.Collection;

/**
 * Builds the XML AST.
 */
public class XmlBuilder implements XmlCallback<XmlName, XmlNode, XmlAttribute> {

    @Override
    public XmlNode createAttribute(XmlName name, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlNode createComment(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlNode createCDATA(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlNode createDoctype(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlNode createDocument(Collection<XmlNode> children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlNode createElement(XmlName name, Collection<XmlAttribute> attributes, Collection<XmlNode> children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlNode createProcessing(String target, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlName createQualified(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XmlNode createText(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
