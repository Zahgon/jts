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
package org.locationtech.jts.math;

import org.locationtech.jts.geom.Coordinate;

/**
 * Represents a vector in 3-dimensional Cartesian space.
 *
 * @author mdavis
 */
public class Vector3D {

    public static double dot(Coordinate A, Coordinate B, Coordinate C, Coordinate D) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector3D create(double x, double y, double z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector3D create(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double dot(Coordinate v1, Coordinate v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double x;

    private double y;

    private double z;

    /**
     * Creates a new 3D vector from a {@link Coordinate}. The coordinate should have
     * the X,Y and Z ordinates specified.
     *
     * @param v the Coordinate to copy
     */
    public Vector3D(Coordinate v) {
        x = v.x;
        y = v.y;
        z = v.getZ();
    }

    /**
     * Creates a new vector with the direction and magnitude
     * of the difference between the
     * <tt>to</tt> and <tt>from</tt> {@link Coordinate}s.
     *
     * @param from the origin Coordinate
     * @param to the destination Coordinate
     */
    public Vector3D(Coordinate from, Coordinate to) {
        x = to.x - from.x;
        y = to.y - from.y;
        z = to.getZ() - from.getZ();
    }

    /**
     * Creates a vector with the givne components.
     *
     * @param x the X component
     * @param y the Y component
     * @param z the Z component
     */
    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector3D add(Vector3D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector3D subtract(Vector3D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector3D divide(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double dot(Vector3D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double length(Coordinate v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector3D normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate normalize(Coordinate v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
