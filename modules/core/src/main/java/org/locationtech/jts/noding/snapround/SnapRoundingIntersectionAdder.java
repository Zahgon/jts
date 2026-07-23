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
package org.locationtech.jts.noding.snapround;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.Distance;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.noding.NodedSegmentString;
import org.locationtech.jts.noding.SegmentIntersector;
import org.locationtech.jts.noding.SegmentString;

/**
 * Finds intersections between line segments which will be snap-rounded,
 * and adds them as nodes to the segments.
 * <p>
 * Intersections are detected and computed using full precision.
 * Snapping takes place in a subsequent phase.
 * <p>
 * The intersection points are recorded, so that HotPixels can be created for them.
 * <p>
 * To avoid robustness issues with vertices which lie very close to line segments
 * a heuristic is used:
 * nodes are created if a vertex lies within a tolerance distance
 * of the interior of a segment.
 * The tolerance distance is chosen to be significantly below the snap-rounding grid size.
 * This has empirically proven to eliminate noding failures.
 *
 * @version 1.17
 */
public class SnapRoundingIntersectionAdder implements SegmentIntersector {

    private final LineIntersector li;

    private final List<Coordinate> intersections;

    private final double nearnessTol;

    /**
     * Creates an intersector which finds all snapped interior intersections,
     * and adds them as nodes.
     *
     * @param nearnessTol the intersection distance tolerance
     */
    public SnapRoundingIntersectionAdder(double nearnessTol) {
        this.nearnessTol = nearnessTol;
        /**
         * Intersections are detected and computed using full precision.
         * They are snapped in a subsequent phase.
         */
        li = new RobustLineIntersector();
        intersections = new ArrayList();
    }

    public List<Coordinate> getIntersections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void processIntersections(SegmentString e0, int segIndex0, SegmentString e1, int segIndex1) {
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
     * @param edge
     * @param segIndex
     * @param p0
     * @param p1
     */
    private void processNearVertex(Coordinate p, SegmentString edge, int segIndex, Coordinate p0, Coordinate p1) {
        /**
         * Don't add intersection if candidate vertex is near endpoints of segment.
         * This avoids creating "zig-zag" linework
         * (since the vertex could actually be outside the segment envelope).
         */
        if (p.distance(p0) < nearnessTol)
            return;
        if (p.distance(p1) < nearnessTol)
            return;
        double distSeg = Distance.pointToSegment(p, p0, p1);
        if (distSeg < nearnessTol) {
            intersections.add(p);
            ((NodedSegmentString) edge).addIntersection(p, segIndex);
        }
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
