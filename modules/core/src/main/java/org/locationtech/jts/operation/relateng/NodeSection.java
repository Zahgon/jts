/*
 * Copyright (c) 2024 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.relateng;

import java.util.Comparator;
import org.locationtech.jts.algorithm.PolygonNodeTopology;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Dimension;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.WKTWriter;

/**
 * Represents a computed node along with the incident edges on either side of
 * it (if they exist).
 * This captures the information about a node in a geometry component
 * required to determine the component's contribution to the node topology.
 * A node in an area geometry always has edges on both sides of the node.
 * A node in a linear geometry may have one or other incident edge missing, if
 * the node occurs at an endpoint of the line.
 * The edges of an area node are assumed to be provided
 * with CW-shell orientation (as per JTS norm).
 * This must be enforced by the caller.
 *
 * @author Martin Davis
 */
class NodeSection implements Comparable<NodeSection> {

    /**
     * Compares sections by the angle the entering edge makes with the positive X axis.
     */
    public static class EdgeAngleComparator implements Comparator<NodeSection> {

        @Override
        public int compare(NodeSection ns1, NodeSection ns2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static boolean isAreaArea(NodeSection a, NodeSection b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isA;

    private int dim;

    private int id;

    private int ringId;

    private boolean isNodeAtVertex;

    private Coordinate nodePt;

    private Coordinate v0;

    private Coordinate v1;

    private Geometry poly;

    public NodeSection(boolean isA, int dimension, int id, int ringId, Geometry poly, boolean isNodeAtVertex, Coordinate v0, Coordinate nodePt, Coordinate v1) {
        this.isA = isA;
        this.dim = dimension;
        this.id = id;
        this.ringId = ringId;
        this.poly = poly;
        this.isNodeAtVertex = isNodeAtVertex;
        this.nodePt = nodePt;
        this.v0 = v0;
        this.v1 = v1;
    }

    public Coordinate getVertex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate nodePt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int dimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int ringId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getPolygonal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSameGeometry(NodeSection ns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSamePolygon(NodeSection ns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNodeAtVertex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isProper(NodeSection a, NodeSection b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String edgeRep(Coordinate p0, Coordinate p1) {
        if (p0 == null || p1 == null)
            return "null";
        return WKTWriter.toLineString(p0, p1);
    }

    @Override
    public int compareTo(NodeSection o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int compareWithNull(Coordinate v0, Coordinate v1) {
        if (v0 == null) {
            if (v1 == null)
                return 0;
            //-- null is lower than non-null
            return -1;
        }
        // v0 is non-null
        if (v1 == null)
            return 1;
        return v0.compareTo(v1);
    }
}
