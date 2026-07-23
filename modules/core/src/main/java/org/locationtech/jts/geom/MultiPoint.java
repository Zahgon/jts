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
 *  Models a collection of {@link Point}s.
 *  <p>
 *  Any collection of Points is a valid MultiPoint.
 *
 * @version 1.7
 */
public class MultiPoint extends GeometryCollection implements Puntal {

    private static final long serialVersionUID = -8048474874175355449L;

    /**
     *   Constructs a <code>MultiPoint</code>.
     *
     * @param  points          the <code>Point</code>s for this <code>MultiPoint</code>
     *       , or <code>null</code> or an empty array to create the empty geometry.
     *       Elements may be empty <code>Point</code>s, but not <code>null</code>s.
     * @param  precisionModel  the specification of the grid of allowable points
     *       for this <code>MultiPoint</code>
     * @param  SRID            the ID of the Spatial Reference System used by this
     *       <code>MultiPoint</code>
     *  @deprecated Use GeometryFactory instead
     */
    public MultiPoint(Point[] points, PrecisionModel precisionModel, int SRID) {
        super(points, new GeometryFactory(precisionModel, SRID));
    }

    /**
     * @param  points          the <code>Point</code>s for this <code>MultiPoint</code>
     *       , or <code>null</code> or an empty array to create the empty geometry.
     *       Elements may be empty <code>Point</code>s, but not <code>null</code>s.
     */
    public MultiPoint(Point[] points, GeometryFactory factory) {
        super(points, factory);
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDimension(int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBoundaryDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPoint reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MultiPoint reverseInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsExact(Geometry other, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate getCoordinate(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MultiPoint copyInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getTypeCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
