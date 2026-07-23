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

import java.util.Arrays;
import org.locationtech.jts.algorithm.Area;
import org.locationtech.jts.algorithm.Orientation;

/**
 *  Represents a polygon with linear edges, which may include holes.
 *  The outer boundary (shell)
 *  and inner boundaries (holes) of the polygon are represented by {@link LinearRing}s.
 *  The boundary rings of the polygon may have any orientation.
 *  Polygons are closed, simple geometries by definition.
 *  <p>
 *  The polygon model conforms to the assertions specified in the
 *  <A HREF="http://www.opengis.org/techno/specs.htm">OpenGIS Simple Features
 *  Specification for SQL</A>.
 *  <p>
 *  A <code>Polygon</code> is topologically valid if and only if:
 *  <ul>
 *  <li>the coordinates which define it are valid coordinates
 *  <li>the linear rings for the shell and holes are valid
 *  (i.e. are closed and do not self-intersect)
 *  <li>holes touch the shell or another hole at at most one point
 *  (which implies that the rings of the shell and holes must not cross)
 *  <li>the interior of the polygon is connected,
 *  or equivalently no sequence of touching holes
 *  makes the interior of the polygon disconnected
 *  (i.e. effectively split the polygon into two pieces).
 *  </ul>
 *
 * @version 1.7
 */
public class Polygon extends Geometry implements Polygonal {

    private static final long serialVersionUID = -3494792200821764533L;

    /**
     *  The exterior boundary,
     * or <code>null</code> if this <code>Polygon</code>
     *  is empty.
     */
    protected LinearRing shell = null;

    /**
     * The interior boundaries, if any.
     * This instance var is never null.
     * If there are no holes, the array is of zero length.
     */
    protected LinearRing[] holes;

    /**
     *   Constructs a <code>Polygon</code> with the given exterior boundary.
     *
     * @param  shell           the outer boundary of the new <code>Polygon</code>,
     *       or <code>null</code> or an empty <code>LinearRing</code> if the empty
     *       geometry is to be created.
     * @param  precisionModel  the specification of the grid of allowable points
     *       for this <code>Polygon</code>
     * @param  SRID            the ID of the Spatial Reference System used by this
     *       <code>Polygon</code>
     *  @deprecated Use GeometryFactory instead
     */
    public Polygon(LinearRing shell, PrecisionModel precisionModel, int SRID) {
        this(shell, new LinearRing[] {}, new GeometryFactory(precisionModel, SRID));
    }

    /**
     *   Constructs a <code>Polygon</code> with the given exterior boundary and
     *   interior boundaries.
     *
     * @param  shell           the outer boundary of the new <code>Polygon</code>,
     *       or <code>null</code> or an empty <code>LinearRing</code> if the empty
     *       geometry is to be created.
     * @param  holes           the inner boundaries of the new <code>Polygon</code>
     *       , or <code>null</code> or empty <code>LinearRing</code>s if the empty
     *       geometry is to be created.
     * @param  precisionModel  the specification of the grid of allowable points
     *       for this <code>Polygon</code>
     * @param  SRID            the ID of the Spatial Reference System used by this
     *       <code>Polygon</code>
     *  @deprecated Use GeometryFactory instead
     */
    public Polygon(LinearRing shell, LinearRing[] holes, PrecisionModel precisionModel, int SRID) {
        this(shell, holes, new GeometryFactory(precisionModel, SRID));
    }

    /**
     *   Constructs a <code>Polygon</code> with the given exterior boundary and
     *   interior boundaries.
     *
     * @param  shell           the outer boundary of the new <code>Polygon</code>,
     *       or <code>null</code> or an empty <code>LinearRing</code> if the empty
     *       geometry is to be created.
     * @param  holes           the inner boundaries of the new <code>Polygon</code>
     *       , or <code>null</code> or empty <code>LinearRing</code>s if the empty
     *       geometry is to be created.
     */
    public Polygon(LinearRing shell, LinearRing[] holes, GeometryFactory factory) {
        super(factory);
        if (shell == null) {
            shell = getFactory().createLinearRing();
        }
        if (holes == null) {
            holes = new LinearRing[] {};
        }
        if (hasNullElements(holes)) {
            throw new IllegalArgumentException("holes must not contain null elements");
        }
        if (shell.isEmpty() && hasNonEmptyElements(holes)) {
            throw new IllegalArgumentException("shell is empty but holes are not");
        }
        this.shell = shell;
        this.holes = holes;
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumPoints() {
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

    public boolean isRectangle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearRing getExteriorRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumInteriorRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearRing getInteriorRingN(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getBoundary() {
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

    protected Polygon copyInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry convexHull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void normalize() {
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

    private LinearRing normalized(LinearRing ring, boolean clockwise) {
        LinearRing res = (LinearRing) ring.copy();
        normalize(res, clockwise);
        return res;
    }

    private void normalize(LinearRing ring, boolean clockwise) {
        if (ring.isEmpty()) {
            return;
        }
        CoordinateSequence seq = ring.getCoordinateSequence();
        int minCoordinateIndex = CoordinateSequences.minCoordinateIndex(seq, 0, seq.size() - 2);
        CoordinateSequences.scroll(seq, minCoordinateIndex, true);
        if (Orientation.isCCW(seq) == clockwise)
            CoordinateSequences.reverse(seq);
    }

    public Polygon reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Polygon reverseInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
