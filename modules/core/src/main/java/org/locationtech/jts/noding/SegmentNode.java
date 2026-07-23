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

import java.io.PrintStream;
import org.locationtech.jts.geom.Coordinate;

/**
 * Represents an intersection point between two {@link SegmentString}s.
 *
 * @version 1.7
 */
public class SegmentNode implements Comparable {

    private final NodedSegmentString segString;

    // the point of intersection
    public final Coordinate coord;

    // the index of the containing line segment in the parent edge
    public final int segmentIndex;

    private final int segmentOctant;

    private final boolean isInterior;

    public SegmentNode(NodedSegmentString segString, Coordinate coord, int segmentIndex, int segmentOctant) {
        this.segString = segString;
        this.coord = coord.copy();
        this.segmentIndex = segmentIndex;
        this.segmentOctant = segmentOctant;
        isInterior = !coord.equals2D(segString.getCoordinate(segmentIndex));
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInterior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEndPoint(int maxSegmentIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
