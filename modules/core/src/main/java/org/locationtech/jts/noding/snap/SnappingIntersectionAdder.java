/*
 * Copyright (c) 2016 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.noding.snap;

import org.locationtech.jts.algorithm.Distance;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.noding.NodedSegmentString;
import org.locationtech.jts.noding.SegmentIntersector;
import org.locationtech.jts.noding.SegmentString;

/**
 * Finds intersections between line segments which are being snapped,
 * and adds them as nodes.
 *
 * @version 1.17
 */
public class SnappingIntersectionAdder implements SegmentIntersector {

    private LineIntersector li = new RobustLineIntersector();

    private double snapTolerance;

    private SnappingPointIndex snapPointIndex;

    /**
     * Creates an intersector which finds intersections, snaps them,
     * and adds them as nodes.
     *
     * @param snapTolerance the snapping tolerance distance
     * @param snapPointIndex the snapPointIndex
     */
    public SnappingIntersectionAdder(double snapTolerance, SnappingPointIndex snapPointIndex) {
        this.snapPointIndex = snapPointIndex;
        this.snapTolerance = snapTolerance;
    }

    public void processIntersections(SegmentString seg0, int segIndex0, SegmentString seg1, int segIndex1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If an endpoint of one segment is near
     * the <i>interior</i> of the other segment, add it as an intersection.
     * EXCEPT if the endpoint is also close to a segment endpoint
     * (since this can introduce "zigs" in the linework).
     * <p>
     * This resolves situations where
     * a segment A endpoint is extremely close to another segment B,
     * but is not quite crossing.  Due to robustness issues
     * in orientation detection, this can
     * result in the snapped segment A crossing segment B
     * without a node being introduced.
     *
     * @param p
     * @param ss
     * @param segIndex
     * @param p0
     * @param p1
     */
    private void processNearVertex(SegmentString srcSS, int srcIndex, Coordinate p, SegmentString ss, int segIndex, Coordinate p0, Coordinate p1) {
        /**
         * Don't add intersection if candidate vertex is near endpoints of segment.
         * This avoids creating "zig-zag" linework
         * (since the vertex could actually be outside the segment envelope).
         * Also, this should have already been snapped.
         */
        if (p.distance(p0) < snapTolerance)
            return;
        if (p.distance(p1) < snapTolerance)
            return;
        double distSeg = Distance.pointToSegment(p, p0, p1);
        if (distSeg < snapTolerance) {
            // add node to target segment
            ((NodedSegmentString) ss).addIntersection(p, segIndex);
            // add node at vertex to source SS
            ((NodedSegmentString) srcSS).addIntersection(p, srcIndex);
        }
    }

    /**
     * Tests if segments are adjacent on the same SegmentString.
     * Closed segStrings require a check for the point shared by the beginning
     * and end segments.
     */
    private static boolean isAdjacent(SegmentString ss0, int segIndex0, SegmentString ss1, int segIndex1) {
        if (ss0 != ss1)
            return false;
        boolean isAdjacent = Math.abs(segIndex0 - segIndex1) == 1;
        if (isAdjacent)
            return true;
        if (ss0.isClosed()) {
            int maxSegIndex = ss0.size() - 1;
            if ((segIndex0 == 0 && segIndex1 == maxSegIndex) || (segIndex1 == 0 && segIndex0 == maxSegIndex)) {
                return true;
            }
        }
        return false;
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
