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
package org.locationtech.jts.algorithm.distance;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateFilter;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;

/**
 * An algorithm for computing a distance metric
 * which is an approximation to the Hausdorff Distance
 * based on a discretization of the input {@link Geometry}.
 * The algorithm computes the Hausdorff distance restricted to discrete points
 * for one of the geometries.
 * The points can be either the vertices of the geometries (the default),
 * or the geometries with line segments densified by a given fraction.
 * Also determines two points of the Geometries which are separated by the computed distance.
 * <p>
 * This algorithm is an approximation to the standard Hausdorff distance.
 * Specifically,
 * <pre>
 *    for all geometries a, b:    DHD(a, b) &lt;= HD(a, b)
 * </pre>
 * The approximation can be made as close as needed by densifying the input geometries.
 * In the limit, this value will approach the true Hausdorff distance:
 * <pre>
 *    DHD(A, B, densifyFactor) -&gt; HD(A, B) as densifyFactor -&gt; 0.0
 * </pre>
 * The default approximation is exact or close enough for a large subset of useful cases.
 * Examples of these are:
 * <ul>
 * <li>computing distance between Linestrings that are roughly parallel to each other,
 * and roughly equal in length.  This occurs in matching linear networks.
 * <li>Testing similarity of geometries.
 * </ul>
 * An example where the default approximation is not close is:
 * <pre>
 *   A = LINESTRING (0 0, 100 0, 10 100, 10 100)
 *   B = LINESTRING (0 100, 0 10, 80 10)
 *
 *   DHD(A, B) = 22.360679774997898
 *   HD(A, B) ~= 47.8
 * </pre>
 */
public class DiscreteHausdorffDistance {

    public static double distance(Geometry g0, Geometry g1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double distance(Geometry g0, Geometry g1, double densifyFrac) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry g0;

    private Geometry g1;

    private PointPairDistance ptDist = new PointPairDistance();

    /**
     * Value of 0.0 indicates that no densification should take place
     */
    private double densifyFrac = 0.0;

    public DiscreteHausdorffDistance(Geometry g0, Geometry g1) {
        this.g0 = g0;
        this.g1 = g1;
    }

    public void setDensifyFraction(double densifyFrac) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double orientedDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void compute(Geometry g0, Geometry g1) {
        computeOrientedDistance(g0, g1, ptDist);
        computeOrientedDistance(g1, g0, ptDist);
    }

    private void computeOrientedDistance(Geometry discreteGeom, Geometry geom, PointPairDistance ptDist) {
        MaxPointDistanceFilter distFilter = new MaxPointDistanceFilter(geom);
        discreteGeom.apply(distFilter);
        ptDist.setMaximum(distFilter.getMaxPointDistance());
        if (densifyFrac > 0) {
            MaxDensifiedByFractionDistanceFilter fracFilter = new MaxDensifiedByFractionDistanceFilter(geom, densifyFrac);
            discreteGeom.apply(fracFilter);
            ptDist.setMaximum(fracFilter.getMaxPointDistance());
        }
    }

    public static class MaxPointDistanceFilter implements CoordinateFilter {

        private PointPairDistance maxPtDist = new PointPairDistance();

        private PointPairDistance minPtDist = new PointPairDistance();

        private Geometry geom;

        public MaxPointDistanceFilter(Geometry geom) {
            this.geom = geom;
        }

        public void filter(Coordinate pt) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PointPairDistance getMaxPointDistance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class MaxDensifiedByFractionDistanceFilter implements CoordinateSequenceFilter {

        private PointPairDistance maxPtDist = new PointPairDistance();

        private PointPairDistance minPtDist = new PointPairDistance();

        private Geometry geom;

        private int numSubSegs = 0;

        public MaxDensifiedByFractionDistanceFilter(Geometry geom, double fraction) {
            this.geom = geom;
            numSubSegs = (int) Math.rint(1.0 / fraction);
        }

        public void filter(CoordinateSequence seq, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isGeometryChanged() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PointPairDistance getMaxPointDistance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
