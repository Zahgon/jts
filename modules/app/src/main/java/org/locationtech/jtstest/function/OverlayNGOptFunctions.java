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
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.prep.PreparedGeometry;
import org.locationtech.jts.geom.prep.PreparedGeometryFactory;
import org.locationtech.jts.operation.overlayng.OverlayNG;
import org.locationtech.jts.operation.overlayng.OverlayNGRobust;
import org.locationtech.jtstest.geomfunction.Metadata;

/**
 * Functions to test using spatial predicates
 * as a filter in front of overlay operations
 * to optimize performance.
 *
 * @author Martin Davis
 */
public class OverlayNGOptFunctions {

    private static Geometry fastCoversIntersection(Geometry a, Geometry b) {
        IntersectionMatrix im = a.relate(b);
        if (!im.isIntersects())
            return createEmpty(a);
        if (im.isCovers())
            return b.copy();
        if (im.isCoveredBy())
            return a.copy();
        // null indicates full overlay required
        return null;
    }

    private static Geometry createEmpty(Geometry a) {
        return a.getFactory().createEmpty(a.getDimension());
    }

    private static Geometry fastCoversDifference(Geometry a, Geometry b) {
        IntersectionMatrix im = a.relate(b);
        if (!im.isIntersects())
            return a.copy();
        if (im.isCoveredBy())
            return createEmpty(a);
        // null indicates full overlay required
        return null;
    }

    public static Geometry intersectionOrigClassic(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersectionOrigPrep(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersectionOrigPrepNoCache(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersectionSR(Geometry a, Geometry b, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersectionPrepSR(Geometry a, Geometry b, @Metadata(title = "Grid Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry difference(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersection(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersectionPrep(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersectionPrepNoCache(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry cacheKey = null;

    private static PreparedGeometry cache = null;

    private static PreparedGeometry cacheFetch(Geometry g) {
        if (g != cacheKey) {
            cacheKey = g;
            cache = (new PreparedGeometryFactory()).create(g);
        }
        return cache;
    }
}
