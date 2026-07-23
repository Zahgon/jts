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
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;

/**
 * A sorted collection of {@link DirectedEdge}s which leave a {@link Node}
 * in a {@link PlanarGraph}.
 *
 * @version 1.7
 */
public class DirectedEdgeStar {

    /**
     * The underlying list of outgoing DirectedEdges
     */
    protected List<DirectedEdge> outEdges = new ArrayList<>();

    private boolean sorted = false;

    /**
     * Constructs a DirectedEdgeStar with no edges.
     */
    public DirectedEdgeStar() {
    }

    public void add(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator<DirectedEdge> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDegree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DirectedEdge> getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void sortEdges() {
        if (!sorted) {
            Collections.sort(outEdges);
            sorted = true;
        }
    }

    public int getIndex(Edge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex(DirectedEdge dirEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getNextEdge(DirectedEdge dirEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getNextCWEdge(DirectedEdge dirEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
