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

import java.io.PrintStream;
import java.util.Iterator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.Location;

/**
 * @version 1.7
 */
public class Node extends GraphComponent {

    // only non-null if this node is precise
    protected Coordinate coord;

    protected EdgeEndStar edges;

    public Node(Coordinate coord, EdgeEndStar edges) {
        this.coord = coord;
        this.edges = edges;
        label = new Label(0, Location.NONE);
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeEndStar getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncidentEdgeInResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIsolated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void computeIM(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(EdgeEnd e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mergeLabel(Node n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mergeLabel(Label label2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabel(int argIndex, int onLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabelBoundary(int argIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int computeMergedLocation(Label label2, int eltIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
