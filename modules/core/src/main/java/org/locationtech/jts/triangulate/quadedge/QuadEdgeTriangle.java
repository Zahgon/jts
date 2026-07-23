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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.locationtech.jts.algorithm.PointLocation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;

/**
 * Models a triangle formed from {@link QuadEdge}s in a {@link QuadEdgeSubdivision}
 * which forms a triangulation. The class provides methods to access the
 * topological and geometric properties of the triangle and its neighbours in
 * the triangulation. Triangle vertices are ordered in CCW orientation in the
 * structure.
 * <p>
 * QuadEdgeTriangles support having an external data attribute attached to them.
 * Alternatively, this class can be subclassed and attributes can
 * be defined in the subclass.  Subclasses will need to define
 * their own <tt>BuilderVisitor</tt> class
 * and <tt>createOn</tt> method.
 *
 * @author Martin Davis
 * @version 1.0
 */
public class QuadEdgeTriangle {

    public static List createOn(QuadEdgeSubdivision subdiv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean contains(Vertex[] tri, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean contains(QuadEdge[] tri, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry toPolygon(Vertex[] v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry toPolygon(QuadEdge[] e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int nextIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private QuadEdge[] edge;

    private Object data;

    /**
     * Creates a new triangle from the given edges.
     *
     * @param edge an array of the edges of the triangle in CCW order
     */
    public QuadEdgeTriangle(QuadEdge[] edge) {
        this.edge = (QuadEdge[]) Arrays.copyOf(edge, edge.length);
        // link the quadedges back to this triangle
        for (int i = 0; i < 3; i++) {
            edge[i].setData(this);
        }
    }

    public void setData(Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void kill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge[] getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge getEdge(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vertex getVertex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vertex[] getVertices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEdgeIndex(QuadEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEdgeIndex(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void getEdgeSegment(int i, LineSegment seg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon getGeometry(GeometryFactory fact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBorder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBorder(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdgeTriangle getAdjacentTriangleAcrossEdge(int edgeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAdjacentTriangleEdgeIndex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getTrianglesAdjacentToVertex(int vertexIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdgeTriangle[] getNeighbours() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class QuadEdgeTriangleBuilderVisitor implements TriangleVisitor {

        private List triangles = new ArrayList();

        public QuadEdgeTriangleBuilderVisitor() {
        }

        public void visit(QuadEdge[] edges) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List getTriangles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
