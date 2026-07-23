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

import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.io.gml2.GMLHandler.Handler;
import org.locationtech.jts.util.StringUtil;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

/**
 * Container for GML2 Geometry parsing strategies which can be represented in JTS.
 *
 * @author David Zwiers, Vivid Solutions.
 */
public class GeometryStrategies {

    /**
     * This set of strategies is not expected to be used directly outside of this distribution.
     *
     * The implementation of this class are intended to be used as static function points in C. These strategies should be associated with an element when the element begins. The strategy is utilized at the end of the element to create an object of value to the user.
     *
     * In this case all the objects are either java.lang.* or JTS Geometry objects
     *
     * @author David Zwiers, Vivid Solutions.
     */
    static interface ParseStrategy {

        /**
         * @param arg Value to interpret
         * @param gf GeometryFactory
         * @return The interpreted value
         * @throws SAXException
         */
        Object parse(Handler arg, GeometryFactory gf) throws SAXException;
    }

    private static HashMap strategies = loadStrategies();

    private static HashMap loadStrategies() {
        HashMap strats = new HashMap();
        // point
        strats.put(GMLConstants.GML_POINT.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // linestring
        strats.put(GMLConstants.GML_LINESTRING.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // linearring
        strats.put(GMLConstants.GML_LINEARRING.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // polygon
        strats.put(GMLConstants.GML_POLYGON.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // box
        strats.put(GMLConstants.GML_BOX.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // multi-point
        strats.put(GMLConstants.GML_MULTI_POINT.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // multi-linestring
        strats.put(GMLConstants.GML_MULTI_LINESTRING.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // multi-poly
        strats.put(GMLConstants.GML_MULTI_POLYGON.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // multi-geom
        strats.put(GMLConstants.GML_MULTI_GEOMETRY.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // coordinates
        strats.put(GMLConstants.GML_COORDINATES.toLowerCase(), new ParseStrategy() {

            private WeakHashMap patterns = new WeakHashMap();

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // coord
        strats.put(GMLConstants.GML_COORD.toLowerCase(), new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        ParseStrategy coord_child = new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        // coord-x
        strats.put(GMLConstants.GML_COORD_X.toLowerCase(), coord_child);
        // coord-y
        strats.put(GMLConstants.GML_COORD_Y.toLowerCase(), coord_child);
        // coord-z
        strats.put(GMLConstants.GML_COORD_Z.toLowerCase(), coord_child);
        ParseStrategy member = new ParseStrategy() {

            public Object parse(Handler arg, GeometryFactory gf) throws SAXException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        // outerBoundary - linear ring member
        strats.put(GMLConstants.GML_OUTER_BOUNDARY_IS.toLowerCase(), member);
        // innerBoundary - linear ring member
        strats.put(GMLConstants.GML_INNER_BOUNDARY_IS.toLowerCase(), member);
        // point member
        strats.put(GMLConstants.GML_POINT_MEMBER.toLowerCase(), member);
        // line string member
        strats.put(GMLConstants.GML_LINESTRING_MEMBER.toLowerCase(), member);
        // polygon member
        strats.put(GMLConstants.GML_POLYGON_MEMBER.toLowerCase(), member);
        return strats;
    }

    static int getSrid(Attributes attrs, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Pattern PATT_SUFFIX_INT = Pattern.compile("(\\d+)$");

    static String extractIntSuffix(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ParseStrategy findStrategy(String uri, String localName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
