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
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geomgraph.index.MonotoneChainEdge;

/**
 * @version 1.7
 */
public class Edge extends GraphComponent {

    public static void updateIM(Label label, IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Coordinate[] pts;

    private Envelope env;

    EdgeIntersectionList eiList = new EdgeIntersectionList(this);

    private String name;

    private MonotoneChainEdge mce;

    private boolean isIsolated = true;

    private Depth depth = new Depth();

    // the change in area depth from the R to L side of this edge
    private int depthDelta = 0;

    public Edge(Coordinate[] pts, Label label) {
        this.pts = pts;
        this.label = label;
    }

    public Edge(Coordinate[] pts) {
        this(pts, null);
    }

    public int getNumPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Depth getDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDepthDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDepthDelta(int depthDelta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaximumSegmentIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeIntersectionList getEdgeIntersectionList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MonotoneChainEdge getMonotoneChainEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCollapsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Edge getCollapsedEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsolated(boolean isIsolated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIsolated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIntersections(LineIntersector li, int segmentIndex, int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIntersection(LineIntersector li, int segmentIndex, int geomIndex, int intIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeIM(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* (non-Javadoc)
   * @see java.lang.Object#hashCode()
   */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPointwiseEqual(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void printReverse(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
