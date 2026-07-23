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
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.simplify.LinkedLine;

class Corner implements Comparable<Corner> {

    private LinkedLine edge;

    private int index;

    private int prev;

    private int next;

    private double area;

    public Corner(LinkedLine edge, int i, double area) {
        this.edge = edge;
        this.index = i;
        this.prev = edge.prev(i);
        this.next = edge.next(i);
        this.area = area;
    }

    public boolean isVertex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate prev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Corner o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope envelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertex(Coordinate v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBaseline(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Coordinate v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRemoved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString toLineString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate safeCoord(Coordinate p) {
        if (p == null)
            return new Coordinate(Double.NaN, Double.NaN);
        return p;
    }
}
