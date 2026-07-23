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
package org.locationtech.jts.operation.polygonize;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.algorithm.locate.IndexedPointInAreaLocator;
import org.locationtech.jts.algorithm.locate.PointOnGeometryLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.impl.CoordinateArraySequence;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.planargraph.DirectedEdge;
import org.locationtech.jts.util.Assert;

/**
 * Represents a ring of {@link PolygonizeDirectedEdge}s which form
 * a ring of a polygon.  The ring may be either an outer shell or a hole.
 *
 * @version 1.7
 */
class EdgeRing {

    public static EdgeRing findEdgeRingContaining(EdgeRing testEr, List<EdgeRing> erList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<PolygonizeDirectedEdge> findDirEdgesInRing(PolygonizeDirectedEdge startDE) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GeometryFactory factory;

    private List<PolygonizeDirectedEdge> deList = new ArrayList<PolygonizeDirectedEdge>();

    // cache the following data for efficiency
    private LinearRing ring = null;

    private IndexedPointInAreaLocator locator;

    private Coordinate[] ringPts = null;

    private List<LinearRing> holes;

    private EdgeRing shell;

    private boolean isHole;

    private boolean isValid = false;

    private boolean isProcessed = false;

    private boolean isIncludedSet = false;

    private boolean isIncluded = false;

    public EdgeRing(GeometryFactory factory) {
        this.factory = factory;
    }

    public void build(PolygonizeDirectedEdge startDE) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a {@link DirectedEdge} which is known to form part of this ring.
     * @param de the {@link DirectedEdge} to add.
     */
    private void add(DirectedEdge de) {
        deList.add((PolygonizeDirectedEdge) de);
    }

    public List<PolygonizeDirectedEdge> getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeHole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHole(LinearRing hole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHole(EdgeRing holeER) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon getPolygon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludedSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncluded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncluded(boolean isIncluded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PointOnGeometryLocator getLocator() {
        if (locator == null) {
            locator = new IndexedPointInAreaLocator(getRing());
        }
        return locator;
    }

    public int locate(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests if an edgeRing is properly contained in this ring.
     * Relies on property that edgeRings never overlap (although they may
     * touch at single vertices).
     *
     * @param ring ring to test
     * @return true if ring is properly contained
     */
    private boolean contains(EdgeRing ring) {
        // the test envelope must be properly contained
        // (guards against testing rings against themselves)
        Envelope env = getEnvelope();
        Envelope testEnv = ring.getEnvelope();
        if (!env.containsProperly(testEnv))
            return false;
        return isPointInOrOut(ring);
    }

    private boolean isPointInOrOut(EdgeRing ring) {
        // in most cases only one or two points will be checked
        for (Coordinate pt : ring.getCoordinates()) {
            int loc = locate(pt);
            if (loc == Location.INTERIOR) {
                return true;
            }
            if (loc == Location.EXTERIOR) {
                return false;
            }
            // pt is on BOUNDARY, so keep checking for a determining location
        }
        return false;
    }

    /**
     * Computes the list of coordinates which are contained in this ring.
     * The coordinates are computed once only and cached.
     *
     * @return an array of the {@link Coordinate}s in this ring
     */
    private Coordinate[] getCoordinates() {
        if (ringPts == null) {
            CoordinateList coordList = new CoordinateList();
            for (PolygonizeDirectedEdge de : deList) {
                PolygonizeEdge edge = (PolygonizeEdge) de.getEdge();
                addEdge(edge.getLine().getCoordinates(), de.getEdgeDirection(), coordList);
            }
            ringPts = coordList.toCoordinateArray();
        }
        return ringPts;
    }

    public LineString getLineString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearRing getRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Envelope getEnvelope() {
        return getRing().getEnvelopeInternal();
    }

    private static void addEdge(Coordinate[] coords, boolean isForward, CoordinateList coordList) {
        if (isForward) {
            for (int i = 0; i < coords.length; i++) {
                coordList.add(coords[i], false);
            }
        } else {
            for (int i = coords.length - 1; i >= 0; i--) {
                coordList.add(coords[i], false);
            }
        }
    }

    public void setShell(EdgeRing shell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeRing getShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOuterHole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOuterShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeRing getOuterHole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateIncluded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProcessed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessed(boolean isProcessed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compares EdgeRings based on their envelope,
     * using the standard lexicographic ordering.
     * This ordering is sufficient to make edge ring sorting deterministic.
     *
     * @author mbdavis
     */
    static class EnvelopeComparator implements Comparator<EdgeRing> {

        public int compare(EdgeRing r0, EdgeRing r1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Compares EdgeRings based on the area of their envelopes.
     * Smaller envelopes sort before bigger ones.
     * This effectively sorts EdgeRings in order of containment.
     *
     * @author mdavis
     */
    static class EnvelopeAreaComparator implements Comparator<EdgeRing> {

        public int compare(EdgeRing r0, EdgeRing r1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
