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

import org.locationtech.jts.algorithm.Angle;
import org.locationtech.jts.algorithm.HCoordinate;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.math.DD;

/**
 * Represents a planar triangle, and provides methods for calculating various
 * properties of triangles.
 *
 * @version 1.7
 */
public class Triangle {

    public static boolean isAcute(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCCW(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean intersects(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HCoordinate perpendicularBisector(Coordinate a, Coordinate b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double circumradius(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the circumcentre of a triangle. The circumcentre is the centre of
     * the circumcircle, the smallest circle which encloses the triangle. It is
     * also the common intersection point of the perpendicular bisectors of the
     * sides of the triangle, and is the only point which has equal distance to
     * all three vertices of the triangle.
     *
     * @param a
     *          a vertex of the triangle
     * @param b
     *          a vertex of the triangle
     * @param c
     *          a vertex of the triangle
     * @return the circumcentre of the triangle
     */
    /*
   * // original non-robust algorithm public static Coordinate
   * circumcentre(Coordinate a, Coordinate b, Coordinate c) { // compute the
   * perpendicular bisector of chord ab HCoordinate cab =
   * perpendicularBisector(a, b); // compute the perpendicular bisector of chord
   * bc HCoordinate cbc = perpendicularBisector(b, c); // compute the
   * intersection of the bisectors (circle radii) HCoordinate hcc = new
   * HCoordinate(cab, cbc); Coordinate cc = null; try { cc = new
   * Coordinate(hcc.getX(), hcc.getY()); } catch (NotRepresentableException ex)
   * { // MD - not sure what we can do to prevent this (robustness problem) //
   * Idea - can we condition which edges we choose? throw new
   * IllegalStateException(ex.getMessage()); }
   * 
   * //System.out.println("Acc = " + a.distance(cc) + ", Bcc = " +
   * b.distance(cc) + ", Ccc = " + c.distance(cc) );
   * 
   * return cc; }
   */
    public static Coordinate circumcentre(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate circumcentreDD(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the determinant of a 2x2 matrix. Uses standard double-precision
     * arithmetic, so is susceptible to round-off error.
     *
     * @param m00
     *          the [0,0] entry of the matrix
     * @param m01
     *          the [0,1] entry of the matrix
     * @param m10
     *          the [1,0] entry of the matrix
     * @param m11
     *          the [1,1] entry of the matrix
     * @return the determinant
     */
    private static double det(double m00, double m01, double m10, double m11) {
        return m00 * m11 - m01 * m10;
    }

    public static Coordinate inCentre(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate centroid(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double length(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double longestSideLength(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate angleBisector(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double area(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double signedArea(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double area3D(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double interpolateZ(Coordinate p, Coordinate v0, Coordinate v1, Coordinate v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The coordinates of the vertices of the triangle
     */
    public Coordinate p0, p1, p2;

    /**
     * Creates a new triangle with the given vertices.
     *
     * @param p0
     *          a vertex
     * @param p1
     *          a vertex
     * @param p2
     *          a vertex
     */
    public Triangle(Coordinate p0, Coordinate p1, Coordinate p2) {
        this.p0 = p0;
        this.p1 = p1;
        this.p2 = p2;
    }

    public Coordinate inCentre() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAcute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCCW() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate circumcentre() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double circumradius() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate centroid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double longestSideLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double area() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double signedArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double area3D() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double interpolateZ(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
