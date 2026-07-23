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
package org.locationtech.jts.geomgraph;

import java.io.PrintStream;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geom.TopologyException;

/**
 * @version 1.7
 */
public class DirectedEdge extends EdgeEnd {

    public static int depthFactor(int currLocation, int nextLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isForward;

    private boolean isInResult = false;

    private boolean isVisited = false;

    // the symmetric edge
    private DirectedEdge sym;

    // the next edge in the edge ring for the polygon containing this edge
    private DirectedEdge next;

    // the next edge in the MinimalEdgeRing that contains this edge
    private DirectedEdge nextMin;

    // the EdgeRing that this edge is part of
    private EdgeRing edgeRing;

    // the MinimalEdgeRing that this edge is part of
    private EdgeRing minEdgeRing;

    /**
     * The depth of each side (position) of this edge.
     * The 0 element of the array is never used.
     */
    private int[] depth = { 0, -999, -999 };

    public DirectedEdge(Edge edge, boolean isForward) {
        super(edge);
        this.isForward = isForward;
        if (isForward) {
            init(edge.getCoordinate(0), edge.getCoordinate(1));
        } else {
            int n = edge.getNumPoints() - 1;
            init(edge.getCoordinate(n), edge.getCoordinate(n - 1));
        }
        computeDirectedLabel();
    }

    public Edge getEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInResult(boolean isInResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVisited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVisited(boolean isVisited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEdgeRing(EdgeRing edgeRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeRing getEdgeRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinEdgeRing(EdgeRing minEdgeRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeRing getMinEdgeRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDepth(int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDepth(int position, int depthVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDepthDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVisitedEdge(boolean isVisited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getSym() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSym(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNext(DirectedEdge next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getNextMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNextMin(DirectedEdge nextMin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLineEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteriorAreaEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute the label in the appropriate orientation for this DirEdge
     */
    private void computeDirectedLabel() {
        label = new Label(edge.getLabel());
        if (!isForward)
            label.flip();
    }

    public void setEdgeDepths(int position, int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void printEdge(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
