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
import org.locationtech.jts.geom.Coordinate;

/**
 * Represents a point on an
 * edge which intersects with another edge.
 * <p>
 * The intersection may either be a single point, or a line segment
 * (in which case this point is the start of the line segment)
 * The intersection point must be precise.
 *
 * @version 1.7
 */
public class EdgeIntersection implements Comparable {

    /**
     * Point of intersection
     */
    public Coordinate coord;

    /**
     * Index of the containing line segment in the parent edge
     */
    public int segmentIndex;

    /**
     * Edge distance of this point along the containing line segment
     */
    public double dist;

    /**
     * EdgeIntersection.
     *
     * @param coord Point of intersection
     * @param segmentIndex Index of the containing line segment in the parent edge
     * @param dist Edge distance of this point along the containing line segment
     */
    public EdgeIntersection(Coordinate coord, int segmentIndex, double dist) {
        this.coord = new Coordinate(coord);
        this.segmentIndex = segmentIndex;
        this.dist = dist;
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSegmentIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compare(int segmentIndex, double dist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEndPoint(int maxSegmentIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
