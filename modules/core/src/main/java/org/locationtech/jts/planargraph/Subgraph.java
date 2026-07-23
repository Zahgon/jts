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
package org.locationtech.jts.planargraph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * A subgraph of a {@link PlanarGraph}.
 * A subgraph may contain any subset of {@link Edge}s
 * from the parent graph.
 * It will also automatically contain all {@link DirectedEdge}s
 * and {@link Node}s associated with those edges.
 * No new objects are created when edges are added -
 * all associated components must already exist in the parent graph.
 */
public class Subgraph {

    protected PlanarGraph parentGraph;

    protected Set edges = new HashSet();

    protected List dirEdges = new ArrayList();

    protected NodeMap nodeMap = new NodeMap();

    /**
     * Creates a new subgraph of the given {@link PlanarGraph}
     *
     * @param parentGraph the parent graph
     */
    public Subgraph(PlanarGraph parentGraph) {
        this.parentGraph = parentGraph;
    }

    public PlanarGraph getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator dirEdgeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator edgeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator nodeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
