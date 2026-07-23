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
import org.locationtech.jts.geom.impl.CoordinateArraySequence;

/**
 * Functions to compute the orientation of basic geometric structures
 * including point triplets (triangles) and rings.
 * Orientation is a fundamental property of planar geometries
 * (and more generally geometry on two-dimensional manifolds).
 * <p>
 * Determining triangle orientation
 * is notoriously subject to numerical precision errors
 * in the case of collinear or nearly collinear points.
 * JTS uses extended-precision arithmetic to increase
 * the robustness of the computation.
 *
 * @author Martin Davis
 */
public class Orientation {

    /**
     * A value that indicates an orientation of clockwise, or a right turn.
     */
    public static final int CLOCKWISE = -1;

    /**
     * A value that indicates an orientation of clockwise, or a right turn.
     */
    public static final int RIGHT = CLOCKWISE;

    /**
     * A value that indicates an orientation of counterclockwise, or a left turn.
     */
    public static final int COUNTERCLOCKWISE = 1;

    /**
     * A value that indicates an orientation of counterclockwise, or a left turn.
     */
    public static final int LEFT = COUNTERCLOCKWISE;

    /**
     * A value that indicates an orientation of collinear, or no turn (straight).
     */
    public static final int COLLINEAR = 0;

    /**
     * A value that indicates an orientation of collinear, or no turn (straight).
     */
    public static final int STRAIGHT = COLLINEAR;

    public static int index(Coordinate p1, Coordinate p2, Coordinate q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCCW(Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCCW(CoordinateSequence ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCCWArea(Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
