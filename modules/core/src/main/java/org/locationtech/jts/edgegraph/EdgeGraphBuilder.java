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
package org.locationtech.jts.edgegraph;

import java.util.Collection;
import java.util.Iterator;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryComponentFilter;
import org.locationtech.jts.geom.LineString;

/**
 * Builds an edge graph from geometries containing edges.
 *
 * @author mdavis
 */
public class EdgeGraphBuilder {

    public static EdgeGraph build(Collection geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private EdgeGraph graph = new EdgeGraph();

    public EdgeGraphBuilder() {
    }

    public EdgeGraph getGraph() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Collection geometries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void add(LineString lineString) {
        CoordinateSequence seq = lineString.getCoordinateSequence();
        for (int i = 1; i < seq.size(); i++) {
            graph.addEdge(seq.getCoordinate(i - 1), seq.getCoordinate(i));
        }
    }
}
