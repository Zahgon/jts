/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.union;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.locationtech.jts.geom.Dimension;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.GeometryFilter;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.util.Assert;

/**
 * Extracts atomic elements from
 * input geometries or collections,
 * recording the dimension found.
 * Empty geometries are discarded since they
 * do not contribute to the result of {@link UnaryUnionOp}.
 *
 * @author Martin Davis
 */
class InputExtracter implements GeometryFilter {

    public static InputExtracter extract(Collection<Geometry> geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputExtracter extract(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GeometryFactory geomFactory = null;

    private List<Polygon> polygons = new ArrayList<Polygon>();

    private List<LineString> lines = new ArrayList<LineString>();

    private List<Point> points = new ArrayList<Point>();

    /**
     * The default dimension for an empty GeometryCollection
     */
    private int dimension = Dimension.FALSE;

    public InputExtracter() {
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFactory getFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getExtract(int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void add(Collection<Geometry> geoms) {
        for (Geometry geom : geoms) {
            add(geom);
        }
    }

    private void add(Geometry geom) {
        if (geomFactory == null)
            geomFactory = geom.getFactory();
        geom.apply(this);
    }

    @Override
    public void filter(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void recordDimension(int dim) {
        if (dim > dimension)
            dimension = dim;
    }
}
