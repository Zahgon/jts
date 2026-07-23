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

import java.util.Comparator;
import org.locationtech.jts.edgegraph.HalfEdge;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.io.WKTWriter;

class OverlayEdge extends HalfEdge {

    public static OverlayEdge createEdge(Coordinate[] pts, OverlayLabel lbl, boolean direction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OverlayEdge createEdgePair(Coordinate[] pts, OverlayLabel lbl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Comparator<OverlayEdge> nodeComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] pts;

    /**
     * <code>true</code> indicates direction is forward along segString
     * <code>false</code> is reverse direction
     * The label must be interpreted accordingly.
     */
    private boolean direction;

    private Coordinate dirPt;

    private OverlayLabel label;

    private boolean isInResultArea = false;

    private boolean isInResultLine = false;

    private boolean isVisited = false;

    /**
     * Link to next edge in the result ring.
     * The origin of the edge is the dest of this edge.
     */
    private OverlayEdge nextResultEdge;

    private OverlayEdgeRing edgeRing;

    private MaximalEdgeRing maxEdgeRing;

    private OverlayEdge nextResultMaxEdge;

    public OverlayEdge(Coordinate orig, Coordinate dirPt, boolean direction, OverlayLabel label, Coordinate[] pts) {
        super(orig);
        this.dirPt = dirPt;
        this.direction = direction;
        this.pts = pts;
        this.label = label;
    }

    public boolean isForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate directionPt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayLabel getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLocation(int index, int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinatesOriented() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCoordinates(CoordinateList coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdge symOE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdge oNextOE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInResultArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInResultAreaBoth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unmarkFromResultAreaBoth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markInResultArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markInResultAreaBoth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInResultLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markInResultLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInResultEither() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setNextResult(OverlayEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdge nextResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResultLinked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setNextResultMax(OverlayEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdge nextResultMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResultMaxLinked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVisited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void markVisited() {
        isVisited = true;
    }

    public void markVisitedBoth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEdgeRing(OverlayEdgeRing edgeRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayEdgeRing getEdgeRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MaximalEdgeRing getEdgeRingMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEdgeRingMax(MaximalEdgeRing maximalEdgeRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String resultSymbol() {
        if (isInResultArea)
            return " resA";
        if (isInResultLine)
            return " resL";
        return "";
    }
}
