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
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.prep.PreparedGeometry;
import org.locationtech.jts.geom.prep.PreparedGeometryFactory;
import org.locationtech.jts.operation.distance.IndexedFacetDistance;

public class SelectionFunctions {

    public static Geometry intersectsPrep(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersects(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry covers(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry coversPrep(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry coveredBy(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry touches(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry disjoint(Geometry a, Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry relatePattern(Geometry a, final Geometry mask, String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry valid(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry invalid(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry lengthGreaterThan(Geometry a, final double minLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry lengthLessThan(Geometry a, final double maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry lengthZero(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry areaGreaterThan(Geometry a, final double minArea) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry areaLessThan(Geometry a, final double maxArea) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry areaZero(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry within(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry interiorPointWithin(Geometry a, final Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry withinDistance(Geometry a, final Geometry mask, double maximumDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry withinDistanceIndexed(Geometry a, final Geometry mask, double maximumDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry select(Geometry geom, GeometryPredicate pred) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry firstNComponents(Geometry g, int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

interface GeometryPredicate {

    boolean isTrue(Geometry geom);
}
