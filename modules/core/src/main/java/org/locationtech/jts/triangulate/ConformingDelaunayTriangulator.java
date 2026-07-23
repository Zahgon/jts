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
package org.locationtech.jts.triangulate;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.ConvexHull;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.index.kdtree.KdNode;
import org.locationtech.jts.index.kdtree.KdTree;
import org.locationtech.jts.triangulate.quadedge.LastFoundQuadEdgeLocator;
import org.locationtech.jts.triangulate.quadedge.QuadEdgeSubdivision;
import org.locationtech.jts.triangulate.quadedge.Vertex;
import org.locationtech.jts.util.Debug;

/**
 *  Computes a Conforming Delaunay Triangulation over a set of sites and a set of
 *  linear constraints.
 *  <p>
 *  A conforming Delaunay triangulation is a true Delaunay triangulation. In it
 *  each constraint segment is present as a union of one or more triangulation
 *  edges. Constraint segments may be subdivided into two or more triangulation
 *  edges by the insertion of additional sites. The additional sites are called
 *  Steiner points, and are necessary to allow the segments to be faithfully
 *  reflected in the triangulation while maintaining the Delaunay property.
 *  Another way of stating this is that in a conforming Delaunay triangulation
 *  every constraint segment will be the union of a subset of the triangulation
 *  edges (up to tolerance).
 *  <p>
 *  A Conforming Delaunay triangulation is distinct from a Constrained Delaunay triangulation.
 *  A Constrained Delaunay triangulation is not necessarily fully Delaunay,
 *  and it contains the constraint segments exactly as edges of the triangulation.
 *  <p>
 *  A typical usage pattern for the triangulator is:
 *  <pre>
 *  	 ConformingDelaunayTriangulator cdt = new ConformingDelaunayTriangulator(sites, tolerance);
 *
 *    // optional
 *    cdt.setSplitPointFinder(splitPointFinder);
 *    cdt.setVertexFactory(vertexFactory);
 *
 * 	 cdt.setConstraints(segments, new ArrayList(vertexMap.values()));
 * 	 cdt.formInitialDelaunay();
 * 	 cdt.enforceConstraints();
 * 	 subdiv = cdt.getSubdivision();
 *  </pre>
 *
 *  @author David Skea
 *  @author Martin Davis
 */
public class ConformingDelaunayTriangulator {

    private static Envelope computeVertexEnvelope(Collection vertices) {
        Envelope env = new Envelope();
        for (Iterator i = vertices.iterator(); i.hasNext(); ) {
            Vertex v = (Vertex) i.next();
            env.expandToInclude(v.getCoordinate());
        }
        return env;
    }

    // List<Vertex>
    private List initialVertices;

    // List<Vertex>
    private List segVertices;

    // MD - using a Set doesn't seem to be much faster
    // private Set segments = new HashSet();
    // List<Segment>
    private List segments = new ArrayList();

    private QuadEdgeSubdivision subdiv = null;

    private IncrementalDelaunayTriangulator incDel;

    private Geometry convexHull;

    private ConstraintSplitPointFinder splitFinder = new NonEncroachingSplitPointFinder();

    private KdTree kdt = null;

    private ConstraintVertexFactory vertexFactory = null;

    // allPointsEnv expanded by a small buffer
    private Envelope computeAreaEnv;

    // records the last split point computed, for error reporting
    private Coordinate splitPt = null;

    // defines if two sites are the same.
    private double tolerance;

    /**
     * Creates a Conforming Delaunay Triangulation based on the given
     * unconstrained initial vertices. The initial vertex set should not contain
     * any vertices which appear in the constraint set.
     *
     * @param initialVertices
     *          a collection of {@link ConstraintVertex}
     * @param tolerance
     *          the distance tolerance below which points are considered identical
     */
    public ConformingDelaunayTriangulator(Collection initialVertices, double tolerance) {
        this.initialVertices = new ArrayList(initialVertices);
        this.tolerance = tolerance;
        kdt = new KdTree(tolerance);
    }

