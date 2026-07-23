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
package org.locationtech.jts.noding;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.geom.Coordinate;

/**
 * Finds non-noded intersections in a set of {@link SegmentString}s,
 * if any exist.
 * <p>
 * Non-noded intersections include:
 * <ul>
 * <li><b>Interior intersections</b> which lie in the interior of a segment
 * (with another segment interior or with a vertex or endpoint)
 * <li><b>Vertex intersections</b> which occur at vertices in the interior of {@link SegmentString}s
 * (with a segment string endpoint or with another interior vertex)
 * </ul>
 * The finder can be limited to finding only interior intersections
 * by setting {@link #setInteriorIntersectionsOnly(boolean)}.
 * <p>
 * By default only the first intersection is found,
 * but all can be found by setting {@link #setFindAllIntersections(boolean)}
 *
 * @version 1.7
 */
public class NodingIntersectionFinder implements SegmentIntersector {

    public static NodingIntersectionFinder createAnyIntersectionFinder(LineIntersector li) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodingIntersectionFinder createAllIntersectionsFinder(LineIntersector li) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodingIntersectionFinder createInteriorIntersectionsFinder(LineIntersector li) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodingIntersectionFinder createIntersectionCounter(LineIntersector li) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodingIntersectionFinder createInteriorIntersectionCounter(LineIntersector li) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean findAllIntersections = false;

    private boolean isCheckEndSegmentsOnly = false;

    private boolean keepIntersections = true;

    private boolean isInteriorIntersectionsOnly = false;

    private LineIntersector li;

    private Coordinate interiorIntersection = null;

    private Coordinate[] intSegments = null;

    private List intersections = new ArrayList();

    private int intersectionCount = 0;

    /**
     * Creates an intersection finder which finds an intersection
     * if one exists
     *
     * @param li the LineIntersector to use
     */
    public NodingIntersectionFinder(LineIntersector li) {
        this.li = li;
        interiorIntersection = null;
    }

    public void setFindAllIntersections(boolean findAllIntersections) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInteriorIntersectionsOnly(boolean isInteriorIntersectionsOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCheckEndSegmentsOnly(boolean isCheckEndSegmentsOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeepIntersections(boolean keepIntersections) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getIntersections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getIntersectionSegments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void processIntersections(SegmentString e0, int segIndex0, SegmentString e1, int segIndex1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests if an intersection occurs between a segmentString interior vertex and another vertex.
     * Note that intersections between two endpoint vertices are valid noding,
     * and are not flagged.
     *
     * @param p00 a segment vertex
     * @param p01 a segment vertex
     * @param p10 a segment vertex
     * @param p11 a segment vertex
     * @param isEnd00 true if vertex is a segmentString endpoint
     * @param isEnd01 true if vertex is a segmentString endpoint
     * @param isEnd10 true if vertex is a segmentString endpoint
     * @param isEnd11 true if vertex is a segmentString endpoint
     * @return true if an intersection is found
     */
    private static boolean isInteriorVertexIntersection(Coordinate p00, Coordinate p01, Coordinate p10, Coordinate p11, boolean isEnd00, boolean isEnd01, boolean isEnd10, boolean isEnd11) {
        if (isInteriorVertexIntersection(p00, p10, isEnd00, isEnd10))
            return true;
        if (isInteriorVertexIntersection(p00, p11, isEnd00, isEnd11))
            return true;
        if (isInteriorVertexIntersection(p01, p10, isEnd01, isEnd10))
            return true;
        if (isInteriorVertexIntersection(p01, p11, isEnd01, isEnd11))
            return true;
        return false;
    }

    /**
     * Tests if two vertices with at least one in a segmentString interior
     * are equal.
     *
     * @param p0 a segment vertex
     * @param p1 a segment vertex
     * @param isEnd0 true if vertex is a segmentString endpoint
     * @param isEnd1 true if vertex is a segmentString endpoint
     * @return true if an intersection is found
     */
    private static boolean isInteriorVertexIntersection(Coordinate p0, Coordinate p1, boolean isEnd0, boolean isEnd1) {
        // Intersections between endpoints are valid nodes, so not reported
        if (isEnd0 && isEnd1)
            return false;
        if (p0.equals2D(p1)) {
            return true;
        }
        return false;
    }

    /**
     * Tests whether a segment in a {@link SegmentString} is an end segment.
     * (either the first or last).
     *
     * @param segStr a segment string
     * @param index the index of a segment in the segment string
     * @return true if the segment is an end segment
     */
    private static boolean isEndSegment(SegmentString segStr, int index) {
        if (index == 0)
            return true;
        if (index >= segStr.size() - 2)
            return true;
        return false;
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
