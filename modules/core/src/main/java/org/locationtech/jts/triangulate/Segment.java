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
package org.locationtech.jts.triangulate;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.LineSegment;

/**
 * Models a constraint segment in a triangulation.
 * A constraint segment is an oriented straight line segment between a start point
 * and an end point.
 *
 * @author David Skea
 * @author Martin Davis
 */
public class Segment {

    private LineSegment ls;

    private Object data = null;

    /**
     * Creates a new instance for the given ordinates.
     */
    public Segment(double x1, double y1, double z1, double x2, double y2, double z2) {
        this(new Coordinate(x1, y1, z1), new Coordinate(x2, y2, z2));
    }

    /**
     * Creates a new instance for the given ordinates,  with associated external data.
     */
    public Segment(double x1, double y1, double z1, double x2, double y2, double z2, Object data) {
        this(new Coordinate(x1, y1, z1), new Coordinate(x2, y2, z2), data);
    }

    /**
     * Creates a new instance for the given points, with associated external data.
     *
     * @param p0 the start point
     * @param p1 the end point
     * @param data an external data object
     */
    public Segment(Coordinate p0, Coordinate p1, Object data) {
        ls = new LineSegment(p0, p1);
        this.data = data;
    }

    /**
     * Creates a new instance for the given points.
     *
     * @param p0 the start point
     * @param p1 the end point
     */
    public Segment(Coordinate p0, Coordinate p1) {
        ls = new LineSegment(p0, p1);
    }

    public Coordinate getStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getStartX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getStartY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getStartZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getEndX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getEndY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getEndZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineSegment getLineSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsTopo(Segment s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate intersection(Segment s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
