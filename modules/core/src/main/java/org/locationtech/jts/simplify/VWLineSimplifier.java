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
package org.locationtech.jts.simplify;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Triangle;

/**
 * Simplifies a linestring (sequence of points) using the
 * Visvalingam-Whyatt algorithm.
 * The Visvalingam-Whyatt algorithm simplifies geometry
 * by removing vertices while trying to minimize the area changed.
 *
 * @version 1.7
 */
class VWLineSimplifier {

    public static Coordinate[] simplify(Coordinate[] pts, double distanceTolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] pts;

    private double tolerance;

    public VWLineSimplifier(Coordinate[] pts, double distanceTolerance) {
        this.pts = pts;
        this.tolerance = distanceTolerance * distanceTolerance;
    }

    public Coordinate[] simplify() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double simplifyVertex(VWLineSimplifier.VWVertex vwLine) {
        /**
         * Scan vertices in line and remove the one with smallest effective area.
         */
        // TODO: use an appropriate data structure to optimize finding the smallest area vertex
        VWLineSimplifier.VWVertex curr = vwLine;
        double minArea = curr.getArea();
        VWLineSimplifier.VWVertex minVertex = null;
        while (curr != null) {
            double area = curr.getArea();
            if (area < minArea) {
                minArea = area;
                minVertex = curr;
            }
            curr = curr.next;
        }
        if (minVertex != null && minArea < tolerance) {
            minVertex.remove();
        }
        if (!vwLine.isLive())
            return -1;
        return minArea;
    }

    static class VWVertex {

        public static VWLineSimplifier.VWVertex buildLine(Coordinate[] pts) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static double MAX_AREA = Double.MAX_VALUE;

        private Coordinate pt;

        private VWLineSimplifier.VWVertex prev;

        private VWLineSimplifier.VWVertex next;

        private double area = MAX_AREA;

        private boolean isLive = true;

        public VWVertex(Coordinate pt) {
            this.pt = pt;
        }

        public void setPrev(VWLineSimplifier.VWVertex prev) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setNext(VWLineSimplifier.VWVertex next) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void updateArea() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getArea() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isLive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public VWLineSimplifier.VWVertex remove() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate[] getCoordinates() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
