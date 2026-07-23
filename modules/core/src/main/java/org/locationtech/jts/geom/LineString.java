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

import org.locationtech.jts.algorithm.Length;
import org.locationtech.jts.operation.BoundaryOp;

/**
 *   Models an OGC-style <code>LineString</code>.
 *   A LineString consists of a sequence of two or more vertices,
 *   along with all points along the linearly-interpolated curves
 *   (line segments) between each
 *   pair of consecutive vertices.
 *   Consecutive vertices may be equal.
 *   The line segments in the line may intersect each other (in other words,
 *   the linestring may "curl back" in itself and self-intersect.
 *   Linestrings with exactly two identical points are invalid.
 *   <p>
 *  A linestring must have either 0 or 2 or more points.
 *  If these conditions are not met, the constructors throw
 *  an {@link IllegalArgumentException}
 *
 * @version 1.7
 */
public class LineString extends Geometry implements Lineal {

    private static final long serialVersionUID = 3110669828065365560L;

    /**
     * The minimum number of vertices allowed in a valid non-empty linestring.
     * Empty linestrings with 0 vertices are also valid.
     */
    public static final int MINIMUM_VALID_SIZE = 2;

    /**
     *  The points of this <code>LineString</code>.
     */
    protected CoordinateSequence points;

    /**
     *   Constructs a <code>LineString</code> with the given points.
     *
     * @param  points the points of the linestring, or <code>null</code>
     *       to create the empty geometry. This array must not contain <code>null</code>
     *       elements. Consecutive points may be equal.
     * @param  precisionModel  the specification of the grid of allowable points
     *       for this <code>LineString</code>
     * @param  SRID            the ID of the Spatial Reference System used by this
     *       <code>LineString</code>
     *  @throws IllegalArgumentException if too few points are provided
     */
    /**
     * @deprecated Use GeometryFactory instead
     */
    public LineString(Coordinate[] points, PrecisionModel precisionModel, int SRID) {
        super(new GeometryFactory(precisionModel, SRID));
        init(getFactory().getCoordinateSequenceFactory().create(points));
    }

    /**
     *  Constructs a <code>LineString</code> with the given points.
     *
     * @param  points the points of the linestring, or <code>null</code>
     *       to create the empty geometry.
     *  @throws IllegalArgumentException if too few points are provided
     */
    public LineString(CoordinateSequence points, GeometryFactory factory) {
        super(factory);
        init(points);
    }

    private void init(CoordinateSequence points) {
        if (points == null) {
            points = getFactory().getCoordinateSequenceFactory().create(new Coordinate[] {});
        }
        if (points.size() > 0 && points.size() < MINIMUM_VALID_SIZE) {
            throw new IllegalArgumentException("Invalid number of points in LineString (found " + points.size() + " - must be 0 or >= " + MINIMUM_VALID_SIZE + ")");
        }
        this.points = points;
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence getCoordinateSequence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinateN(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBoundaryDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point getPointN(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point getStartPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point getEndPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected LineString reverseInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCoordinate(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Envelope computeEnvelopeInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsExact(Geometry other, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(CoordinateFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(CoordinateSequenceFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(GeometryFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(GeometryComponentFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected LineString copyInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isEquivalentClass(Geometry other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int compareToSameClass(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int compareToSameClass(Object o, CoordinateSequenceComparator comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getTypeCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
