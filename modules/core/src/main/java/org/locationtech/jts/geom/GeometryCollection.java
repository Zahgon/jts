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
import java.util.TreeSet;
import org.locationtech.jts.util.Assert;

/**
 *  Models a collection of {@link Geometry}s of
 *  arbitrary type and dimension.
 *
 * @version 1.7
 */
public class GeometryCollection extends Geometry {

    //  With contributions from Markus Schaber [schabios@logi-track.com] 2004-03-26
    private static final long serialVersionUID = -5694727726395021467L;

    /**
     *  Internal representation of this <code>GeometryCollection</code>.
     */
    protected Geometry[] geometries;

    /**
     * @deprecated Use GeometryFactory instead
     */
    public GeometryCollection(Geometry[] geometries, PrecisionModel precisionModel, int SRID) {
        this(geometries, new GeometryFactory(precisionModel, SRID));
    }

    /**
     * @param geometries
     *            the <code>Geometry</code>s for this <code>GeometryCollection</code>,
     *            or <code>null</code> or an empty array to create the empty
     *            geometry. Elements may be empty <code>Geometry</code>s,
     *            but not <code>null</code>s.
     */
    public GeometryCollection(Geometry[] geometries, GeometryFactory factory) {
        super(factory);
        if (geometries == null) {
            geometries = new Geometry[] {};
        }
        if (hasNullElements(geometries)) {
            throw new IllegalArgumentException("geometries must not contain null elements");
        }
        this.geometries = geometries;
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    public int getNumGeometries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometryN(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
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

    protected GeometryCollection copyInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Envelope computeEnvelopeInternal() {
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

    public GeometryCollection reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GeometryCollection reverseInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
