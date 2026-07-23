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

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.BoundaryNodeRule;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.GeometryFixer;
import org.locationtech.jts.operation.valid.IsSimpleOp;
import org.locationtech.jts.operation.valid.IsValidOp;
import org.locationtech.jts.operation.valid.TopologyValidationError;
import org.locationtech.jtstest.geomfunction.Metadata;

public class ValidationFunctions {

    public static Geometry invalidLocations(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry invalidGeoms(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValidAllowInvertedRing(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry fixInvalid(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry fixIfInvalid(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry fixInvalidKeepCollapse(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSimple(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Finds all non-simple points using the OGC Mod-2 Boundary Node Rule")
    public static Geometry nonSimpleAllPoints(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Find a non-simple point")
    public static Geometry nonSimplePoint(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Finds all non-simple points using the Endpoint Boundary Node Rule")
    public static Geometry nonSimpleEndpoints(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
