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

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Quadrant;

/**
 * Represents a directed edge in a {@link PlanarGraph}. A DirectedEdge may or
 * may not have a reference to a parent {@link Edge} (some applications of
 * planar graphs may not require explicit Edge objects to be created). Usually
 * a client using a <code>PlanarGraph</code> will subclass <code>DirectedEdge</code>
 * to add its own application-specific data and methods.
 *
 * @version 1.7
 */
public class DirectedEdge extends GraphComponent implements Comparable {

    public static List toEdges(Collection dirEdges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Edge parentEdge;

    protected Node from;

    protected Node to;

    protected Coordinate p0, p1;

    // optional
    protected DirectedEdge sym = null;

    protected boolean edgeDirection;

    protected int quadrant;

    protected double angle;

    /**
     * Constructs a DirectedEdge connecting the <code>from</code> node to the
     * <code>to</code> node.
     *
     * @param directionPt
     *   specifies this DirectedEdge's direction vector
     *   (determined by the vector from the <code>from</code> node
     *   to <code>directionPt</code>)
     * @param edgeDirection
     *   whether this DirectedEdge's direction is the same as or
     *   opposite to that of the parent Edge (if any)
     */
    public DirectedEdge(Node from, Node to, Coordinate directionPt, boolean edgeDirection) {
        this.from = from;
        this.to = to;
        this.edgeDirection = edgeDirection;
        p0 = from.getCoordinate();
        p1 = directionPt;
        double dx = p1.x - p0.x;
        double dy = p1.y - p0.y;
        quadrant = Quadrant.quadrant(dx, dy);
        angle = Math.atan2(dy, dx);
        //Assert.isTrue(! (dx == 0 && dy == 0), "EdgeEnd with identical endpoints found");
    }

    public Edge getEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEdge(Edge parentEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getQuadrant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getDirectionPt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getEdgeDirection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node getFromNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node getToNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getAngle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getSym() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSym(DirectedEdge sym) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRemoved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareDirection(DirectedEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
