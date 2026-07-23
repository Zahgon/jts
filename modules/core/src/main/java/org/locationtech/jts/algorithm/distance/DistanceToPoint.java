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
package org.locationtech.jts.algorithm.distance;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Polygon;

/**
 * Computes the Euclidean distance (L2 metric) from a {@link Coordinate} to a {@link Geometry}.
 * Also computes two points on the geometry which are separated by the distance found.
 */
public class DistanceToPoint {

    public DistanceToPoint() {
    }

    public static void computeDistance(Geometry geom, Coordinate pt, PointPairDistance ptDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void computeDistance(LineString line, Coordinate pt, PointPairDistance ptDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void computeDistance(LineSegment segment, Coordinate pt, PointPairDistance ptDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void computeDistance(Polygon poly, Coordinate pt, PointPairDistance ptDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
