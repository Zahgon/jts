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
package org.locationtech.jtstest.function;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jtstest.geomfunction.Metadata;

public class EditFunctions {

    @Metadata(description = "Add a hole (closed line or polygon) to a polygon")
    public static Geometry addHole(Geometry polyGeom, Geometry hole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] extractLine(Geometry hole) {
        if (hole instanceof Polygon) {
            return ((Polygon) hole).getExteriorRing().getCoordinates();
        }
        return hole.getCoordinates();
    }
}
