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
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;

/**
 * Locates all vertices in a geometry which are adjacent
 * to a given vertex.
 *
 * @author mbdavis
 */
public class AdjacentVertexFinder {

    public static Coordinate[] findVertices(Geometry geom, Coordinate testPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry geom;

    private Coordinate vertexPt;

    private int vertexIndex = -1;

    public AdjacentVertexFinder(Geometry geom) {
        this.geom = geom;
    }

    public Coordinate[] getVertices(Coordinate testPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class AdjacentVertexFilter implements CoordinateSequenceFilter {

        private Coordinate basePt;

        private List adjVerts = new ArrayList();

        public AdjacentVertexFilter(Coordinate basePt) {
            this.basePt = basePt;
        }

        public void filter(CoordinateSequence seq, int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate[] getVertices() {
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
