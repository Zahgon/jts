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
package org.locationtech.jtstest.function;

import static org.locationtech.jts.operation.overlayng.OverlayNG.DIFFERENCE;
import static org.locationtech.jts.operation.overlayng.OverlayNG.INTERSECTION;
import static org.locationtech.jts.operation.overlayng.OverlayNG.SYMDIFFERENCE;
import static org.locationtech.jts.operation.overlayng.OverlayNG.UNION;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.util.LineStringExtracter;
import org.locationtech.jts.geom.util.PolygonExtracter;
import org.locationtech.jts.operation.overlayng.OverlayNG;
import org.locationtech.jts.operation.overlayng.PrecisionReducer;
import org.locationtech.jts.operation.overlayng.UnaryUnionNG;
import org.locationtech.jtstest.geomfunction.Metadata;

public class OverlayNGSRFunctions {

    public static Geometry intersection(Geometry a, Geometry b, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry union(Geometry a, Geometry b, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry difference(Geometry a, Geometry b, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry differenceBA(Geometry a, Geometry b, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry symDifference(Geometry a, Geometry b, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Unary union a collection of geometries")
    public static Geometry unaryUnion(Geometry a, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Reduce precision of a geometry")
    public static Geometry reducePrecision(Geometry a, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry extractHomo(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
