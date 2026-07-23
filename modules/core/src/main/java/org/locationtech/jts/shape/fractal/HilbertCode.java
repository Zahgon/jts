/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.shape.fractal;

import org.locationtech.jts.geom.Coordinate;

/**
 * Encodes points as the index along finite planar Hilbert curves.
 * <p>
 * The planar Hilbert Curve is a continuous space-filling curve.
 * In the limit the Hilbert curve has infinitely many vertices and fills
 * the space of the unit square.
 * A sequence of finite approximations to the infinite Hilbert curve
 * is defined by the level number.
 * The finite Hilbert curve at level n H<sub>n</sub> contains 2<sup>n + 1</sup> points.
 * Each finite Hilbert curve defines an ordering of the
 * points in the 2-dimensional range square containing the curve.
 * Curves fills the range square of side 2<sup>level</sup>.
 * Curve points have ordinates in the range [0, 2<sup>level</sup> - 1].
 * The index of a point along a Hilbert curve is called the Hilbert code.
 * The code for a given point is specific to the level chosen.
 * <p>
 * This implementation represents codes using 32-bit integers.
 * This allows levels 0 to 16 to be handled.
 * The class supports encoding points in the range of a given level curve
 * and decoding the point for a given code value.
 * <p>
 * The Hilbert order has the property that it tends to preserve locality.
 * This means that codes which are near in value will have spatially proximate
 * points.  The converse is not always true - the delta between
 * codes for nearby points is not always small.  But the average delta
 * is small enough that the Hilbert order is an effective way of linearizing space
 * to support range queries.
 *
 * @author Martin Davis
 *
 * @see HilbertCurveBuilder
 * @see MortonCode
 */
public class HilbertCode {

    /**
     * The maximum curve level that can be represented.
     */
    public static final int MAX_LEVEL = 16;

    public static int size(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int maxOrdinate(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int level(int numPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void checkLevel(int level) {
        if (level > MAX_LEVEL) {
            throw new IllegalArgumentException("Level must be in range 0 to " + MAX_LEVEL);
        }
    }

    public static int encode(int level, int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clamps a level to the range valid for
     * the index algorithm used.
     *
     * @param level the level of a Hilbert curve
     * @return a valid level
     */
    private static int levelClamp(int level) {
        // clamp order to [1, 16]
        int lvl = level < 1 ? 1 : level;
        lvl = lvl > MAX_LEVEL ? MAX_LEVEL : lvl;
        return lvl;
    }

    public static Coordinate decode(int level, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long prefixScan(long x) {
        x = (x >> 8) ^ x;
        x = (x >> 4) ^ x;
        x = (x >> 2) ^ x;
        x = (x >> 1) ^ x;
        return x;
    }

    private static long deinterleave(int x) {
        x = x & 0x55555555;
        x = (x | (x >> 1)) & 0x33333333;
        x = (x | (x >> 2)) & 0x0F0F0F0F;
        x = (x | (x >> 4)) & 0x00FF00FF;
        x = (x | (x >> 8)) & 0x0000FFFF;
        return x;
    }
}
