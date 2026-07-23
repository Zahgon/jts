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

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;

public class VertexLocater {

    public static Coordinate locateVertex(Geometry geom, Coordinate testPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry geom;

    private Coordinate vertexPt;

    private int vertexIndex = -1;

    public VertexLocater(Geometry geom) {
        this.geom = geom;
    }

    public Coordinate getVertex(Coordinate testPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getLocations(Coordinate testPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class NearestVertexFilter implements CoordinateSequenceFilter {

        private double tolerance = 0.0;

        private Coordinate basePt;

        private Coordinate nearestPt = null;

        private int vertexIndex = -1;

        public NearestVertexFilter(Coordinate basePt, double tolerance) {
            this.basePt = basePt;
            this.tolerance = tolerance;
        }

        public void filter(CoordinateSequence seq, int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate getVertex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isGeometryChanged() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class NearVerticesFilter implements CoordinateSequenceFilter {

        private double tolerance = 0.0;

        private Coordinate queryPt;

        private List locations = new ArrayList();

        public NearVerticesFilter(Coordinate queryPt, double tolerance) {
            this.queryPt = queryPt;
            this.tolerance = tolerance;
        }

        public void filter(CoordinateSequence seq, int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List getLocations() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isGeometryChanged() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Location {

        private Coordinate pt;

        private int[] index;

        Location(Coordinate pt, int index) {
            this.pt = pt;
            this.index = new int[1];
            this.index[0] = index;
        }

        public Coordinate getCoordinate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int[] getIndices() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
