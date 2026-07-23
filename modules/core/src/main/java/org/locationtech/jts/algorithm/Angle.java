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

/**
 * Utility functions for working with angles.
 * Unless otherwise noted, methods in this class express angles in radians.
 */
@SuppressWarnings("DuplicatedCode")
public class Angle {

    /**
     * The value of 2*Pi
     */
    public static final double PI_TIMES_2 = 2.0 * Math.PI;

    /**
     * The value of Pi/2
     */
    public static final double PI_OVER_2 = Math.PI / 2.0;

    /**
     * The value of Pi/4
     */
    public static final double PI_OVER_4 = Math.PI / 4.0;

    /**
     * Constant representing counterclockwise orientation
     */
    public static final int COUNTERCLOCKWISE = Orientation.COUNTERCLOCKWISE;

    /**
     * Constant representing clockwise orientation
     */
    public static final int CLOCKWISE = Orientation.CLOCKWISE;

    /**
     * Constant representing no orientation
     */
    public static final int NONE = Orientation.COLLINEAR;

    private Angle() {
    }

    public static double toDegrees(double radians) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double toRadians(double angleDegrees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double angle(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double angle(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAcute(Coordinate p0, Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isObtuse(Coordinate p0, Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double angleBetween(Coordinate tip1, Coordinate tail, Coordinate tip2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double angleBetweenOriented(Coordinate tip1, Coordinate tail, Coordinate tip2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double bisector(Coordinate tip1, Coordinate tail, Coordinate tip2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double interiorAngle(Coordinate p0, Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getTurn(double ang1, double ang2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double normalize(double angle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double normalizePositive(double angle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double diff(double ang1, double ang2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double sinSnap(double ang) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double cosSnap(double ang) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate project(Coordinate p, double angle, double dist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
