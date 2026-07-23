/*
 * Copyright (c) 2021 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.io.geojson;

import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Polygon;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilities to modify the ring orientation of polygonal geometries.
 */
public class OrientationTransformer {

    public static Geometry transformCCW(final Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Polygon transformCCW(Polygon polygon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinearRing transformCCW(LinearRing ring, boolean isExteriorRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
