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
package org.locationtech.jts.linearref;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;

/**
 * Represents a location along a {@link LineString} or {@link MultiLineString}.
 * The referenced geometry is not maintained within
 * this location, but must be provided for operations which require it.
 * Various methods are provided to manipulate the location value
 * and query the geometry it references.
 */
public class LinearLocation implements Comparable {

    public static LinearLocation getEndLocation(Geometry linear) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate pointAlongSegmentByFraction(Coordinate p0, Coordinate p1, double frac) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int componentIndex = 0;

    private int segmentIndex = 0;

    private double segmentFraction = 0.0;

    /**
     * Creates a location referring to the start of a linear geometry
     */
    public LinearLocation() {
    }

    public LinearLocation(int segmentIndex, double segmentFraction) {
        this(0, segmentIndex, segmentFraction);
    }

    public LinearLocation(int componentIndex, int segmentIndex, double segmentFraction) {
        this.componentIndex = componentIndex;
        this.segmentIndex = segmentIndex;
        this.segmentFraction = segmentFraction;
        normalize();
    }

    private LinearLocation(int componentIndex, int segmentIndex, double segmentFraction, boolean doNormalize) {
        this.componentIndex = componentIndex;
        this.segmentIndex = segmentIndex;
        this.segmentFraction = segmentFraction;
        if (doNormalize)
            normalize();
    }

    /**
     * Creates a new location equal to a given one.
     *
     * @param loc a LinearLocation
     */
    public LinearLocation(LinearLocation loc) {
        this.componentIndex = loc.componentIndex;
        this.segmentIndex = loc.segmentIndex;
        this.segmentFraction = loc.segmentFraction;
    }

    /**
     * Ensures the individual values are locally valid.
     * Does <b>not</b> ensure that the indexes are valid for
     * a particular linear geometry.
     *
     * @see clamp
     */
    private void normalize() {
        if (segmentFraction < 0.0) {
            segmentFraction = 0.0;
        }
        if (segmentFraction > 1.0) {
            segmentFraction = 1.0;
        }
        if (componentIndex < 0) {
            componentIndex = 0;
            segmentIndex = 0;
            segmentFraction = 0.0;
        }
        if (segmentIndex < 0) {
            segmentIndex = 0;
            segmentFraction = 0.0;
        }
        if (segmentFraction == 1.0) {
            segmentFraction = 0.0;
            segmentIndex += 1;
        }
    }

    public void clamp(Geometry linear) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void snapToVertex(Geometry linearGeom, double minDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getSegmentLength(Geometry linearGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setToEnd(Geometry linear) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getComponentIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSegmentIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getSegmentFraction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(Geometry linearGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineSegment getSegment(Geometry linearGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(Geometry linearGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareLocationValues(int componentIndex1, int segmentIndex1, double segmentFraction1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compareLocationValues(int componentIndex0, int segmentIndex0, double segmentFraction0, int componentIndex1, int segmentIndex1, double segmentFraction1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnSameSegment(LinearLocation loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEndpoint(Geometry linearGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation toLowest(Geometry linearGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the count of the number of line segments
     * in a {@link LineString}.  This is one less than the
     * number of coordinates.
     *
     * @param line a LineString
     * @return the number of segments
     */
    private static int numSegments(LineString line) {
        int npts = line.getNumPoints();
        if (npts <= 1)
            return 0;
        return npts - 1;
    }
}
