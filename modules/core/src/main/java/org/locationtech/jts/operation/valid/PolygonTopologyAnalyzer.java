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
package org.locationtech.jts.operation.valid;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.algorithm.PointLocation;
import org.locationtech.jts.algorithm.PolygonNodeTopology;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.noding.BasicSegmentString;
import org.locationtech.jts.noding.MCIndexNoder;
import org.locationtech.jts.noding.SegmentString;

/**
 * Analyzes the topology of polygonal geometry
 * to determine whether it is valid.
 * <p>
 * Analyzing polygons with inverted rings (shells or exverted holes)
 * is performed if specified.
 * Inverted rings may cause a disconnected interior due to a self-touch;
 * this is reported by {@link #isInteriorDisconnectedBySelfTouch()}.
 *
 * @author mdavis
 */
class PolygonTopologyAnalyzer {

    public static boolean isRingNested(LinearRing test, LinearRing target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate findNonEqualVertex(LinearRing ring, Coordinate p) {
        int i = 1;
        Coordinate next = ring.getCoordinateN(i);
        while (next.equals2D(p) && i < ring.getNumPoints() - 1) {
            i += 1;
            next = ring.getCoordinateN(i);
        }
        return next;
    }

    /**
     * Tests whether a touching segment is interior to a ring.
     * <p>
     * Preconditions:
     * <ul>
     * <li>The segment does not intersect the ring other than at the endpoints
     * <li>The segment vertex p0 lies on the ring
     * <li>The ring does not self-cross, but it may self-touch
     * </ul>
     * This works for both shells and holes, but the caller must know
     * the ring role.
     *
     * @param p0 the touching vertex of the segment
     * @param p1 the second vertex of the segment
     * @param ringPts the points of the ring
     * @return true if the segment is inside the ring.
     */
    private static boolean isIncidentSegmentInRing(Coordinate p0, Coordinate p1, Coordinate[] ringPts) {
        int index = intersectingSegIndex(ringPts, p0);
        if (index < 0) {
            throw new IllegalArgumentException("Segment vertex does not intersect ring");
        }
        Coordinate rPrev = findRingVertexPrev(ringPts, index, p0);
        Coordinate rNext = findRingVertexNext(ringPts, index, p0);
        /**
         * If ring orientation is not normalized, flip the corner orientation
         */
        boolean isInteriorOnRight = !Orientation.isCCW(ringPts);
        if (!isInteriorOnRight) {
            Coordinate temp = rPrev;
            rPrev = rNext;
            rNext = temp;
        }
        return PolygonNodeTopology.isInteriorSegment(p0, rPrev, rNext, p1);
    }

    /**
     * Finds the ring vertex previous to a node point on a ring
     * (which is contained in the index'th segment,
     * as either the start vertex or an interior point).
     * Repeated points are skipped over.
     * @param ringPts the ring
     * @param index the index of the segment containing the node
     * @param node the node point
     *
     * @return the previous ring vertex
     */
    private static Coordinate findRingVertexPrev(Coordinate[] ringPts, int index, Coordinate node) {
        int iPrev = index;
        Coordinate prev = ringPts[iPrev];
        while (node.equals2D(prev)) {
            iPrev = ringIndexPrev(ringPts, iPrev);
            prev = ringPts[iPrev];
        }
        return prev;
    }

    /**
     * Finds the ring vertex next from a node point on a ring
     * (which is contained in the index'th segment,
     * as either the start vertex or an interior point).
     * Repeated points are skipped over.
     * @param ringPts the ring
     * @param index the index of the segment containing the node
     * @param node the node point
     *
     * @return the next ring vertex
     */
    private static Coordinate findRingVertexNext(Coordinate[] ringPts, int index, Coordinate node) {
        //-- safe, since index is always the start of a ring segment
        int iNext = index + 1;
        Coordinate next = ringPts[iNext];
        while (node.equals2D(next)) {
            iNext = ringIndexNext(ringPts, iNext);
            next = ringPts[iNext];
        }
        return next;
    }

    private static int ringIndexPrev(Coordinate[] ringPts, int index) {
        if (index == 0)
            return ringPts.length - 2;
        return index - 1;
    }

    private static int ringIndexNext(Coordinate[] ringPts, int index) {
        if (index >= ringPts.length - 2)
            return 0;
        return index + 1;
    }

    /**
     * Computes the index of the segment which intersects a given point.
     * @param ringPts the ring points
     * @param pt the intersection point
     * @return the intersection segment index, or -1 if no intersection is found
     */
    private static int intersectingSegIndex(Coordinate[] ringPts, Coordinate pt) {
        for (int i = 0; i < ringPts.length - 1; i++) {
            if (PointLocation.isOnSegment(pt, ringPts[i], ringPts[i + 1])) {
                //-- check if pt is the start point of the next segment
                if (pt.equals2D(ringPts[i + 1])) {
                    return i + 1;
                }
                return i;
            }
        }
        return -1;
    }

    public static Coordinate findSelfIntersection(LinearRing ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isInvertedRingValid;

    private PolygonIntersectionAnalyzer intFinder;

    private List<PolygonRing> polyRings = null;

    private Coordinate disconnectionPt = null;

    /**
     * Creates a new analyzer for a {@link Polygon} or {@link MultiPolygon}.
     *
     * @param geom a Polygon or MultiPolygon
     * @param isInvertedRingValid a flag indicating whether inverted rings are allowed
     */
    public PolygonTopologyAnalyzer(Geometry geom, boolean isInvertedRingValid) {
        this.isInvertedRingValid = isInvertedRingValid;
        analyze(geom);
    }

    public boolean hasInvalidIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInvalidCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getInvalidLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteriorDisconnected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getDisconnectionLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkInteriorDisconnectedByHoleCycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkInteriorDisconnectedBySelfTouch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void analyze(Geometry geom) {
        if (geom.isEmpty())
            return;
        List<SegmentString> segStrings = createSegmentStrings(geom, isInvertedRingValid);
        polyRings = getPolygonRings(segStrings);
        intFinder = analyzeIntersections(segStrings);
        if (intFinder.hasDoubleTouch()) {
            disconnectionPt = intFinder.getDoubleTouchLocation();
            return;
        }
    }

    private PolygonIntersectionAnalyzer analyzeIntersections(List<SegmentString> segStrings) {
        PolygonIntersectionAnalyzer segInt = new PolygonIntersectionAnalyzer(isInvertedRingValid);
        MCIndexNoder noder = new MCIndexNoder();
        noder.setSegmentIntersector(segInt);
        noder.computeNodes(segStrings);
        return segInt;
    }

    private static List<SegmentString> createSegmentStrings(Geometry geom, boolean isInvertedRingValid) {
        List<SegmentString> segStrings = new ArrayList<SegmentString>();
        if (geom instanceof LinearRing) {
            LinearRing ring = (LinearRing) geom;
            segStrings.add(createSegString(ring, null));
            return segStrings;
        }
        for (int i = 0; i < geom.getNumGeometries(); i++) {
            Polygon poly = (Polygon) geom.getGeometryN(i);
            if (poly.isEmpty())
                continue;
            boolean hasHoles = poly.getNumInteriorRing() > 0;
            //--- polygons with no holes do not need connected interior analysis
            PolygonRing shellRing = null;
            if (hasHoles || isInvertedRingValid) {
                shellRing = new PolygonRing(poly.getExteriorRing());
            }
            segStrings.add(createSegString(poly.getExteriorRing(), shellRing));
            for (int j = 0; j < poly.getNumInteriorRing(); j++) {
                LinearRing hole = poly.getInteriorRingN(j);
                if (hole.isEmpty())
                    continue;
                PolygonRing holeRing = new PolygonRing(hole, j, shellRing);
                segStrings.add(createSegString(hole, holeRing));
            }
        }
        return segStrings;
    }

    private static List<PolygonRing> getPolygonRings(List<SegmentString> segStrings) {
        List<PolygonRing> polyRings = null;
        for (SegmentString ss : segStrings) {
            PolygonRing polyRing = (PolygonRing) ss.getData();
            if (polyRing != null) {
                if (polyRings == null) {
                    polyRings = new ArrayList<PolygonRing>();
                }
                polyRings.add(polyRing);
            }
        }
        return polyRings;
    }

    private static SegmentString createSegString(LinearRing ring, PolygonRing polyRing) {
        Coordinate[] pts = ring.getCoordinates();
        //--- repeated points must be removed for accurate intersection detection
        if (CoordinateArrays.hasRepeatedPoints(pts)) {
            pts = CoordinateArrays.removeRepeatedPoints(pts);
        }
        SegmentString ss = new BasicSegmentString(pts, polyRing);
        return ss;
    }
}
