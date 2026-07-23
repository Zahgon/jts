/*
 * Copyright (c) 2016 Martin Davis.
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
import org.locationtech.jts.geom.Envelope;

/**
 * Computes whether a rectangle intersects line segments.
 * <p>
 * Rectangles contain a large amount of inherent symmetry
 * (or to put it another way, although they contain four
 * coordinates they only actually contain 4 ordinates
 * worth of information).
 * The algorithm used takes advantage of the symmetry of
 * the geometric situation
 * to optimize performance by minimizing the number
 * of line intersection tests.
 *
 * @author Martin Davis
 */
public class RectangleLineIntersector {

    // for intersection testing, don't need to set precision model
    private LineIntersector li = new RobustLineIntersector();

    private Envelope rectEnv;

    private Coordinate diagUp0;

    private Coordinate diagUp1;

    private Coordinate diagDown0;

    private Coordinate diagDown1;

    /**
     * Creates a new intersector for the given query rectangle,
     * specified as an {@link Envelope}.
     *
     * @param rectEnv the query rectangle, specified as an Envelope
     */
    public RectangleLineIntersector(Envelope rectEnv) {
        this.rectEnv = rectEnv;
        /**
         * Up and Down are the diagonal orientations
         * relative to the Left side of the rectangle.
         * Index 0 is the left side, 1 is the right side.
         */
        diagUp0 = new Coordinate(rectEnv.getMinX(), rectEnv.getMinY());
        diagUp1 = new Coordinate(rectEnv.getMaxX(), rectEnv.getMaxY());
        diagDown0 = new Coordinate(rectEnv.getMinX(), rectEnv.getMaxY());
        diagDown1 = new Coordinate(rectEnv.getMaxX(), rectEnv.getMinY());
    }

    public boolean intersects(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
