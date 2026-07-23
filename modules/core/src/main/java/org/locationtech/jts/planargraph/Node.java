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

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.locationtech.jts.geom.Coordinate;

/**
 * A node in a {@link PlanarGraph}is a location where 0 or more {@link Edge}s
 * meet. A node is connected to each of its incident Edges via an outgoing
 * DirectedEdge. Some clients using a <code>PlanarGraph</code> may want to
 * subclass <code>Node</code> to add their own application-specific
 * data and methods.
 *
 * @version 1.7
 */
public class Node extends GraphComponent {

    public static Collection getEdgesBetween(Node node0, Node node1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The location of this Node
     */
    protected Coordinate pt;

    /**
     * The collection of DirectedEdges that leave this Node
     */
    protected DirectedEdgeStar deStar;

    /**
     * Constructs a Node with the given location.
     */
    public Node(Coordinate pt) {
        this(pt, new DirectedEdgeStar());
    }

    /**
     * Constructs a Node with the given location and collection of outgoing DirectedEdges.
     */
    public Node(Coordinate pt, DirectedEdgeStar deStar) {
        this.pt = pt;
        this.deStar = deStar;
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addOutEdge(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdgeStar getOutEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDegree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex(Edge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRemoved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
