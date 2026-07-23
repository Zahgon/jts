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

import org.locationtech.jts.util.Assert;

/**
 *  Represents a single point.
 *
 *  A <code>Point</code> is topologically valid if and only if:
 *  <ul>
 *  <li>the coordinate which defines it (if any) is a valid coordinate
 *  (i.e. does not have an <code>NaN</code> X or Y ordinate)
 *  </ul>
 *
 * @version 1.7
 */
public class Point extends Geometry implements Puntal {

    private static final long serialVersionUID = 4902022702746614570L;

    /**
     *  The <code>Coordinate</code> wrapped by this <code>Point</code>.
     */
    private CoordinateSequence coordinates;

    /**
     *   Constructs a <code>Point</code> with the given coordinate.
     *
     * @param  coordinate      the coordinate on which to base this <code>Point</code>
     *       , or <code>null</code> to create the empty geometry.
     * @param  precisionModel  the specification of the grid of allowable points
     *       for this <code>Point</code>
     * @param  SRID            the ID of the Spatial Reference System used by this
     *       <code>Point</code>
     *  @deprecated Use GeometryFactory instead
     */
    public Point(Coordinate coordinate, PrecisionModel precisionModel, int SRID) {
        super(new GeometryFactory(precisionModel, SRID));
        init(getFactory().getCoordinateSequenceFactory().create(coordinate != null ? new Coordinate[] { coordinate } : new Coordinate[] {}));
    }

    /**
     * @param  coordinates      contains the single coordinate on which to base this <code>Point</code>
     *       , or <code>null</code> to create the empty geometry.
     */
    public Point(CoordinateSequence coordinates, GeometryFactory factory) {
        super(factory);
        init(coordinates);
    }

    private void init(CoordinateSequence coordinates) {
        if (coordinates == null) {
            coordinates = getFactory().getCoordinateSequenceFactory().create(new Coordinate[] {});
        }
        Assert.isTrue(coordinates.size() <= 1);
        this.coordinates = coordinates;
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSimple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBoundaryDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryType() {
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

    protected Point copyInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Point reverseInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int compareToSameClass(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int compareToSameClass(Object other, CoordinateSequenceComparator comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getTypeCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence getCoordinateSequence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
