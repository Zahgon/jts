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
package org.locationtech.jts.geom;

/**
 * Utility functions for working with quadrants of the Euclidean plane.
 * <p>
 * Quadrants are referenced and numbered as follows:
 * <pre>
 * 1 - NW | 0 - NE
 * -------+-------
 * 2 - SW | 3 - SE
 * </pre>
 *
 * @version 1.7
 */
public class Quadrant {

    public static final int NE = 0;

    public static final int NW = 1;

    public static final int SW = 2;

    public static final int SE = 3;

    public static int quadrant(double dx, double dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int quadrant(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOpposite(int quad1, int quad2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int commonHalfPlane(int quad1, int quad2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInHalfPlane(int quad, int halfPlane) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNorthern(int quad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