    public void setConstraints(List segments, List segVertices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSplitPointFinder(ConstraintSplitPointFinder splitFinder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getTolerance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConstraintVertexFactory getVertexFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVertexFactory(ConstraintVertexFactory vertexFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdgeSubdivision getSubdivision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KdTree getKDT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getInitialVertices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getConstraintSegments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getConvexHull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================================================================
    private void computeBoundingBox() {
        Envelope vertexEnv = computeVertexEnvelope(initialVertices);
        Envelope segEnv = computeVertexEnvelope(segVertices);
        Envelope allPointsEnv = new Envelope(vertexEnv);
        allPointsEnv.expandToInclude(segEnv);
        double deltaX = allPointsEnv.getWidth() * 0.2;
        double deltaY = allPointsEnv.getHeight() * 0.2;
        double delta = Math.max(deltaX, deltaY);
        computeAreaEnv = new Envelope(allPointsEnv);
        computeAreaEnv.expandBy(delta);
    }

    private void computeConvexHull() {
        GeometryFactory fact = new GeometryFactory();
        Coordinate[] coords = getPointArray();
        ConvexHull hull = new ConvexHull(coords, fact);
        convexHull = hull.getConvexHull();
    }

    // /**
    // * Adds the segments in the Convex Hull of all sites in the input data as
    // linear constraints.
    // * This is required if TIN Refinement is performed. The hull segments are
    // flagged with a
    // unique
    // * data object to allow distinguishing them.
    // *
    // * @param convexHullSegmentData the data object to attach to each convex
    // hull segment
    // */
    // private void addConvexHullToConstraints(Object convexHullSegmentData) {
    // Coordinate[] coords = convexHull.getCoordinates();
    // for (int i = 1; i < coords.length; i++) {
    // Segment s = new Segment(coords[i - 1], coords[i], convexHullSegmentData);
    // addConstraintIfUnique(s);
    // }
    // }
    // private void addConstraintIfUnique(Segment r) {
    // boolean exists = false;
    // Iterator it = segments.iterator();
    // Segment s = null;
    // while (it.hasNext()) {
    // s = (Segment) it.next();
    // if (r.equalsTopo(s)) {
    // exists = true;
    // }
    // }
    // if (!exists) {
    // segments.add((Object) r);
    // }
    // }
    private Coordinate[] getPointArray() {
        Coordinate[] pts = new Coordinate[initialVertices.size() + segVertices.size()];
        int index = 0;
        for (Iterator i = initialVertices.iterator(); i.hasNext(); ) {
            Vertex v = (Vertex) i.next();
            pts[index++] = v.getCoordinate();
        }
        for (Iterator i2 = segVertices.iterator(); i2.hasNext(); ) {
            Vertex v = (Vertex) i2.next();
            pts[index++] = v.getCoordinate();
        }
        return pts;
    }

    private ConstraintVertex createVertex(Coordinate p) {
        ConstraintVertex v = null;
        if (vertexFactory != null)
            v = vertexFactory.createVertex(p, null);
        else
            v = new ConstraintVertex(p);
        return v;
    }

    /**
     * Creates a vertex on a constraint segment
     *
     * @param p the location of the vertex to create
     * @param seg the constraint segment it lies on
     * @return the new constraint vertex
     */
    private ConstraintVertex createVertex(Coordinate p, Segment seg) {
        ConstraintVertex v = null;
        if (vertexFactory != null)
            v = vertexFactory.createVertex(p, seg);
        else
            v = new ConstraintVertex(p);
        v.setOnConstraint(true);
        return v;
    }

    /**
     * Inserts all sites in a collection
     *
     * @param vertices a collection of ConstraintVertex
     */
    private void insertSites(Collection vertices) {
        Debug.println("Adding sites: " + vertices.size());
        for (Iterator i = vertices.iterator(); i.hasNext(); ) {
            ConstraintVertex v = (ConstraintVertex) i.next();
            insertSite(v);
        }
    }

    private ConstraintVertex insertSite(ConstraintVertex v) {
        KdNode kdnode = kdt.insert(v.getCoordinate(), v);
        if (!kdnode.isRepeated()) {
            incDel.insertSite(v);
        } else {
            ConstraintVertex snappedV = (ConstraintVertex) kdnode.getData();
            snappedV.merge(v);
            return snappedV;
            // testing
            // if ( v.isOnConstraint() && ! currV.isOnConstraint()) {
            // System.out.println(v);
            // }
        }
        return v;
    }

    public void insertSite(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================================================================
    public void formInitialDelaunay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================================================================
    private final static int MAX_SPLIT_ITER = 99;

    public void enforceConstraints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addConstraintVertices() {
        computeConvexHull();
        // insert constraint vertices as sites
        insertSites(segVertices);
    }

    /*
	 * private List findMissingConstraints() { List missingSegs = new ArrayList();
	 * for (int i = 0; i < segments.size(); i++) { Segment s = (Segment)
	 * segments.get(i); QuadEdge q = subdiv.locate(s.getStart(), s.getEnd()); if
	 * (q == null) missingSegs.add(s); } return missingSegs; }
	 */
    private int enforceGabriel(Collection segsToInsert) {
        List newSegments = new ArrayList();
        int splits = 0;
        List segsToRemove = new ArrayList();
        /**
         * On each iteration must always scan all constraint (sub)segments, since
         * some constraints may be rebroken by Delaunay triangle flipping caused by
         * insertion of another constraint. However, this process must converge
         * eventually, with no splits remaining to find.
         */
        for (Iterator i = segsToInsert.iterator(); i.hasNext(); ) {
            Segment seg = (Segment) i.next();
            // System.out.println(seg);
            Coordinate encroachPt = findNonGabrielPoint(seg);
            // no encroachment found - segment must already be in subdivision
            if (encroachPt == null)
                continue;
            // compute split point
            splitPt = splitFinder.findSplitPoint(seg, encroachPt);
            ConstraintVertex splitVertex = createVertex(splitPt, seg);
            // DebugFeature.addLineSegment(DEBUG_SEG_SPLIT, encroachPt, splitPt, "");
            // Debug.println(WKTWriter.toLineString(encroachPt, splitPt));
            /**
             * Check whether the inserted point still equals the split pt. This will
             * not be the case if the split pt was too close to an existing site. If
             * the point was snapped, the triangulation will not respect the inserted
             * constraint - this is a failure. This can be caused by:
             * <ul>
             * <li>An initial site that lies very close to a constraint segment The
             * cure for this is to remove any initial sites which are close to
             * constraint segments in a preprocessing phase.
             * <li>A narrow constraint angle which causing repeated splitting until
             * the split segments are too small. The cure for this is to either choose
             * better split points or "guard" narrow angles by cracking the segments
             * equidistant from the corner.
             * </ul>
             */
            ConstraintVertex insertedVertex = insertSite(splitVertex);
            if (!insertedVertex.getCoordinate().equals2D(splitPt)) {
                Debug.println("Split pt snapped to: " + insertedVertex);
                // throw new ConstraintEnforcementException("Split point snapped to
                // existing point
                // (tolerance too large or constraint interior narrow angle?)",
                // splitPt);
            }
            // split segment and record the new halves
            Segment s1 = new Segment(seg.getStartX(), seg.getStartY(), seg.getStartZ(), splitVertex.getX(), splitVertex.getY(), splitVertex.getZ(), seg.getData());
            Segment s2 = new Segment(splitVertex.getX(), splitVertex.getY(), splitVertex.getZ(), seg.getEndX(), seg.getEndY(), seg.getEndZ(), seg.getData());
            newSegments.add(s1);
            newSegments.add(s2);
            segsToRemove.add(seg);
            splits = splits + 1;
        }
        segsToInsert.removeAll(segsToRemove);
        segsToInsert.addAll(newSegments);
        return splits;
    }

    //	public static final String DEBUG_SEG_SPLIT = "C:\\proj\\CWB\\test\\segSplit.jml";
    /**
     * Given a set of points stored in the kd-tree and a line segment defined by
     * two points in this set, finds a {@link Coordinate} in the circumcircle of
     * the line segment, if one exists. This is called the Gabriel point - if none
     * exists then the segment is said to have the Gabriel condition. Uses the
     * heuristic of finding the non-Gabriel point closest to the midpoint of the
     * segment.
     *
     * @param p
     *          start of the line segment
     * @param q
     *          end of the line segment
     * @return a point which is non-Gabriel
     * or null if no point is non-Gabriel
     */
    private Coordinate findNonGabrielPoint(Segment seg) {
        Coordinate p = seg.getStart();
        Coordinate q = seg.getEnd();
        // Find the mid point on the line and compute the radius of enclosing circle
        Coordinate midPt = new Coordinate((p.x + q.x) / 2.0, (p.y + q.y) / 2.0);
        double segRadius = p.distance(midPt);
        // compute envelope of circumcircle
        Envelope env = new Envelope(midPt);
        env.expandBy(segRadius);
        // Find all points in envelope
        List result = kdt.query(env);
        // For each point found, test if it falls strictly in the circle
        // find closest point
        Coordinate closestNonGabriel = null;
        double minDist = Double.MAX_VALUE;
        for (Iterator i = result.iterator(); i.hasNext(); ) {
            KdNode nextNode = (KdNode) i.next();
            Coordinate testPt = nextNode.getCoordinate();
            // ignore segment endpoints
            if (testPt.equals2D(p) || testPt.equals2D(q))
                continue;
            double testRadius = midPt.distance(testPt);
            if (testRadius < segRadius) {
                // double testDist = seg.distance(testPt);
                double testDist = testRadius;
                if (closestNonGabriel == null || testDist < minDist) {
                    closestNonGabriel = testPt;
                    minDist = testDist;
                }
            }
        }
        return closestNonGabriel;
    }
}
