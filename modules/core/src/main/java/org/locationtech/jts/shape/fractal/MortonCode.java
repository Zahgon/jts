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
 * Encodes points as the index along the planar Morton (Z-order) curve.
 * <p>
 * The planar Morton (Z-order) curve is a continuous space-filling curve.
 * The Morton curve defines an ordering of the
 * points in the positive quadrant of the plane.
 * The index of a point along the Morton curve is called the Morton code.
 * <p>
 * A sequence of subsets of the Morton curve can be defined by a level number.
 * Each level subset occupies a square range.
 * The curve at level n M<sub>n</sub> contains 2<sup>n + 1</sup> points.
 * It fills the range square of side 2<sup>level</sup>.
 * Curve points have ordinates in the range [0, 2<sup>level</sup> - 1].
 * The code for a given point is identical at all levels.
 * The level simply determines the number of points in the curve subset
 * and the size of the range square.
 * <p>
 * This implementation represents codes using 32-bit integers.
 * This allows levels 0 to 16 to be handled.
 * The class supports encoding points
 * and decoding the point for a given code value.
 * <p>
 * The Morton order has the property that it tends to preserve locality.
 * This means that codes which are near in value will have spatially proximate
 * points.  The converse is not always true - the delta between
 * codes for nearby points is not always small.  But the average delta
 * is small enough that the Morton order is an effective way of linearizing space
 * to support range queries.
 *
 * @author Martin Davis
 *
 * @see MortonCurveBuilder
 * @see HilbertCode
 */
public class MortonCode {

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

    public static int encode(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int interleave(int x) {
        // x = ---- ---- ---- ---- fedc ba98 7654 3210
        x &= 0x0000ffff;
        // x = ---- ---- fedc ba98 ---- ---- 7654 3210
        x = (x ^ (x << 8)) & 0x00ff00ff;
        // x = ---- fedc ---- ba98 ---- 7654 ---- 3210
        x = (x ^ (x << 4)) & 0x0f0f0f0f;
        // x = --fe --dc --ba --98 --76 --54 --32 --10
        x = (x ^ (x << 2)) & 0x33333333;
        // x = -f-e -d-c -b-a -9-8 -7-6 -5-4 -3-2 -1-0
        x = (x ^ (x << 1)) & 0x55555555;
        return x;
    }

    public static Coordinate decode(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
