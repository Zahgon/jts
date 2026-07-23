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
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.locationtech.jts.geom.Coordinate;

/**
 * Represents a directed graph which is embeddable in a planar surface.
 * <p>
 * This class and the other classes in this package serve as a framework for
 * building planar graphs for specific algorithms. This class must be
 * subclassed to expose appropriate methods to construct the graph. This allows
 * controlling the types of graph components ({@link DirectedEdge}s,
 * {@link Edge}s and {@link Node}s) which can be added to the graph. An
 * application which uses the graph framework will almost always provide
 * subclasses for one or more graph components, which hold application-specific
 * data and graph algorithms.
 *
 * @version 1.7
 */
public abstract class PlanarGraph {

    protected Set edges = new HashSet();

    protected Set dirEdges = new HashSet();

    protected NodeMap nodeMap = new NodeMap();

    /**
     * Constructs a empty graph.
     */
    public PlanarGraph() {
    }

    public Node findNode(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void add(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void add(Edge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void add(DirectedEdge dirEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator nodeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the Nodes in this PlanarGraph.
     */
    public boolean contains(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator dirEdgeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator edgeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(Edge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List findNodesOfDegree(int degree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
