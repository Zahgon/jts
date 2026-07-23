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
package org.locationtech.jts.geom;

import java.io.Serializable;
import org.locationtech.jts.algorithm.Distance;
import org.locationtech.jts.algorithm.Intersection;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.io.WKTConstants;

/**
 *  Represents a line segment defined by two {@link Coordinate}s.
 *  Provides methods to compute various geometric properties
 *  and relationships of line segments.
 *  <p>
 *  This class is designed to be easily mutable (to the extent of
 *  having its contained points public).
 *  This supports a common pattern of reusing a single LineSegment
 *  object as a way of computing segment properties on the
 *  segments defined by arrays or lists of {@link Coordinate}s.
 *
 * @version 1.7
 */
public class LineSegment implements Comparable, Serializable {

    private static final long serialVersionUID = 3252005833466256227L;

    public Coordinate p0, p1;

    public LineSegment(Coordinate p0, Coordinate p1) {
        this.p0 = p0;
        this.p1 = p1;
    }

    public LineSegment(double x0, double y0, double x1, double y1) {
        this(new Coordinate(x0, y0), new Coordinate(x1, y1));
    }

    public LineSegment(LineSegment ls) {
        this(ls.p0, ls.p1);
    }

    public LineSegment() {
        this(new Coordinate(), new Coordinate());
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCoordinates(LineSegment ls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCoordinates(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double minX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double maxX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double minY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double maxY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHorizontal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertical() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int orientationIndex(LineSegment seg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int orientationIndex(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double angle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate midPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate midPoint(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distance(LineSegment ls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distance(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distancePerpendicular(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distancePerpendicularOriented(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate pointAlong(double segmentLengthFraction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate pointAlongOffset(double segmentLengthFraction, double offsetDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double projectionFactor(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double segmentFraction(Coordinate inputPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate project(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate project(Coordinate p, double projectionFactor) {
        Coordinate coord = p.copy();
        coord.x = p0.x + projectionFactor * (p1.x - p0.x);
        coord.y = p0.y + projectionFactor * (p1.y - p0.y);
        return coord;
    }

    public LineSegment project(LineSegment seg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineSegment offset(double offsetDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate reflect(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate closestPoint(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] closestPoints(LineSegment line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate intersection(LineSegment line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate lineIntersection(LineSegment line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString toGeometry(GeometryFactory geomFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int OLDhashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsTopo(LineSegment other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
