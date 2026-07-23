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

import org.locationtech.jts.algorithm.Angle;
import org.locationtech.jts.algorithm.CGAlgorithmsDD;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.util.Assert;

/**
 * A 2-dimensional mathematical vector represented by double-precision X and Y components.
 *
 * @author mbdavis
 */
public class Vector2D {

    public static Vector2D create(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector2D create(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector2D create(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Vector2D create(Coordinate from, Coordinate to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The X component of this vector.
     */
    private double x;

    /**
     * The Y component of this vector.
     */
    private double y;

    public Vector2D() {
        this(0.0, 0.0);
    }

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Vector2D(Vector2D v) {
        x = v.x;
        y = v.y;
    }

    public Vector2D(Coordinate from, Coordinate to) {
        x = to.x - from.x;
        y = to.y - from.y;
    }

    public Vector2D(Coordinate v) {
        x = v.x;
        y = v.y;
    }

    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getComponent(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D add(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D subtract(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D multiply(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D divide(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D negate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double lengthSquared() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D average(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D weightedSum(Vector2D v, double frac) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distance(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double dot(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double angle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double angle(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double angleTo(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D rotate(double angle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vector2D rotateByQuarterCircle(int numQuarters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isParallel(Vector2D v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate translate(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate toCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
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
