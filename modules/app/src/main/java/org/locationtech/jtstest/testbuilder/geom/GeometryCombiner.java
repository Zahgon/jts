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
package org.locationtech.jtstest.testbuilder.geom;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.locationtech.jts.algorithm.PointLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Polygonal;

public class GeometryCombiner {

    private GeometryFactory geomFactory;

    public GeometryCombiner(GeometryFactory geomFactory) {
        this.geomFactory = geomFactory;
    }

    public Geometry addPolygonRing(Geometry orig, Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry addLineString(Geometry orig, Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry addPoint(Geometry orig, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Polygon findPolygonContaining(Geometry geom, Coordinate pt) {
        PointLocator locator = new PointLocator();
        for (int i = 0; i < geom.getNumGeometries(); i++) {
            Polygon poly = (Polygon) geom.getGeometryN(i);
            int loc = locator.locate(pt, poly);
            if (loc == Location.INTERIOR)
                return poly;
        }
        return null;
    }

    public Polygon addHole(Polygon poly, LinearRing hole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry combine(Geometry orig, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List extractElements(Geometry geom, boolean skipEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry replace(Geometry parent, Geometry original, Geometry replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
