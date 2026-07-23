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
package org.locationtech.jtstest.testbuilder.geom;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;

public class NearestPointFinder {

    public static Coordinate findNearestPoint(Geometry geom, Coordinate pt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry geom;

    public NearestPointFinder(Geometry geom) {
        this.geom = geom;
    }

    public Coordinate getNearestPoint(Coordinate pt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class NearestPointFilter implements CoordinateSequenceFilter {

        private double tolerance = 0.0;

        private Coordinate basePt;

        private Coordinate nearestPt = null;

        private double dist = Double.MAX_VALUE;

        public NearestPointFilter(Coordinate basePt, double tolerance) {
            this.basePt = basePt;
            this.tolerance = tolerance;
        }

        public void filter(CoordinateSequence seq, int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate getNearestPoint() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isGeometryChanged() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
