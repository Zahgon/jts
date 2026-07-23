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
package org.locationtech.jts.geomgraph;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.algorithm.PointLocation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.util.Assert;

/**
 * @version 1.7
 */
public abstract class EdgeRing {

    // the directed edge which starts the list of edges for this EdgeRing
    protected DirectedEdge startDe;

    private int maxNodeDegree = -1;

    // the DirectedEdges making up this EdgeRing
    private List edges = new ArrayList();

    private List pts = new ArrayList();

    // label stores the locations of each geometry on the face surrounded by this ring
    private Label label = new Label(Location.NONE);

    // the ring created for this EdgeRing
    private LinearRing ring;

    private boolean isHole;

    // if non-null, the ring is a hole and this EdgeRing is its containing shell
    private EdgeRing shell;

    // a list of EdgeRings which are holes in this EdgeRing
    private ArrayList holes = new ArrayList();

    protected GeometryFactory geometryFactory;

    public EdgeRing(DirectedEdge start, GeometryFactory geometryFactory) {
        this.geometryFactory = geometryFactory;
        computePoints(start);
        computeRing();
    }

    public boolean isIsolated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearRing getLinearRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Label getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeRing getShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShell(EdgeRing shell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHole(EdgeRing ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon toPolygon(GeometryFactory geometryFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract public DirectedEdge getNext(DirectedEdge de);

    abstract public void setEdgeRing(DirectedEdge de, EdgeRing er);

    public List getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void computePoints(DirectedEdge start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxNodeDegree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void computeMaxNodeDegree() {
        maxNodeDegree = 0;
        DirectedEdge de = startDe;
        do {
            Node node = de.getNode();
            int degree = ((DirectedEdgeStar) node.getEdges()).getOutgoingDegree(this);
            if (degree > maxNodeDegree)
                maxNodeDegree = degree;
            de = getNext(de);
        } while (de != startDe);
        maxNodeDegree *= 2;
    }

    public void setInResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void mergeLabel(Label deLabel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void mergeLabel(Label deLabel, int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addPoints(Edge edge, boolean isForward, boolean isFirstEdge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsPoint(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
