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
package org.locationtech.jtsexample.io.gml2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFactory;
import org.locationtech.jts.geom.CoordinateSequences;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.io.gml2.GMLConstants;
import org.locationtech.jts.io.gml2.GMLHandler;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

/**
 * An example of using the {@link GMLHandler} class
 * to read geometry data out of KML files.
 *
 * @author mbdavis
 */
public class KMLReaderExample {

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

class KMLReader {

    private String filename;

    public KMLReader(String filename) {
        this.filename = filename;
    }

    public void read() throws IOException, SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

class KMLHandler extends DefaultHandler {

    private List geoms = new ArrayList();

    private GMLHandler currGeomHandler;

    private String lastEltName = null;

    private GeometryFactory fact = new FixingGeometryFactory();

    public KMLHandler() {
        super();
    }

    public List getGeometries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startElement(String uri, String name, String qName, Attributes atts) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void characters(char[] ch, int start, int length) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ignorableWhitespace(char[] ch, int start, int length) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endElement(String uri, String name, String qName) throws SAXException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * A GeometryFactory extension which fixes structurally bad coordinate sequences
 * used to create LinearRings.
 *
 * @author mbdavis
 */
class FixingGeometryFactory extends GeometryFactory {

    public LinearRing createLinearRing(CoordinateSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
