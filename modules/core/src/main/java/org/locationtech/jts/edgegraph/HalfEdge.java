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
package org.locationtech.jts.edgegraph;

import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Quadrant;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.util.Assert;

/**
 * Represents a directed component of an edge in an {@link EdgeGraph}.
 * HalfEdges link vertices whose locations are defined by {@link Coordinate}s.
 * HalfEdges start at an <b>origin</b> vertex,
 * and terminate at a <b>destination</b> vertex.
 * HalfEdges always occur in symmetric pairs, with the {@link #sym()} method
 * giving access to the oppositely-oriented component.
 * HalfEdges and the methods on them form an edge algebra,
 * which can be used to traverse and query the topology
 * of the graph formed by the edges.
 * <p>
 * To support graphs where the edges are sequences of coordinates
 * each edge may also have a direction point supplied.
 * This is used to determine the ordering
 * of the edges around the origin.
 * HalfEdges with the same origin are ordered
 * so that the ring of edges formed by them is oriented CCW.
 * <p>
 * By design HalfEdges carry minimal information
 * about the actual usage of the graph they represent.
 * They can be subclassed to carry more information if required.
 * <p>
 * HalfEdges form a complete and consistent data structure by themselves,
 * but an {@link EdgeGraph} is useful to allow retrieving edges
 * by vertex and edge location, as well as ensuring
 * edges are created and linked appropriately.
 *
 * @author Martin Davis
 */
public class HalfEdge {

    public static HalfEdge create(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate orig;

    private HalfEdge sym;

    private HalfEdge next;

    /**
     * Creates a half-edge originating from a given coordinate.
     *
     * @param orig the origin coordinate
     */
    public HalfEdge(Coordinate orig) {
        this.orig = orig;
    }

    public void link(HalfEdge sym) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate orig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate dest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double directionX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double directionY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate directionPt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HalfEdge sym() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the symmetric (opposite) edge to this edge.
     *
     * @param e the sym edge to set
     */
    private void setSym(HalfEdge e) {
        sym = e;
    }

    /**
     * Sets the next edge CCW around the destination vertex of this edge.
     *
     * @param e the next edge
     */
    private void setNext(HalfEdge e) {
        next = e;
    }

    public HalfEdge next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HalfEdge prev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HalfEdge oNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HalfEdge find(Coordinate dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(HalfEdge eAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the insertion edge for a edge
     * being added to this origin,
     * ensuring that the star of edges
     * around the origin remains fully CCW.
     *
     * @param eAdd the edge being added
     * @return the edge to insert after
     */
    private HalfEdge insertionEdge(HalfEdge eAdd) {
        HalfEdge ePrev = this;
        do {
            HalfEdge eNext = ePrev.oNext();
            /**
             * Case 1: General case,
             * with eNext higher than ePrev.
             *
             * Insert edge here if it lies between ePrev and eNext.
             */
            if (eNext.compareTo(ePrev) > 0 && eAdd.compareTo(ePrev) >= 0 && eAdd.compareTo(eNext) <= 0) {
                return ePrev;
            }
            /**
             * Case 2: Origin-crossing case,
             * indicated by eNext <= ePrev.
             *
             * Insert edge here if it lies
             * in the gap between ePrev and eNext across the origin.
             */
            if (eNext.compareTo(ePrev) <= 0 && (eAdd.compareTo(eNext) <= 0 || eAdd.compareTo(ePrev) >= 0)) {
                return ePrev;
            }
            ePrev = eNext;
        } while (ePrev != this);
        Assert.shouldNeverReachHere();
        return null;
    }

    /**
     * Insert an edge with the same origin after this one.
     * Assumes that the inserted edge is in the correct
     * position around the ring.
     *
     * @param e the edge to insert (with same origin)
     */
    private void insertAfter(HalfEdge e) {
        Assert.equals(orig, e.orig());
        HalfEdge save = oNext();
        sym.setNext(e);
        e.sym().setNext(save);
    }

    public boolean isEdgesSorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the lowest edge around the origin,
     * using the standard edge ordering.
     *
     * @return the lowest edge around the origin
     */
    private HalfEdge findLowest() {
        HalfEdge lowest = this;
        HalfEdge e = this.oNext();
        do {
            if (e.compareTo(lowest) < 0)
                lowest = e;
            e = e.oNext();
        } while (e != this);
        return lowest;
    }

    public int compareTo(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareAngularDirection(HalfEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toStringNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int degree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HalfEdge prevNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
