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

import org.locationtech.jts.algorithm.hull.ConcaveHull;
import org.locationtech.jts.algorithm.hull.ConcaveHullOfPolygons;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.geomfunction.Metadata;

public class HullFunctions {

    public static Geometry convexHull(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPoints(Geometry geom, @Metadata(title = "Max Edge Length") double maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPointsWithHoles(Geometry geom, @Metadata(title = "Max Edge Length") double maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPointsByLenRatio(Geometry geom, @Metadata(title = "Length Ratio") double maxLenRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPointsWithHolesByLenRatio(Geometry geom, @Metadata(title = "Length Ratio") double maxLenRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry alphaShape(Geometry geom, @Metadata(title = "Alpha (Radius)") double alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry alphaShapeWithHoles(Geometry geom, @Metadata(title = "Alpha (Radius)") double alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double concaveHullLenGuess(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double concaveness(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPolygons(Geometry geom, @Metadata(title = "Max Edge Length") double maxEdgeLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPolygonsWithHoles(Geometry geom, @Metadata(title = "Max Edge Length") double maxEdgeLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPolygonsTight(Geometry geom, @Metadata(title = "Max Edge Length") double maxEdgeLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPolygonsByLenRatio(Geometry geom, @Metadata(title = "Edge Length Ratio") double maxEdgeLenRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullPolygonsTightByLenRatio(Geometry geom, @Metadata(title = "Edge Length Ratio") double maxEdgeLenRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveFill(Geometry geom, @Metadata(title = "Max Edge Length") double maxEdgeLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveFillByLenRatio(Geometry geom, @Metadata(title = "Edge Length Ratio") double maxEdgeLenRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
