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
package org.locationtech.jts.algorithm.locate;

import java.util.Iterator;
import org.locationtech.jts.algorithm.PointLocation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryCollectionIterator;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Polygonal;

/**
 * Computes the location of points
 * relative to a {@link Polygonal} {@link Geometry},
 * using a simple <tt>O(n)</tt> algorithm.
 * <p>
 * The algorithm used reports
 * if a point lies in the interior, exterior,
 * or exactly on the boundary of the Geometry.
 * <p>
 * Instance methods are provided to implement
 * the interface {@link SimplePointInAreaLocator}.
 * However, they provide no performance
 * advantage over the class methods.
 * <p>
 * This algorithm is suitable for use in cases where
 * only a few points will be tested.
 * If many points will be tested,
 * {@link IndexedPointInAreaLocator} may provide better performance.
 *
 * @version 1.7
 */
public class SimplePointInAreaLocator implements PointOnGeometryLocator {

    public static int locate(Coordinate p, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isContained(Coordinate p, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int locateInGeometry(Coordinate p, Geometry geom) {
        if (geom instanceof Polygon) {
            return locatePointInPolygon(p, (Polygon) geom);
        }
        if (geom instanceof GeometryCollection) {
            Iterator geomi = new GeometryCollectionIterator((GeometryCollection) geom);
            while (geomi.hasNext()) {
                Geometry g2 = (Geometry) geomi.next();
                if (g2 != geom) {
                    int loc = locateInGeometry(p, g2);
                    if (loc != Location.EXTERIOR)
                        return loc;
                }
            }
        }
        return Location.EXTERIOR;
    }

    public static int locatePointInPolygon(Coordinate p, Polygon poly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean containsPointInPolygon(Coordinate p, Polygon poly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines whether a point lies in a LinearRing,
     * using the ring envelope to short-circuit if possible.
     *
     * @param p the point to test
     * @param ring a linear ring
     * @return true if the point lies inside the ring
     */
    private static int locatePointInRing(Coordinate p, LinearRing ring) {
        // short-circuit if point is not in ring envelope
        if (!ring.getEnvelopeInternal().intersects(p))
            return Location.EXTERIOR;
        return PointLocation.locateInRing(p, ring.getCoordinates());
    }

    private Geometry geom;

    /**
     * Create an instance of a point-in-area locator,
     * using the provided areal geometry.
     *
     * @param geom the areal geometry to locate in
     */
    public SimplePointInAreaLocator(Geometry geom) {
        this.geom = geom;
    }

    public int locate(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
