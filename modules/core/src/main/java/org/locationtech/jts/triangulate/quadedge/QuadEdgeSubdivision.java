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
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.io.WKTWriter;

/**
 * A class that contains the {@link QuadEdge}s representing a planar
 * subdivision that models a triangulation.
 * The subdivision is constructed using the
 * quadedge algebra defined in the class {@link QuadEdge}.
 * All metric calculations
 * are done in the {@link Vertex} class.
 * In addition to a triangulation, subdivisions
 * support extraction of Voronoi diagrams.
 * This is easily accomplished, since the Voronoi diagram is the dual
 * of the Delaunay triangulation.
 * <p>
 * Subdivisions can be provided with a tolerance value. Inserted vertices which
 * are closer than this value to vertices already in the subdivision will be
 * ignored. Using a suitable tolerance value can prevent robustness failures
 * from happening during Delaunay triangulation.
 * <p>
 * Subdivisions maintain a <b>frame</b> triangle around the client-created
 * edges. The frame is used to provide a bounded "container" for all edges
 * within a TIN. Normally the frame edges, frame connecting edges, and frame
 * triangles are not included in client processing.
 *
 * @author David Skea
 * @author Martin Davis
 */
public class QuadEdgeSubdivision {

    public static void getTriangleEdges(QuadEdge startQE, QuadEdge[] triEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final static double EDGE_COINCIDENCE_TOL_FACTOR = 1000;

    private static final double FRAME_SIZE_FACTOR = 10.0;

    // debugging only - preserve current subdiv statically
    // private static QuadEdgeSubdivision currentSubdiv;
    // used for edge extraction to ensure edge uniqueness
    private int visitedKey = 0;

    //	private Set quadEdges = new HashSet();
    private List quadEdges = new ArrayList();

    private QuadEdge startingEdge;

    private double tolerance;

    private double edgeCoincidenceTolerance;

    private Vertex[] frameVertex = new Vertex[3];

    private Envelope frameEnv;

    private QuadEdgeLocator locator = null;

    /**
     * Creates a new instance of a quad-edge subdivision based on a frame triangle
     * that encloses a supplied bounding box. A new super-bounding box that
     * contains the triangle is computed and stored.
     *
     * @param env
     *          the bounding box to surround
     * @param tolerance
     *          the tolerance value for determining if two sites are equal
     */
    public QuadEdgeSubdivision(Envelope env, double tolerance) {
        // currentSubdiv = this;
        this.tolerance = tolerance;
        edgeCoincidenceTolerance = tolerance / EDGE_COINCIDENCE_TOL_FACTOR;
        createFrame(env);
        startingEdge = initSubdiv();
        locator = new LastFoundQuadEdgeLocator(this);
    }

    /**
     * Creates a triangular frame which contains the vertices to be triangulated.
     * <p>
     * The frame must be large enough so that its vertices are not in the circumcircle
     * of any constructed triangle.
     * This ensures that the vertices of the frame do not prevent the convex hull
     * of the input vertices from forming edges of the triangulation.
     * This is done by using a heuristic size
     * of the frame.  However, it may be that this is not fully robust,
     * for input points which contain very narry triangles.
     *
     * @param env the envelope of the input points
     */
    private void createFrame(Envelope env) {
        double deltaX = env.getWidth();
        double deltaY = env.getHeight();
        double frameSize = Math.max(deltaX, deltaY) * FRAME_SIZE_FACTOR;
        frameVertex[0] = new Vertex((env.getMaxX() + env.getMinX()) / 2.0, env.getMaxY() + frameSize);
        frameVertex[1] = new Vertex(env.getMinX() - frameSize, env.getMinY() - frameSize);
        frameVertex[2] = new Vertex(env.getMaxX() + frameSize, env.getMinY() - frameSize);
        frameEnv = new Envelope(frameVertex[0].getCoordinate(), frameVertex[1].getCoordinate());
        frameEnv.expandToInclude(frameVertex[2].getCoordinate());
    }

    private QuadEdge initSubdiv() {
        // build initial subdivision from frame
        QuadEdge ea = makeEdge(frameVertex[0], frameVertex[1]);
        QuadEdge eb = makeEdge(frameVertex[1], frameVertex[2]);
        QuadEdge.splice(ea.sym(), eb);
        QuadEdge ec = makeEdge(frameVertex[2], frameVertex[0]);
        QuadEdge.splice(eb.sym(), ec);
        QuadEdge.splice(ec.sym(), ea);
        return ea;
    }

    public double getTolerance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocator(QuadEdgeLocator locator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge makeEdge(Vertex o, Vertex d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge connect(QuadEdge a, QuadEdge b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delete(QuadEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge locateFromEdge(Vertex v, QuadEdge startEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge locate(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge locate(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge locate(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge insertSite(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFrameEdge(QuadEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFrameBorderEdge(QuadEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFrameVertex(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LineSegment seg = new LineSegment();

    public boolean isOnEdge(QuadEdge e, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertexOfEdge(QuadEdge e, Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getVertices(boolean includeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getVertexUniqueEdges(boolean includeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getPrimaryEdges(boolean includeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<QuadEdge> getFrameEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A TriangleVisitor which computes and sets the
     * circumcentre as the origin of the dual
     * edges originating in each triangle.
     *
     * @author mbdavis
     */
    private static class TriangleCircumcentreVisitor implements TriangleVisitor {

        public TriangleCircumcentreVisitor() {
        }

        public void visit(QuadEdge[] triEdges) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * **************************************************************************
     *  Visitors
     * **************************************************************************
     */
    public void visitTriangles(TriangleVisitor triVisitor, boolean includeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The quadedges forming a single triangle.
     * Only one visitor is allowed to be active at a
     * time, so this is safe.
     */
    private QuadEdge[] triEdges = new QuadEdge[3];

    /**
     * Stores the edges for a visited triangle. Also pushes sym (neighbour) edges
     * on stack to visit later.
     *
     * @param edge
     * @param edgeStack
     * @param includeFrame
     * @return the visited triangle edges
     * or null if the triangle should not be visited (for instance, if it is
     *         outer)
     */
    private QuadEdge[] fetchTriangleToVisit(QuadEdge edge, Stack edgeStack, boolean includeFrame, Set visitedEdges) {
        QuadEdge curr = edge;
        int edgeCount = 0;
        boolean isFrame = false;
        do {
            triEdges[edgeCount] = curr;
            if (isFrameEdge(curr))
                isFrame = true;
            // push sym edges to visit next
            QuadEdge sym = curr.sym();
            if (!visitedEdges.contains(sym))
                edgeStack.push(sym);
            // mark this edge as visited
            visitedEdges.add(curr);
            edgeCount++;
            curr = curr.lNext();
        } while (curr != edge);
        if (isFrame && !includeFrame)
            return null;
        return triEdges;
    }

    public List getTriangleEdges(boolean includeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class TriangleEdgesListVisitor implements TriangleVisitor {

        private List triList = new ArrayList();

        public void visit(QuadEdge[] triEdges) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List getTriangleEdges() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public List getTriangleVertices(boolean includeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class TriangleVertexListVisitor implements TriangleVisitor {

        private List triList = new ArrayList();

        public void visit(QuadEdge[] triEdges) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List getTriangleVertices() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public List getTriangleCoordinates(boolean includeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class TriangleCoordinatesVisitor implements TriangleVisitor {

        private CoordinateList coordList = new CoordinateList();

        private List triCoords = new ArrayList();

        public TriangleCoordinatesVisitor() {
        }

        public void visit(QuadEdge[] triEdges) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void checkTriangleSize(Coordinate[] pts) {
            String loc = "";
            if (pts.length >= 2)
                loc = WKTWriter.toLineString(pts[0], pts[1]);
            else {
                if (pts.length >= 1)
                    loc = WKTWriter.toPoint(pts[0]);
            }
            // Assert.isTrue(pts.length == 4, "Too few points for visited triangle at " + loc);
            //com.vividsolutions.jts.util.Debug.println("too few points for triangle at " + loc);
        }

        public List getTriangles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public Geometry getEdges(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getTriangles(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getTriangles(boolean includeFrame, GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getVoronoiDiagram(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getVoronoiCellPolygons(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon getVoronoiCellPolygon(QuadEdge qe, GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDelaunay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    /**
     * Tests whether the frame edges are Delaunay
     * @return true if the frame edges are Delaunay
     */
    /*
  public boolean isFrameDelaunay() {
    List<QuadEdge> edges = getFrameEdges();
    for (QuadEdge e : edges) {
      Vertex a0 = e.oPrev().dest();
      Vertex a1 = e.oNext().dest();
      boolean isDelaunay = ! a1.isInCircle(e.orig(), a0, e.dest());
      if (! isDelaunay) {

        return false;
      }
    }
    return true;
  }
  
  public void makeFrameDelaunay() {
    List<QuadEdge> edges = getFrameEdges();
    for (QuadEdge e : edges) {
      Vertex a0 = e.oPrev().dest();
      Vertex a1 = e.oNext().dest();
      boolean isDelaunay = ! a1.isInCircle(e.orig(), a0, e.dest());
      if (! isDelaunay) {
        QuadEdge.swap(e);
      }
    }
  }
  */
}
