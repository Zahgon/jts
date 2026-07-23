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

import java.util.ArrayList;

/**
 *  Models a collection of {@link Polygon}s.
 *  <p>
 *  As per the OGC SFS specification,
 *  the Polygons in a MultiPolygon may not overlap,
 *  and may only touch at single points.
 *  This allows the topological point-set semantics
 *  to be well-defined.
 *
 * @version 1.7
 */
public class MultiPolygon extends GeometryCollection implements Polygonal {

    private static final long serialVersionUID = -551033529766975875L;

    /**
     *   Constructs a <code>MultiPolygon</code>.
     *
     * @param  polygons        the <code>Polygon</code>s for this <code>MultiPolygon</code>
     *       , or <code>null</code> or an empty array to create the empty geometry.
     *       Elements may be empty <code>Polygon</code>s, but not <code>null</code>
     *       s. The polygons must conform to the assertions specified in the <A
     *       HREF="http://www.opengis.org/techno/specs.htm">OpenGIS Simple Features
     *       Specification for SQL</A> .
     * @param  precisionModel  the specification of the grid of allowable points
     *       for this <code>MultiPolygon</code>
     * @param  SRID            the ID of the Spatial Reference System used by this
     *       <code>MultiPolygon</code>
     *  @deprecated Use GeometryFactory instead
     */
    public MultiPolygon(Polygon[] polygons, PrecisionModel precisionModel, int SRID) {
        this(polygons, new GeometryFactory(precisionModel, SRID));
    }

    /**
     * @param polygons
     *            the <code>Polygon</code>s for this <code>MultiPolygon</code>,
     *            or <code>null</code> or an empty array to create the empty
     *            geometry. Elements may be empty <code>Polygon</code>s, but
     *            not <code>null</code>s. The polygons must conform to the
     *            assertions specified in the <A
     *            HREF="http://www.opengis.org/techno/specs.htm">OpenGIS Simple
     *            Features Specification for SQL</A>.
     */
    public MultiPolygon(Polygon[] polygons, GeometryFactory factory) {
        super(polygons, factory);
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

    /*
  public boolean isSimple() {
    return true;
  }
*/
    public Geometry getBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsExact(Geometry other, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPolygon reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MultiPolygon reverseInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MultiPolygon copyInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getTypeCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
