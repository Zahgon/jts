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

import org.locationtech.jts.operation.BoundaryOp;

/**
 *  Models a collection of {@link LineString}s.
 *  <p>
 *  Any collection of LineStrings is a valid MultiLineString.
 *
 * @version 1.7
 */
public class MultiLineString extends GeometryCollection implements Lineal {

    private static final long serialVersionUID = 8166665132445433741L;

    /**
     *   Constructs a <code>MultiLineString</code>.
     *
     * @param  lineStrings     the <code>LineString</code>s for this <code>MultiLineString</code>
     *       , or <code>null</code> or an empty array to create the empty geometry.
     *       Elements may be empty <code>LineString</code>s, but not <code>null</code>
     *       s.
     * @param  precisionModel  the specification of the grid of allowable points
     *       for this <code>MultiLineString</code>
     * @param  SRID            the ID of the Spatial Reference System used by this
     *       <code>MultiLineString</code>
     *  @deprecated Use GeometryFactory instead
     */
    public MultiLineString(LineString[] lineStrings, PrecisionModel precisionModel, int SRID) {
        super(lineStrings, new GeometryFactory(precisionModel, SRID));
    }

    /**
     * @param lineStrings
     *            the <code>LineString</code>s for this <code>MultiLineString</code>,
     *            or <code>null</code> or an empty array to create the empty
     *            geometry. Elements may be empty <code>LineString</code>s,
     *            but not <code>null</code>s.
     */
    public MultiLineString(LineString[] lineStrings, GeometryFactory factory) {
        super(lineStrings, factory);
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

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiLineString reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MultiLineString reverseInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MultiLineString copyInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsExact(Geometry other, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getTypeCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
