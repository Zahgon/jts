/*
 * Copyright (c) 2016 Vivid Solutions.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.io.gml2;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.io.gml2.GeometryStrategies.ParseStrategy;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.ErrorHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;

/**
 * A SAX {@link DefaultHandler} which builds {@link Geometry}s
 * from GML2-formatted geometries.
 * An XML parser can delegate SAX events to this handler
 * to parse and building Geometrys.
 * <p>
 * This handler currently ignores both namespaces and prefixes.
 *
 * Hints:
 * <ul>
 * <li>If your parent handler is a DefaultHandler register the parent handler to receive the errors and locator calls.
 * <li>Use {@link GeometryStrategies#findStrategy(String, String)} to help check for applicability
 * </ul>
 *
 * @see DefaultHandler
 *
 * @author David Zwiers, Vivid Solutions.
 */
public class GMLHandler extends DefaultHandler {

    /**
     * This class is intended to log the SAX activity within a given element until its termination.
     * At this time, a new object of value is created and passed to the parent.
     * An object of value is typically either java.lang.* or a JTS Geometry
     * This class is not intended for use outside this distribution,
     * and may change in subsequent versions.
     *
     * @author David Zwiers, Vivid Solutions.
     */
    static class Handler {

        protected Attributes attrs = null;

        protected ParseStrategy strategy;

        /**
         * @param strategy
         * @param attributes Nullable
         */
        public Handler(ParseStrategy strategy, Attributes attributes) {
            if (attributes != null)
                this.attrs = new AttributesImpl(attributes);
            this.strategy = strategy;
        }

        protected StringBuffer text = null;

        public void addText(String str) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected List children = null;

        public void keep(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object create(GeometryFactory gf) throws SAXException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private Stack stack = new Stack();

    private ErrorHandler delegate = null;

    private GeometryFactory gf = null;

    /**
     * Creates a new handler.
     * Allows the user to specify a delegate object for error / warning messages.
     * If the delegate also implements ContentHandler then the document Locator will be passed on.
     *
     * @param gf Geometry Factory
     * @param delegate Nullable
     *
     * @see ErrorHandler
     * @see ContentHandler
     * @see ContentHandler#setDocumentLocator(org.xml.sax.Locator)
     * @see org.xml.sax.Locator
     */
    public GMLHandler(GeometryFactory gf, ErrorHandler delegate) {
        this.delegate = delegate;
        this.gf = gf;
        stack.push(new Handler(null, null));
    }

    public boolean isGeometryComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////
    // Parsing Methods
    public void characters(char[] ch, int start, int length) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ignorableWhitespace(char[] ch, int start, int length) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endElement(String uri, String localName, String qName) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////
    // Logging Methods
    public void setDocumentLocator(Locator locator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Locator locator = null;

    protected Locator getDocumentLocator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////
    // ERROR Methods
    public void fatalError(SAXParseException e) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void error(SAXParseException e) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void warning(SAXParseException e) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
