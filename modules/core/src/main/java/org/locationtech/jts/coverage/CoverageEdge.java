/*
 * Copyright (c) 2022 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.coverage;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.io.WKTWriter;

/**
 * An edge of a polygonal coverage formed from all or a section of a polygon ring.
 * An edge may be a free ring, which is a ring which has no node points
 * (i.e. does not share a vertex with any other rings in the parent coverage).
 *
 * @author mdavis
 */
class CoverageEdge {

    public static final int RING_COUNT_INNER = 2;

    public static final int RING_COUNT_OUTER = 1;

    public static CoverageEdge createEdge(Coordinate[] ring, boolean isPrimary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoverageEdge createEdge(Coordinate[] ring, int start, int end, boolean isPrimary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] extractEdgePoints(Coordinate[] ring, int start, int end) {
        int size = start < end ? end - start + 1 : ring.length - start + end;
        Coordinate[] pts = new Coordinate[size];
        int iring = start;
        for (int i = 0; i < size; i++) {
            pts[i] = ring[iring].copy();
            iring += 1;
            if (iring >= ring.length)
                iring = 1;
        }
        return pts;
    }

    public static LineSegment key(Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LineSegment key(Coordinate[] ring, int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate findDistinctPoint(Coordinate[] pts, int index, boolean isForward, Coordinate pt) {
        int inc = isForward ? 1 : -1;
        int i = index;
        do {
            if (!pts[i].equals2D(pt)) {
                return pts[i];
            }
            // increment index with wrapping
            i += inc;
            if (i < 0) {
                i = pts.length - 1;
            } else if (i > pts.length - 1) {
                i = 0;
            }
        } while (i != index);
        throw new IllegalStateException("Edge does not contain distinct points");
    }

    private Coordinate[] pts;

    private int ringCount = 0;

    private boolean isFreeRing = true;

    private boolean isPrimary = true;

    private int adjacentIndex0 = -1;

    private int adjacentIndex1 = -1;

    public CoverageEdge(Coordinate[] pts, boolean isPrimary, boolean isFreeRing) {
        this.pts = pts;
        this.isPrimary = isPrimary;
        this.isFreeRing = isFreeRing;
    }

    public void incRingCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRingCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOuter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrimary(boolean isPrimary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRemovableRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFreeRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCoordinates(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getEndCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getStartCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString toLineString(GeometryFactory geomFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAdjacentIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAdjacentIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
