/*
 * Copyright (c) 2021 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.triangulate.tri;

import java.util.Collection;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.util.Assert;

/**
 * A memory-efficient representation of a triangle in a triangulation.
 * Contains three vertices, and links to adjacent Tris for each edge.
 * Tris are constructed independently, and if needed linked
 * into a triangulation using {@link TriangulationBuilder}.
 * <p>
 * An edge of a Tri in a triangulation is called a boundary edge
 * if it has no adjacent triangle.
 * The set of Tris containing boundary edges are called the triangulation border.
 *
 * @author Martin Davis
 */
public class Tri {

    private static final String INVALID_TRI_INDEX = "Invalid Tri index";

    public static Geometry toGeometry(Collection<Tri> tris, GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double area(List<? extends Tri> triList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validate(List<Tri> triList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tri create(Coordinate p0, Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tri create(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate p0;

    protected Coordinate p1;

    protected Coordinate p2;

    /**
     * triN is the adjacent triangle across the edge pN - pNN.
     * pNN is the next vertex CW from pN.
     */
    protected Tri tri0;

    protected Tri tri1;

    protected Tri tri2;

    /**
     * Creates a triangle with the given vertices.
     * The vertices should be oriented clockwise.
     *
     * @param p0 the first triangle vertex
     * @param p1 the second triangle vertex
     * @param p2 the third triangle vertex
     */
    public Tri(Coordinate p0, Coordinate p1, Coordinate p2) {
        this.p0 = p0;
        this.p1 = p1;
        this.p2 = p2;
        //Assert.isTrue( Orientation.CLOCKWISE != Orientation.index(p0, p1, p2), "Tri is not oriented correctly");
    }

    public void setAdjacent(Tri tri0, Tri tri1, Tri tri2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAdjacent(Coordinate pt, Tri tri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTri(int edgeIndex, Tri tri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setCoordinates(Coordinate p0, Coordinate p1, Coordinate p2) {
        this.p0 = p0;
        this.p1 = p1;
        this.p2 = p2;
        //Assert.isTrue( Orientation.CLOCKWISE != Orientation.index(p0, p1, p2), "Tri is not oriented correctly");
    }

    public Tri split(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flip(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void flip(Tri tri, int index0, int index1, Coordinate adj0, Coordinate adj1, Coordinate opp0, Coordinate opp1) {
        //System.out.println("Flipping: " + this + " -> " + tri);
        //validate();
        //tri.validate();
        this.setCoordinates(opp1, opp0, adj0);
        tri.setCoordinates(opp0, opp1, adj1);
        /**
         *  Order: 0: opp0-adj0 edge, 1: opp0-adj1 edge,
         *  2: opp1-adj0 edge, 3: opp1-adj1 edge
         */
        Tri[] adjacent = getAdjacentTris(tri, index0, index1);
        this.setAdjacent(tri, adjacent[0], adjacent[2]);
        //--- update the adjacent triangles with new adjacency
        if (adjacent[2] != null) {
            adjacent[2].replace(tri, this);
        }
        tri.setAdjacent(this, adjacent[3], adjacent[1]);
        if (adjacent[1] != null) {
            adjacent[1].replace(this, tri);
        }
        //validate();
        //tri.validate();
    }

    /**
     * Replaces an adjacent triangle with a different one.
     *
     * @param triOld an adjacent triangle
     * @param triNew the triangle to replace it with
     */
    private void replace(Tri triOld, Tri triNew) {
        if (tri0 != null && tri0 == triOld) {
            tri0 = triNew;
        } else if (tri1 != null && tri1 == triOld) {
            tri1 = triNew;
        } else if (tri2 != null && tri2 == triOld) {
            tri2 = triNew;
        }
    }

    public int degree(int index, List<? extends Tri> triList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(List<? extends Tri> triList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void remove(int index) {
        Tri adj = getAdjacent(index);
        if (adj == null)
            return;
        adj.setTri(adj.getIndex(this), null);
        setTri(index, null);
    }

    /**
     * Gets the triangles adjacent to the quadrilateral
     * formed by this triangle and an adjacent one.
     * The triangles are returned in the following order:
     * <p>
     * Order: 0: opp0-adj0 edge, 1: opp0-adj1 edge,
     *  2: opp1-adj0 edge, 3: opp1-adj1 edge
     *
     * @param tri1 an adjacent triangle
     * @param index the index of the common edge in this triangle
     * @param index1 the index of the common edge in the adjacent triangle
     * @return
     */
    private Tri[] getAdjacentTris(Tri triAdj, int index, int indexAdj) {
        Tri[] adj = new Tri[4];
        adj[0] = getAdjacent(prev(index));
        adj[1] = getAdjacent(next(index));
        adj[2] = triAdj.getAdjacent(next(indexAdj));
        adj[3] = triAdj.getAdjacent(prev(indexAdj));
        return adj;
    }

    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateAdjacent(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the start and end vertex of the edge adjacent to another triangle.
     *
     * @param neighbor
     * @return
     */
    /*
  //TODO: define when needed 
  public Coordinate[] getEdge(Tri neighbor) {
    int index = getIndex(neighbor);
    int next = next(index);

    Coordinate e0 = getCoordinate(index);
    Coordinate e1 = getCoordinate(next);
    assert (neighbor.hasCoordinate(e0));
    assert (neighbor.hasCoordinate(e1));
    int iN = neighbor.getIndex(e0);
    int iNPrev = prev(iN);
    assert (neighbor.getIndex(e1) == iNPrev);

    return new Coordinate[] { getCoordinate(index), getCoordinate(next) };
  }

  public Coordinate getEdgeStart(int i) {
    return getCoordinate(i);
  }
  
  public Coordinate getEdgeEnd(int i) {
    return getCoordinate(next(i));
  }
  
  public boolean hasCoordinate(Coordinate v) {
    if ( p0.equals(v) || p1.equals(v) || p2.equals(v) ) {
      return true;
    }
    return false;
  }
   */
    public Coordinate getCoordinate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex(Tri tri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tri getAdjacent(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAdjacent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAdjacent(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAdjacent(Tri tri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numAdjacent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteriorVertex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBorder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundary(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int next(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int prev(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int oppVertex(int edgeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int oppEdge(int vertexIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate midpoint(int edgeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength(int edgeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon toPolygon(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
