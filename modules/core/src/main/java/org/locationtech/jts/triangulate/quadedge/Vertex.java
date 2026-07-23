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
package org.locationtech.jts.triangulate.quadedge;

import org.locationtech.jts.algorithm.HCoordinate;
import org.locationtech.jts.algorithm.NotRepresentableException;
import org.locationtech.jts.geom.Coordinate;

/**
 * Models a site (node) in a {@link QuadEdgeSubdivision}.
 * The sites can be points on a line string representing a
 * linear site.
 * <p>
 * The vertex can be considered as a vector with a norm, length, inner product, cross
 * product, etc. Additionally, point relations (e.g., is a point to the left of a line, the circle
 * defined by this point and two others, etc.) are also defined in this class.
 * <p>
 * It is common to want to attach user-defined data to
 * the vertices of a subdivision.
 * One way to do this is to subclass <tt>Vertex</tt>
 * to carry any desired information.
 *
 * @author David Skea
 * @author Martin Davis
 */
public class Vertex {

    public static final int LEFT = 0;

    public static final int RIGHT = 1;

    public static final int BEYOND = 2;

    public static final int BEHIND = 3;

    public static final int BETWEEN = 4;

    public static final int ORIGIN = 5;

    public static final int DESTINATION = 6;

    private Coordinate p;

    // private int edgeNumber = -1;
    public Vertex(double _x, double _y) {
        p = new Coordinate(_x, _y);
    }

    public Vertex(double _x, double _y, double _z) {
        p = new Coordinate(_x, _y, _z);
    }

    public Vertex(Coordinate _p) {
        p = new Coordinate(_p);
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

    public void setZ(double _z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Vertex _x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Vertex _x, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int classify(Vertex p0, Vertex p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double crossProduct(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double dot(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Vertex times(double c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Vector addition */
    Vertex sum(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* and subtraction */
    Vertex sub(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* magnitude of vector */
    double magn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* returns k X v (cross product). this is a vector perpendicular to v */
    Vertex cross() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ************************************************************
     */
    /**
     * ********************************************************************************************
     *  Geometric primitives /
     * ********************************************************************************************
     */
    public boolean isInCircle(Vertex a, Vertex b, Vertex c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isCCW(Vertex b, Vertex c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean rightOf(QuadEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean leftOf(QuadEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private HCoordinate bisector(Vertex a, Vertex b) {
        // returns the perpendicular bisector of the line segment ab
        double dx = b.getX() - a.getX();
        double dy = b.getY() - a.getY();
        HCoordinate l1 = new HCoordinate(a.getX() + dx / 2.0, a.getY() + dy / 2.0, 1.0);
        HCoordinate l2 = new HCoordinate(a.getX() - dy + dx / 2.0, a.getY() + dx + dy / 2.0, 1.0);
        return new HCoordinate(l1, l2);
    }

    private double distance(Vertex v1, Vertex v2) {
        return Math.sqrt(Math.pow(v2.getX() - v1.getX(), 2.0) + Math.pow(v2.getY() - v1.getY(), 2.0));
    }

    public double circumRadiusRatio(Vertex b, Vertex c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vertex midPoint(Vertex a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vertex circleCenter(Vertex b, Vertex c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double interpolateZValue(Vertex v0, Vertex v1, Vertex v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double interpolateZ(Coordinate p, Coordinate v0, Coordinate v1, Coordinate v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double interpolateZ(Coordinate p, Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
