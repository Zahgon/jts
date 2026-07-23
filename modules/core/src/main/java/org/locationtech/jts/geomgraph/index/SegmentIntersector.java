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
package org.locationtech.jts.geomgraph.index;

import java.util.Collection;
import java.util.Iterator;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geomgraph.Edge;
import org.locationtech.jts.geomgraph.Node;

/**
 * Computes the intersection of line segments,
 * and adds the intersection to the edges containing the segments.
 *
 * @version 1.7
 */
public class SegmentIntersector {

    public static boolean isAdjacentSegments(int i1, int i2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * These variables keep track of what types of intersections were
     * found during ALL edges that have been intersected.
     */
    private boolean hasIntersection = false;

    private boolean hasProper = false;

    private boolean hasProperInterior = false;

    // the proper intersection point found
    private Coordinate properIntersectionPoint = null;

    private LineIntersector li;

    private boolean includeProper;

    private boolean recordIsolated;

    private boolean isSelfIntersection;

    //private boolean intersectionFound;
    private int numIntersections = 0;

    // testing only
    public int numTests = 0;

    private Collection[] bdyNodes;

    public SegmentIntersector(LineIntersector li, boolean includeProper, boolean recordIsolated) {
        this.li = li;
        this.includeProper = includeProper;
        this.recordIsolated = recordIsolated;
    }

    public void setBoundaryNodes(Collection bdyNodes0, Collection bdyNodes1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getProperIntersectionPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProperIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProperInteriorIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A trivial intersection is an apparent self-intersection which in fact
     * is simply the point shared by adjacent line segments.
     * Note that closed edges require a special check for the point shared by the beginning
     * and end segments.
     *
     * @oaram e0 edge 0
     * @param segIndex0 segment index 0
     * @param e1 edge 1
     * @param segIndex1 segment index 1
     * @return indicates a trivial intersection, a point shared by adjacent line segments
     */
    private boolean isTrivialIntersection(Edge e0, int segIndex0, Edge e1, int segIndex1) {
        if (e0 == e1) {
            if (li.getIntersectionNum() == 1) {
                if (isAdjacentSegments(segIndex0, segIndex1))
                    return true;
                if (e0.isClosed()) {
                    int maxSegIndex = e0.getNumPoints() - 1;
                    if ((segIndex0 == 0 && segIndex1 == maxSegIndex) || (segIndex1 == 0 && segIndex0 == maxSegIndex)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void addIntersections(Edge e0, int segIndex0, Edge e1, int segIndex1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isBoundaryPoint(LineIntersector li, Collection[] bdyNodes) {
        if (bdyNodes == null)
            return false;
        if (isBoundaryPointInternal(li, bdyNodes[0]))
            return true;
        if (isBoundaryPointInternal(li, bdyNodes[1]))
            return true;
        return false;
    }

    private boolean isBoundaryPointInternal(LineIntersector li, Collection bdyNodes) {
        for (Iterator i = bdyNodes.iterator(); i.hasNext(); ) {
            Node node = (Node) i.next();
            Coordinate pt = node.getCoordinate();
            if (li.isIntersection(pt))
                return true;
        }
        return false;
    }
}
