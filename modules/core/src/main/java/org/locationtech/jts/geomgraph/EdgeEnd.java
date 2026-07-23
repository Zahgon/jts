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
import org.locationtech.jts.algorithm.BoundaryNodeRule;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Quadrant;
import org.locationtech.jts.util.Assert;

/**
 * Models the end of an edge incident on a node.
 * EdgeEnds have a direction
 * determined by the direction of the ray from the initial
 * point to the next point.
 * EdgeEnds are comparable under the ordering
 * "a has a greater angle with the x-axis than b".
 * This ordering is used to sort EdgeEnds around a node.
 * @version 1.7
 */
public class EdgeEnd implements Comparable {

    // the parent edge of this edge end
    protected Edge edge;

    protected Label label;

    // the node this edge end originates at
    private Node node;

    // points of initial line segment
    private Coordinate p0, p1;

    // the direction vector for this edge from its starting point
    private double dx, dy;

    private int quadrant;

    protected EdgeEnd(Edge edge) {
        this.edge = edge;
    }

    public EdgeEnd(Edge edge, Coordinate p0, Coordinate p1) {
        this(edge, p0, p1, null);
    }

    public EdgeEnd(Edge edge, Coordinate p0, Coordinate p1, Label label) {
        this(edge);
        init(p0, p1);
        this.label = label;
    }

    protected void init(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Edge getEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Label getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getDirectedCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getQuadrant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNode(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node getNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareDirection(EdgeEnd e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeLabel(BoundaryNodeRule boundaryNodeRule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
