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
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.Coordinate;

/**
 * Detects and records an intersection between two {@link SegmentString}s,
 * if one exists.  Only a single intersection is recorded.
 * This strategy can be configured to search for <b>proper intersections</b>.
 * In this case, the presence of <i>any</i> kind of intersection will still be recorded,
 * but searching will continue until either a proper intersection has been found
 * or no intersections are detected.
 *
 * @version 1.7
 */
public class SegmentIntersectionDetector implements SegmentIntersector {

    private LineIntersector li;

    private boolean findProper = false;

    private boolean findAllTypes = false;

    private boolean hasIntersection = false;

    private boolean hasProperIntersection = false;

    private boolean hasNonProperIntersection = false;

    private Coordinate intPt = null;

    private Coordinate[] intSegments = null;

    /**
     * Creates an intersection finder using a {@link RobustLineIntersector}.
     */
    public SegmentIntersectionDetector() {
        this(new RobustLineIntersector());
    }

    /**
     * Creates an intersection finder using a given LineIntersector.
     *
     * @param li the LineIntersector to use
     */
    public SegmentIntersectionDetector(LineIntersector li) {
        this.li = li;
    }

    public void setFindProper(boolean findProper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFindAllIntersectionTypes(boolean findAllTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProperIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNonProperIntersection() {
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

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
