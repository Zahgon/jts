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

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.util.PolygonExtracter;
import org.locationtech.jts.noding.BasicSegmentString;

class CoverageRing extends BasicSegmentString {

    public static List<CoverageRing> createRings(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<CoverageRing> createRings(List<Polygon> polygons) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void createRings(Polygon poly, List<CoverageRing> rings) {
        if (poly.isEmpty())
            return;
        addRing(poly.getExteriorRing(), true, rings);
        for (int i = 0; i < poly.getNumInteriorRing(); i++) {
            addRing(poly.getInteriorRingN(i), false, rings);
        }
    }

    private static void addRing(LinearRing ring, boolean isShell, List<CoverageRing> rings) {
        if (ring.isEmpty())
            return;
        rings.add(createRing(ring, isShell));
    }

    private static CoverageRing createRing(LinearRing ring, boolean isShell) {
        Coordinate[] pts = ring.getCoordinates();
        if (CoordinateArrays.hasRepeatedOrInvalidPoints(pts)) {
            pts = CoordinateArrays.removeRepeatedOrInvalidPoints(pts);
        }
        boolean isCCW = Orientation.isCCW(pts);
        boolean isInteriorOnRight = isShell ? !isCCW : isCCW;
        return new CoverageRing(pts, isInteriorOnRight);
    }

    public static boolean isKnown(List<CoverageRing> rings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isInteriorOnRight;

    private boolean[] isInvalid;

    private boolean[] isMatched;

    private CoverageRing(Coordinate[] pts, boolean isInteriorOnRight) {
        super(pts, null);
        this.isInteriorOnRight = isInteriorOnRight;
        isInvalid = new boolean[size() - 1];
        isMatched = new boolean[size() - 1];
    }

    public Envelope getEnvelope(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteriorOnRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markInvalid(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markMatched(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isKnown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInvalid(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInvalid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasInvalid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isKnown(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate findVertexPrev(int index, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate findVertexNext(int index, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int prev(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int next(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createInvalidLines(GeometryFactory geomFactory, List<LineString> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int findInvalidStart(int index) {
        while (!isInvalid(index)) {
            index = nextMarkIndex(index);
        }
        return index;
    }

    private int findInvalidEnd(int index) {
        index = nextMarkIndex(index);
        while (isInvalid(index)) {
            index = nextMarkIndex(index);
        }
        return index;
    }

    private int nextMarkIndex(int index) {
        if (index >= isInvalid.length - 1) {
            return 0;
        }
        return index + 1;
    }

    /**
     * Creates a line from a sequence of ring segments between startIndex and endIndex (inclusive).
     * If the endIndex < startIndex the sequence wraps around the ring endpoint.
     *
     * @param startIndex
     * @param endIndex
     * @param geomFactory
     * @return a line representing the section
     */
    private LineString createLine(int startIndex, int endIndex, GeometryFactory geomFactory) {
        Coordinate[] pts = endIndex < startIndex ? extractSectionWrap(startIndex, endIndex) : extractSection(startIndex, endIndex);
        return geomFactory.createLineString(pts);
    }

    private Coordinate[] extractSection(int startIndex, int endIndex) {
        int size = endIndex - startIndex + 1;
        Coordinate[] pts = new Coordinate[size];
        int ipts = 0;
        for (int i = startIndex; i <= endIndex; i++) {
            pts[ipts++] = getCoordinate(i).copy();
        }
        return pts;
    }

    private Coordinate[] extractSectionWrap(int startIndex, int endIndex) {
        int size = endIndex + (size() - startIndex);
        Coordinate[] pts = new Coordinate[size];
        int index = startIndex;
        for (int i = 0; i < size; i++) {
            pts[i] = getCoordinate(index).copy();
            index = nextMarkIndex(index);
        }
        return pts;
    }
}
