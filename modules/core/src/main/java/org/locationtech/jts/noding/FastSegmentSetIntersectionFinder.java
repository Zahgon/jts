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

import java.util.Collection;

/**
 * Finds if two sets of {@link SegmentString}s intersect.
 * Uses indexing for fast performance and to optimize repeated tests
 * against a target set of lines.
 * Short-circuited to return as soon an intersection is found.
 *
 * Immutable and thread-safe.
 *
 * @version 1.7
 */
public class FastSegmentSetIntersectionFinder {

    private final SegmentSetMutualIntersector segSetMutInt;

    // for testing purposes
    // private SimpleSegmentSetMutualIntersector mci;
    /**
     * Creates an intersection finder against a given set of segment strings.
     *
     * @param baseSegStrings the segment strings to search for intersections
     */
    public FastSegmentSetIntersectionFinder(Collection baseSegStrings) {
        segSetMutInt = new MCIndexSegmentSetMutualIntersector(baseSegStrings);
    }

    public SegmentSetMutualIntersector getSegmentSetIntersector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Collection segStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Collection segStrings, SegmentIntersectionDetector intDetector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
