package org.petitparser.grammar.xml.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Abstract XML node.
 */
public abstract class XmlNode implements Iterable<XmlNode> {

    private XmlNode parent;

    /**
     * Answer the parent node of the receiver, or {@code null} if there is none.
     */
    public XmlNode getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the parent of the receiver.
     */
    void setParent(XmlNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer the attribute nodes of the receiver.
     */
    public List<XmlAttribute> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer the child nodes of the receiver.
     */
    public List<XmlNode> getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer an iterator over the receiver, all attributes and nested children.
     */
    @Override
    public Iterator<XmlNode> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void allAllNodesTo(List<XmlNode> nodes) {
        nodes.add(this);
        nodes.addAll(getAttributes());
        for (XmlNode node : getChildren()) {
            node.allAllNodesTo(nodes);
        }
    }

    /**
     * Answer the root of the subtree in which this node is found, whether that's
     * a document or another element.
     */
    public XmlNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer the document that contains this node, or {@code null} if the node is
     * not part of a document.
     */
    public XmlDocument getDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer the first child of the receiver or {@code null}.
     */
    public final XmlNode getFirstChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer the last child of the receiver or {@code null}.
     */
    public final XmlNode getLastChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer the next sibling of the receiver or {@code null}.
     */
    public final XmlNode getNextSibling() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer the previous sibling of the receiver or {@code null}.
     */
    public final XmlNode getPreviousSibling() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer a print string of the receiver.
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answer an XML string of the receiver.
     */
    public String toXmlString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes the XML string of the receiver to a {@code buffer}.
     */
    public abstract void writeTo(StringBuilder buffer);
}
