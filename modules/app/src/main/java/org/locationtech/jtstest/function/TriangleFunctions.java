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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.geom.util.GeometryMapper;

public class TriangleFunctions {

    public static Geometry centroid(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry circumcentre(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double circumradius(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry circumcircle(Geometry g, int quadSegs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry circumcentreDD(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry perpendicularBisectors(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry incentre(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry angleBisectors(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] trianglePts(Geometry g) {
        Coordinate[] pts = g.getCoordinates();
        if (pts.length < 3)
            throw new IllegalArgumentException("Input geometry must have at least 3 points");
        return pts;
    }
}
