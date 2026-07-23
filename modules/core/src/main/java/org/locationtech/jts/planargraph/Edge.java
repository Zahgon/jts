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

/**
 * Represents an undirected edge of a {@link PlanarGraph}. An undirected edge
 * in fact simply acts as a central point of reference for two opposite
 * {@link DirectedEdge}s.
 * <p>
 * Usually a client using a <code>PlanarGraph</code> will subclass <code>Edge</code>
 * to add its own application-specific data and methods.
 *
 * @version 1.7
 */
public class Edge extends GraphComponent {

    /**
     * The two DirectedEdges associated with this Edge.
     * Index 0 is forward, 1 is reverse.
     */
    protected DirectedEdge[] dirEdge;

    /**
     * Constructs an Edge whose DirectedEdges are not yet set. Be sure to call
     * {@link #setDirectedEdges(DirectedEdge, DirectedEdge)}
     */
    public Edge() {
    }

    /**
     * Constructs an Edge initialized with the given DirectedEdges, and for each
     * DirectedEdge: sets the Edge, sets the symmetric DirectedEdge, and adds
     * this Edge to its from-Node.
     */
    public Edge(DirectedEdge de0, DirectedEdge de1) {
        setDirectedEdges(de0, de1);
    }

    public void setDirectedEdges(DirectedEdge de0, DirectedEdge de1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getDirEdge(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getDirEdge(Node fromNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node getOppositeNode(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRemoved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
