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

/**
 *   Defines a rectangular region of the 2D coordinate plane.
 *   It is often used to represent the bounding box of a {@link Geometry},
 *   e.g. the minimum and maximum x and y values of the {@link Coordinate}s.
 *   <p>
 *   Envelopes support infinite or half-infinite regions, by using the values of
 *   <code>Double.POSITIVE_INFINITY</code> and <code>Double.NEGATIVE_INFINITY</code>.
 *   Envelope objects may have a null value.
 *   <p>
 *   When Envelope objects are created or initialized,
 *   the supplies extent values are automatically sorted into the correct order.
 *
 * @version 1.7
 */
public class Envelope implements Comparable, Serializable {

    private static final long serialVersionUID = 5873921885273102420L;

    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean intersects(Coordinate p1, Coordinate p2, Coordinate q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean intersects(Coordinate p1, Coordinate p2, Coordinate q1, Coordinate q2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  the minimum x-coordinate
     */
    private double minx;

    /**
     *  the maximum x-coordinate
     */
    private double maxx;

    /**
     *  the minimum y-coordinate
     */
    private double miny;

    /**
     *  the maximum y-coordinate
     */
    private double maxy;

    /**
     *  Creates a null <code>Envelope</code>.
     */
    public Envelope() {
        init();
    }

    /**
     *   Creates an <code>Envelope</code> for a region defined by maximum and minimum values.
     *
     * @param  x1  the first x-value
     * @param  x2  the second x-value
     * @param  y1  the first y-value
     * @param  y2  the second y-value
     */
    public Envelope(double x1, double x2, double y1, double y2) {
        init(x1, x2, y1, y2);
    }

    /**
     *   Creates an <code>Envelope</code> for a region defined by two Coordinates.
     *
     * @param  p1  the first Coordinate
     * @param  p2  the second Coordinate
     */
    public Envelope(Coordinate p1, Coordinate p2) {
        init(p1.x, p2.x, p1.y, p2.y);
    }

    /**
     *   Creates an <code>Envelope</code> for a region defined by a single Coordinate.
     *
     * @param  p  the Coordinate
     */
    public Envelope(Coordinate p) {
        init(p.x, p.x, p.y, p.y);
    }

    /**
     *   Create an <code>Envelope</code> from an existing Envelope.
     *
     * @param  env  the Envelope to initialize from
     */
    public Envelope(Envelope env) {
        init(env);
    }

    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void init(double x1, double x2, double y1, double y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void init(Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void init(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void init(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setToNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDiameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMinX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaxX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMinY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaxY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double minExtent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double maxExtent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandToInclude(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandBy(double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandBy(double deltaX, double deltaY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandToInclude(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandToInclude(Envelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void translate(double transX, double transY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate centre() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope intersection(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Envelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Coordinate a, Coordinate b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean disjoint(Envelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlaps(Envelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlaps(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlaps(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Envelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsProperly(Envelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean covers(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean covers(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean covers(Envelope other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distance(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
