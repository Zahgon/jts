/*
 * Copyright (c) 2023 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.geom.util;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Polygon;

/**
 * Extracts the {@link Polygon} and {@link MultiPolygon} elements from a {@link Geometry}.
 */
public class PolygonalExtracter {

    public static List<Geometry> getPolygonals(Geometry geom, List<Geometry> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Geometry> getPolygonals(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
