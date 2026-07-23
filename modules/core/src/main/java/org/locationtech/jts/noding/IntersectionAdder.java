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

import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.geom.Coordinate;

/**
 * Computes the possible intersections between two line segments in {@link NodedSegmentString}s
 * and adds them to each string
 * using {@link NodedSegmentString#addIntersection(LineIntersector, int, int, int)}.
 *
 * @version 1.7
 */
public class IntersectionAdder implements SegmentIntersector {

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

    private boolean hasInterior = false;

    // the proper intersection point found
    private Coordinate properIntersectionPoint = null;

    private LineIntersector li;

    private boolean isSelfIntersection;

    //private boolean intersectionFound;
    public int numIntersections = 0;

    public int numInteriorIntersections = 0;

    public int numProperIntersections = 0;

    // testing only
    public int numTests = 0;

    public IntersectionAdder(LineIntersector li) {
        this.li = li;
    }

    public LineIntersector getLineIntersector() {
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

    public boolean hasInteriorIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A trivial intersection is an apparent self-intersection which in fact
     * is simply the point shared by adjacent line segments.
     * Note that closed edges require a special check for the point shared by the beginning
     * and end segments.
     */
    private boolean isTrivialIntersection(SegmentString e0, int segIndex0, SegmentString e1, int segIndex1) {
        if (e0 == e1) {
            if (li.getIntersectionNum() == 1) {
                if (isAdjacentSegments(segIndex0, segIndex1))
                    return true;
                if (e0.isClosed()) {
                    int maxSegIndex = e0.size() - 1;
                    if ((segIndex0 == 0 && segIndex1 == maxSegIndex) || (segIndex1 == 0 && segIndex0 == maxSegIndex)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void processIntersections(SegmentString e0, int segIndex0, SegmentString e1, int segIndex1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
