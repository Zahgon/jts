/*
 * Copyright (c) 2022 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.coverage;

import java.util.HashMap;
import java.util.Map;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.CoordinateSequences;
import org.locationtech.jts.geom.Geometry;

/**
 * Counts the number of rings containing each vertex.
 * Vertices which are contained by 3 or more rings are nodes in the coverage topology
 * (although not the only ones -
 * boundary vertices with 3 or more incident edges are also nodes).
 * @author mdavis
 */
class VertexRingCounter implements CoordinateSequenceFilter {

    public static Map<Coordinate, Integer> count(Geometry[] geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<Coordinate, Integer> vertexRingCount;

    public VertexRingCounter(Map<Coordinate, Integer> vertexRingCount) {
        this.vertexRingCount = vertexRingCount;
    }

    @Override
    public void filter(CoordinateSequence seq, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isGeometryChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
