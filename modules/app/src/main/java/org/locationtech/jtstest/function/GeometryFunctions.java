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
package org.locationtech.jtstest.function;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.GeometryFilter;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Polygon;

/**
 * Implementations for various geometry functions.
 *
 * @author Martin Davis
 */
public class GeometryFunctions {

    public static String lengthDescription = "Computes the length of perimeter of a Geometry";

    public static double length(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double area(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double SRID(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEmpty(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSimple(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValid(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRectangle(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isClosed(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry copy(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry envelope(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry reverse(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry normalize(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getGeometryN(Geometry g, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getPolygonShell(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getPolygonHoles(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getPolygonHoleN(Geometry g, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getCoordinates(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry addHoles(Geometry g, Geometry holeGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
