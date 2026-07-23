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
package org.locationtech.jts.triangulate.quadedge;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.io.WKTWriter;

/**
 * A class that represents the edge data structure which implements the quadedge algebra.
 * The quadedge algebra was described in a well-known paper by Guibas and Stolfi,
 * "Primitives for the manipulation of general subdivisions and the computation of Voronoi diagrams",
 * <i>ACM Transactions on Graphics</i>, 4(2), 1985, 75-123.
 * <p>
 * Each edge object is part of a quartet of 4 edges,
 * linked via their <tt>rot</tt> references.
 * Any edge in the group may be accessed using a series of {@link #rot()} operations.
 * Quadedges in a subdivision are linked together via their <tt>next</tt> references.
 * The linkage between the quadedge quartets determines the topology
 * of the subdivision.
 * <p>
 * The edge class does not contain separate information for vertices or faces; a vertex is implicitly
 * defined as a ring of edges (created using the <tt>next</tt> field).
 *
 * @author David Skea
 * @author Martin Davis
 */
public class QuadEdge {

    public static QuadEdge makeEdge(Vertex o, Vertex d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QuadEdge connect(QuadEdge a, QuadEdge b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void splice(QuadEdge a, QuadEdge b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void swap(QuadEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // the dual of this edge, directed from right to left
    private QuadEdge rot;

    // The vertex that this edge represents
    private Vertex vertex;

    // A reference to a connected edge
    private QuadEdge next;

    private Object data = null;

    //    private int      visitedKey = 0;
    /**
     * Quadedges must be made using {@link makeEdge},
     * to ensure proper construction.
     */
    private QuadEdge() {
    }

    public QuadEdge getPrimary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNext(QuadEdge next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ************************************************************************
     *  QuadEdge Algebra
     * **************************************************************************
     */
    public final QuadEdge rot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge invRot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge sym() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge oNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge oPrev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge dNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge dPrev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge lNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge lPrev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge rNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final QuadEdge rPrev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ********************************************************************************************
     *  Data Access
     * ********************************************************************************************
     */
    void setOrig(Vertex o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setDest(Vertex d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Vertex orig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Vertex dest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsNonOriented(QuadEdge qe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsOriented(QuadEdge qe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineSegment toLineSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
