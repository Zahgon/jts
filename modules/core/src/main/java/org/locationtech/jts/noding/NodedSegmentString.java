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
import java.util.Collection;
import java.util.List;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.impl.CoordinateArraySequence;
import org.locationtech.jts.io.WKTWriter;

/**
 * Represents a list of contiguous line segments,
 * and supports noding the segments.
 * The line segments are represented by an array of {@link Coordinate}s.
 * Intended to optimize the noding of contiguous segments by
 * reducing the number of allocated objects.
 * {@link SegmentString}s can carry a context object, which is useful
 * for preserving topological or parentage information.
 * All noded substrings are initialized with the same context object.
 * <p>
 * For read-only applications use {@link BasicSegmentString},
 * which is (slightly) more lightweight.
 *
 * @version 1.7
 * @see BasicSegmentString
 */
public class NodedSegmentString implements NodableSegmentString {

    public static List getNodedSubstrings(Collection segStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void getNodedSubstrings(Collection segStrings, Collection resultEdgelist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SegmentNodeList nodeList = new SegmentNodeList(this);

    private Coordinate[] pts;

    private Object data;

    /**
     * Creates a instance from a list of vertices and optional data object.
     *
     * @param pts the vertices of the segment string
     * @param data the user-defined data of this segment string (may be null)
     */
    public NodedSegmentString(Coordinate[] pts, Object data) {
        this.pts = pts;
        this.data = data;
    }

    /**
     * Creates a new instance from a {@link SegmentString}.
     *
     * @param ss the segment string to use
     */
    public NodedSegmentString(SegmentString ss) {
        this.pts = ss.getCoordinates();
        this.data = ss.getData();
    }

    public Object getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SegmentNodeList getNodeList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getNodedCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSegmentOctant(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int safeOctant(Coordinate p0, Coordinate p1) {
        if (p0.equals2D(p1))
            return 0;
        return Octant.octant(p0, p1);
    }

    public void addIntersections(LineIntersector li, int segmentIndex, int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIntersection(LineIntersector li, int segmentIndex, int geomIndex, int intIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIntersection(Coordinate intPt, int segmentIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SegmentNode addIntersectionNode(Coordinate intPt, int segmentIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
