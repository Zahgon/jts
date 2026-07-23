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
package org.locationtech.jts.operation.overlayng;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.locationtech.jts.geom.Coordinate;

/**
 * A planar graph of edges, representing
 * the topology resulting from an overlay operation.
 * Each source edge is represented
 * by a pair of {@link OverlayEdge}s, with opposite (symmetric) orientation.
 * The pair of OverlayEdges share the edge coordinates
 * and a single {@link OverlayLabel}.
 *
 * @author Martin Davis
 */
class OverlayGraph {

    private List<OverlayEdge> edges = new ArrayList<OverlayEdge>();

    private Map<Coordinate, OverlayEdge> nodeMap = new HashMap<Coordinate, OverlayEdge>();

    /**
     * Creates an empty graph.
     */
    public OverlayGraph() {
    }

    public Collection<OverlayEdge> getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<OverlayEdge> getNodeEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdge getNodeEdge(Coordinate nodePt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<OverlayEdge> getResultAreaEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdge addEdge(Coordinate[] pts, OverlayLabel label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inserts a single half-edge into the graph.
     * The sym edge must also be inserted.
     *
     * @param e the half-edge to insert
     */
    private void insert(OverlayEdge e) {
        edges.add(e);
        /**
         * If the edge origin node is already in the graph,
         * insert the edge into the star of edges around the node.
         * Otherwise, add a new node for the origin.
         */
        OverlayEdge nodeEdge = (OverlayEdge) nodeMap.get(e.orig());
        if (nodeEdge != null) {
            nodeEdge.insert(e);
        } else {
            nodeMap.put(e.orig(), e);
        }
    }
}
