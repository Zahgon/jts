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
 * A bounding container for a {@link Geometry} which is in the shape of a general octagon.
 * The OctagonalEnvelope of a geometric object
 * is a geometry which is a tight bound
 * along the (up to) four extremal rectilinear parallels
 * and along the (up to) four extremal diagonal parallels.
 * Depending on the shape of the contained
 * geometry, the octagon may be degenerate to any extreme
 * (e.g. it may be a rectangle, a line, or a point).
 */
public class OctagonalEnvelope {

    public static Geometry octagonalEnvelope(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double computeA(double x, double y) {
        return x + y;
    }

    private static double computeB(double x, double y) {
        return x - y;
    }

    private static double SQRT2 = Math.sqrt(2.0);

    // initialize in the null state
    private double minX = Double.NaN;

    private double maxX;

    private double minY;

    private double maxY;

    private double minA;

    private double maxA;

    private double minB;

    private double maxB;

    /**
     * Creates a new null bounding octagon
     */
    public OctagonalEnvelope() {
    }

    /**
     * Creates a new null bounding octagon bounding a {@link Coordinate}
     *
     * @param p the coordinate to bound
     */
    public OctagonalEnvelope(Coordinate p) {
        expandToInclude(p);
    }

    /**
     * Creates a new null bounding octagon bounding a pair of {@link Coordinate}s
     *
     * @param p0 a coordinate to bound
     * @param p1 a coordinate to bound
     */
    public OctagonalEnvelope(Coordinate p0, Coordinate p1) {
        expandToInclude(p0);
        expandToInclude(p1);
    }

    /**
     * Creates a new null bounding octagon bounding an {@link Envelope}
     */
    public OctagonalEnvelope(Envelope env) {
        expandToInclude(env);
    }

    /**
     * Creates a new null bounding octagon bounding an {@link OctagonalEnvelope}
     * (the copy constructor).
     */
    public OctagonalEnvelope(OctagonalEnvelope oct) {
        expandToInclude(oct);
    }

    /**
     * Creates a new null bounding octagon bounding a {@link Geometry}
     */
    public OctagonalEnvelope(Geometry geom) {
        expandToInclude(geom);
    }

    public double getMinX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaxX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMinY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaxY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMinA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaxA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMinB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaxB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setToNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandToInclude(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OctagonalEnvelope expandToInclude(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OctagonalEnvelope expandToInclude(OctagonalEnvelope oct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OctagonalEnvelope expandToInclude(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OctagonalEnvelope expandToInclude(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OctagonalEnvelope expandToInclude(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandBy(double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests if the extremal values for this octagon are valid.
     *
     * @return <code>true</code> if this object has valid values
     */
    private boolean isValid() {
        if (isNull())
            return true;
        return minX <= maxX && minY <= maxY && minA <= maxA && minB <= maxB;
    }

    public boolean intersects(OctagonalEnvelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(OctagonalEnvelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry toGeometry(GeometryFactory geomFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class BoundingOctagonComponentFilter implements GeometryComponentFilter {

        OctagonalEnvelope oe;

        BoundingOctagonComponentFilter(OctagonalEnvelope oe) {
            this.oe = oe;
        }

        public void filter(Geometry geom) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
