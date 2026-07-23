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
package org.locationtech.jts.algorithm;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Polygonal;

/**
 * Counts the number of segments crossed by a horizontal ray extending to the right
 * from a given point, in an incremental fashion.
 * This can be used to determine whether a point lies in a {@link Polygonal} geometry.
 * The class determines the situation where the point lies exactly on a segment.
 * When being used for Point-In-Polygon determination, this case allows short-circuiting
 * the evaluation.
 * <p>
 * This class handles polygonal geometries with any number of shells and holes.
 * The orientation of the shell and hole rings is unimportant.
 * In order to compute a correct location for a given polygonal geometry,
 * it is essential that <b>all</b> segments are counted which
 * <ul>
 * <li>touch the ray
 * <li>lie in in any ring which may contain the point
 * </ul>
 * The only exception is when the point-on-segment situation is detected, in which
 * case no further processing is required.
 * The implication of the above rule is that segments
 * which can be a priori determined to <i>not</i> touch the ray
 * (i.e. by a test of their bounding box or Y-extent)
 * do not need to be counted.  This allows for optimization by indexing.
 * <p>
 * This implementation uses the extended-precision orientation test,
 * to provide maximum robustness and consistency within
 * other algorithms.
 *
 * @author Martin Davis
 */
public class RayCrossingCounter {

    public static int locatePointInRing(Coordinate p, Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int locatePointInRing(Coordinate p, CoordinateSequence ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate p;

    private int crossingCount = 0;

    // true if the test point lies on an input segment
    private boolean isPointOnSegment = false;

    public RayCrossingCounter(Coordinate p) {
        this.p = p;
    }

    public void countSegment(Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPointInPolygon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
