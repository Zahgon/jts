/*
 * Copyright (c) 2021 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.algorithm.hull;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.triangulate.tri.Tri;

/**
 * Tris which are used to form a concave hull.
 * If a Tri has an edge (or edges) with no adjacent tri
 * the tri is on the border of the triangulation.
 * The edge is a boundary edge.
 * The union of those edges
 * forms the (linear) boundary of the triangulation.
 * The triangulation area may be a Polygon or MultiPolygon, and may or may not contain holes.
 *
 * @author Martin Davis
 */
class HullTri extends Tri implements Comparable<HullTri> {

    private double size;

    private boolean isMarked = false;

    public HullTri(Coordinate p0, Coordinate p1, Coordinate p2) {
        super(p0, p1, p2);
        this.size = lengthOfLongestEdge();
    }

    public double getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSizeToBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSizeToLongestEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSizeToCircumradius() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMarked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMarked(boolean isMarked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRemoved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int boundaryIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int boundaryIndexCCW() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int boundaryIndexCW() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConnecting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int adjacent2VertexIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int isolatedVertexIndex(List<HullTri> triList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double lengthOfLongestEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double lengthOfBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(HullTri o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasBoundaryTouch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isBoundaryTouch(int index) {
        //-- If vertex is in a boundary edge it is not a touch
        if (isBoundary(index))
            return false;
        if (isBoundary(prev(index)))
            return false;
        //-- if vertex is not in interior it is on boundary
        return !isInteriorVertex(index);
    }

    public static HullTri findTri(List<HullTri> triList, Tri exceptTri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAllMarked(List<HullTri> triList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearMarks(List<HullTri> triList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void markConnected(HullTri triStart, Tri exceptTri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isConnected(List<HullTri> triList, HullTri removedTri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
