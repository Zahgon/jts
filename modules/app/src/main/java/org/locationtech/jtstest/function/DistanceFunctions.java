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

import org.locationtech.jts.algorithm.distance.DiscreteFrechetDistance;
import org.locationtech.jts.algorithm.distance.DiscreteHausdorffDistance;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.operation.distance.DistanceOp;
import org.locationtech.jts.operation.distance.IndexedFacetDistance;

public class DistanceFunctions {

    public static double distance(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isWithinDistance(Geometry a, Geometry b, double dist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry nearestPoints(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double discreteFrechetfDistance(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry discreteFrechetfDistanceLine(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry discreteHausdorffDistanceLine(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry densifiedDiscreteHausdorffDistanceLine(Geometry a, Geometry b, double frac) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry discreteOrientedHausdorffDistanceLine(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double discreteHausdorffDistance(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double discreteOrientedHausdorffDistance(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double distanceIndexed(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isWithinDistanceIndexed(Geometry a, Geometry b, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry nearestPointsIndexed(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry nearestPointsIndexedEachB(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
