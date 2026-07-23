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
package org.locationtech.jts.operation.buffer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geomgraph.DirectedEdge;

/**
 * Locates a subgraph inside a set of subgraphs,
 * in order to determine the outside depth of the subgraph.
 * The input subgraphs are assumed to have had depths
 * already calculated for their edges.
 *
 * @version 1.7
 */
class SubgraphDepthLocater {

    private Collection subgraphs;

    private LineSegment seg = new LineSegment();

    public SubgraphDepthLocater(List subgraphs) {
        this.subgraphs = subgraphs;
    }

    public int getDepth(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds all non-horizontal segments intersecting the stabbing line.
     * The stabbing line is the ray to the right of stabbingRayLeftPt.
     *
     * @param stabbingRayLeftPt the left-hand origin of the stabbing line
     * @return a List of {@link DepthSegments} intersecting the stabbing line
     */
    private List findStabbedSegments(Coordinate stabbingRayLeftPt) {
        List stabbedSegments = new ArrayList();
        for (Iterator i = subgraphs.iterator(); i.hasNext(); ) {
            BufferSubgraph bsg = (BufferSubgraph) i.next();
            // optimization - don't bother checking subgraphs which the ray does not intersect
            Envelope env = bsg.getEnvelope();
            if (stabbingRayLeftPt.y < env.getMinY() || stabbingRayLeftPt.y > env.getMaxY())
                continue;
            findStabbedSegments(stabbingRayLeftPt, bsg.getDirectedEdges(), stabbedSegments);
        }
        return stabbedSegments;
    }

    /**
     * Finds all non-horizontal segments intersecting the stabbing line
     * in the list of dirEdges.
     * The stabbing line is the ray to the right of stabbingRayLeftPt.
     *
     * @param stabbingRayLeftPt the left-hand origin of the stabbing line
     * @param stabbedSegments the current list of {@link DepthSegments} intersecting the stabbing line
     */
    private void findStabbedSegments(Coordinate stabbingRayLeftPt, List dirEdges, List stabbedSegments) {
        /**
         * Check all forward DirectedEdges only.  This is still general,
         * because each Edge has a forward DirectedEdge.
         */
        for (Iterator i = dirEdges.iterator(); i.hasNext(); ) {
            DirectedEdge de = (DirectedEdge) i.next();
            if (!de.isForward())
                continue;
            findStabbedSegments(stabbingRayLeftPt, de, stabbedSegments);
        }
    }

    /**
     * Finds all non-horizontal segments intersecting the stabbing line
     * in the input dirEdge.
     * The stabbing line is the ray to the right of stabbingRayLeftPt.
     *
     * @param stabbingRayLeftPt the left-hand origin of the stabbing line
     * @param stabbedSegments the current list of {@link DepthSegments} intersecting the stabbing line
     */
    private void findStabbedSegments(Coordinate stabbingRayLeftPt, DirectedEdge dirEdge, List stabbedSegments) {
        Coordinate[] pts = dirEdge.getEdge().getCoordinates();
        for (int i = 0; i < pts.length - 1; i++) {
            seg.p0 = pts[i];
            seg.p1 = pts[i + 1];
            // ensure segment always points upwards
            if (seg.p0.y > seg.p1.y)
                seg.reverse();
            // skip segment if it is left of the stabbing line
            double maxx = Math.max(seg.p0.x, seg.p1.x);
            if (maxx < stabbingRayLeftPt.x)
                continue;
            // skip horizontal segments (there will be a non-horizontal one carrying the same depth info
            if (seg.isHorizontal())
                continue;
            // skip if segment is above or below stabbing line
            if (stabbingRayLeftPt.y < seg.p0.y || stabbingRayLeftPt.y > seg.p1.y)
                continue;
            // skip if stabbing ray is right of the segment
            if (Orientation.index(seg.p0, seg.p1, stabbingRayLeftPt) == Orientation.RIGHT)
                continue;
            // stabbing line cuts this segment, so record it
            int depth = dirEdge.getDepth(Position.LEFT);
            // if segment direction was flipped, use RHS depth instead
            if (!seg.p0.equals(pts[i]))
                depth = dirEdge.getDepth(Position.RIGHT);
            DepthSegment ds = new DepthSegment(seg, depth);
            stabbedSegments.add(ds);
        }
    }

    /**
     * A segment from a directed edge which has been assigned a depth value
     * for its sides.
     */
    static class DepthSegment implements Comparable {

        private LineSegment upwardSeg;

        private int leftDepth;

        public DepthSegment(LineSegment seg, int depth) {
            // Assert: input seg is upward (p0.y <= p1.y)
            upwardSeg = new LineSegment(seg);
            this.leftDepth = depth;
        }

        public boolean isUpward() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int compareTo(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int OLDcompareTo(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
