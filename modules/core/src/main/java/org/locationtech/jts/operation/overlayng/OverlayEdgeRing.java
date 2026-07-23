/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.overlayng;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.algorithm.locate.IndexedPointInAreaLocator;
import org.locationtech.jts.algorithm.locate.PointOnGeometryLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.TopologyException;

class OverlayEdgeRing {

    private OverlayEdge startEdge;

    private LinearRing ring;

    private boolean isHole;

    private Coordinate[] ringPts;

    private IndexedPointInAreaLocator locator;

    private OverlayEdgeRing shell;

    // a list of EdgeRings which are holes in this EdgeRing
    private List<OverlayEdgeRing> holes = new ArrayList<OverlayEdgeRing>();

    public OverlayEdgeRing(OverlayEdge start, GeometryFactory geometryFactory) {
        startEdge = start;
        ringPts = computeRingPts(start);
        computeRing(ringPts, geometryFactory);
    }

    public LinearRing getRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Envelope getEnvelope() {
        return ring.getEnvelopeInternal();
    }

    public boolean isHole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShell(OverlayEdgeRing shell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdgeRing getShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHole(OverlayEdgeRing ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] computeRingPts(OverlayEdge start) {
        OverlayEdge edge = start;
        CoordinateList pts = new CoordinateList();
        do {
            if (edge.getEdgeRing() == this)
                throw new TopologyException("Edge visited twice during ring-building at " + edge.getCoordinate(), edge.getCoordinate());
            //edges.add(de);
            //Debug.println(de);
            //Debug.println(de.getEdge());
            // only valid for polygonal output
            //Assert.isTrue(edge.getLabel().isBoundaryEither());
            edge.addCoordinates(pts);
            edge.setEdgeRing(this);
            if (edge.nextResult() == null)
                throw new TopologyException("Found null edge in ring", edge.dest());
            edge = edge.nextResult();
        } while (edge != start);
        pts.closeRing();
        return pts.toCoordinateArray();
    }

    private void computeRing(Coordinate[] ringPts, GeometryFactory geometryFactory) {
        // don't compute more than once
        if (ring != null)
            return;
        ring = geometryFactory.createLinearRing(ringPts);
        isHole = Orientation.isCCW(ring.getCoordinates());
    }

    /**
     * Computes the list of coordinates which are contained in this ring.
     * The coordinates are computed once only and cached.
     *
     * @return an array of the {@link Coordinate}s in this ring
     */
    private Coordinate[] getCoordinates() {
        return ringPts;
    }

    public OverlayEdgeRing findEdgeRingContaining(List<OverlayEdgeRing> erList) {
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
    private boolean contains(OverlayEdgeRing ring) {
        // the test envelope must be properly contained
        // (guards against testing rings against themselves)
        Envelope env = getEnvelope();
        Envelope testEnv = ring.getEnvelope();
        if (!env.containsProperly(testEnv))
            return false;
        return isPointInOrOut(ring);
    }

    private boolean isPointInOrOut(OverlayEdgeRing ring) {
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

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon toPolygon(GeometryFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdge getEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
