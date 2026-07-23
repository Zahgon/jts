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
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.math.MathUtil;

/**
 * Specifies and implements various fundamental Computational Geometric
 * algorithms. The algorithms supplied in this class are robust for
 * double-precision floating point.
 *
 * @version 1.7
 * @deprecated See {@link Length}, {@link Area}, {@link Distance},
 *             {@link Orientation}, {@link PointLocation}
 */
public class CGAlgorithms {

    /**
     * A value that indicates an orientation of clockwise, or a right turn.
     *
     * @deprecated Use {@link Orientation#CLOCKWISE} instead.
     */
    public static final int CLOCKWISE = -1;

    /**
     * A value that indicates an orientation of clockwise, or a right turn.
     *
     * @deprecated Use {@link Orientation#RIGHT} instead.
     */
    public static final int RIGHT = CLOCKWISE;

    /**
     * A value that indicates an orientation of counterclockwise, or a left turn.
     *
     * @deprecated Use {@link Orientation#COUNTERCLOCKWISE} instead.
     */
    public static final int COUNTERCLOCKWISE = 1;

    /**
     * A value that indicates an orientation of counterclockwise, or a left turn.
     *
     * @deprecated Use {@link Orientation#LEFT} instead.
     */
    public static final int LEFT = COUNTERCLOCKWISE;

    /**
     * A value that indicates an orientation of collinear, or no turn (straight).
     *
     * @deprecated Use {@link Orientation#COLLINEAR} instead.
     */
    public static final int COLLINEAR = 0;

    /**
     * A value that indicates an orientation of collinear, or no turn (straight).
     *
     * @deprecated Use {@link Orientation#STRAIGHT} instead.
     */
    public static final int STRAIGHT = COLLINEAR;

    public static int orientationIndex(Coordinate p1, Coordinate p2, Coordinate q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CGAlgorithms() {
    }

    public static boolean isPointInRing(Coordinate p, Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int locatePointInRing(Coordinate p, Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOnLine(Coordinate p, Coordinate[] pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCCW(Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int computeOrientation(Coordinate p1, Coordinate p2, Coordinate q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double distancePointLine(Coordinate p, Coordinate A, Coordinate B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double distancePointLinePerpendicular(Coordinate p, Coordinate A, Coordinate B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double distancePointLine(Coordinate p, Coordinate[] line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double distanceLineLine(Coordinate A, Coordinate B, Coordinate C, Coordinate D) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double signedArea(Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double signedArea(CoordinateSequence ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double length(CoordinateSequence pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
