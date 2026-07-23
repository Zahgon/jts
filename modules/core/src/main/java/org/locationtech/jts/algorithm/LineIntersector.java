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
package org.locationtech.jts.algorithm;

/**
 * @version 1.7
 */
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.util.Assert;

/**
 * A <code>LineIntersector</code> is an algorithm that can both test whether
 * two line segments intersect and compute the intersection point(s)
 * if they do.
 * <p>
 * There are three possible outcomes when determining whether two line segments intersect:
 * <ul>
 * <li>{@link #NO_INTERSECTION} - the segments do not intersect
 * <li>{@link #POINT_INTERSECTION} - the segments intersect in a single point
 * <li>{@link #COLLINEAR_INTERSECTION} - the segments are collinear and they intersect in a line segment
 * </ul>
 * For segments which intersect in a single point, the point may be either an endpoint
 * or in the interior of each segment.
 * If the point lies in the interior of both segments,
 * this is termed a <i>proper intersection</i>.
 * The method {@link #isProper()} test for this situation.
 * <p>
 * The intersection point(s) may be computed in a precise or non-precise manner.
 * Computing an intersection point precisely involves rounding it
 * via a supplied {@link PrecisionModel}.
 * <p>
 * LineIntersectors do not perform an initial envelope intersection test
 * to determine if the segments are disjoint.
 * This is because this class is likely to be used in a context where
 * envelope overlap is already known to occur (or be likely).
 *
 * @version 1.7
 */
public abstract class LineIntersector {

    /**
     * These are deprecated, due to ambiguous naming
     */
    public final static int DONT_INTERSECT = 0;

    public final static int DO_INTERSECT = 1;

    public final static int COLLINEAR = 2;

    /**
     * Indicates that line segments do not intersect
     */
    public final static int NO_INTERSECTION = 0;

    /**
     * Indicates that line segments intersect in a single point
     */
    public final static int POINT_INTERSECTION = 1;

    /**
     * Indicates that line segments intersect in a line segment
     */
    public final static int COLLINEAR_INTERSECTION = 2;

    public static double computeEdgeDistance(Coordinate p, Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double nonRobustComputeEdgeDistance(Coordinate p, Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int result;

    protected Coordinate[][] inputLines = new Coordinate[2][2];

    protected Coordinate[] intPt = new Coordinate[2];

    /**
     * The indexes of the endpoints of the intersection lines, in order along
     * the corresponding line
     */
    protected int[][] intLineIndex;

    protected boolean isProper;

    protected Coordinate pa;

    protected Coordinate pb;

    /**
     * If makePrecise is true, computed intersection coordinates will be made precise
     * using Coordinate#makePrecise
     */
    protected PrecisionModel precisionModel = null;

    //public int numIntersects = 0;
    public LineIntersector() {
        intPt[0] = new Coordinate();
        intPt[1] = new Coordinate();
        // alias the intersection points for ease of reference
        pa = intPt[0];
        pb = intPt[1];
        result = 0;
    }

    public void setMakePrecise(PrecisionModel precisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrecisionModel(PrecisionModel precisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getEndpoint(int segmentIndex, int ptIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute the intersection of a point p and the line p1-p2.
     * This function computes the boolean value of the hasIntersection test.
     * The actual value of the intersection (if there is one)
     * is equal to the value of <code>p</code>.
     */
    public abstract void computeIntersection(Coordinate p, Coordinate p1, Coordinate p2);

    protected boolean isCollinear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeIntersection(Coordinate p1, Coordinate p2, Coordinate p3, Coordinate p4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract int computeIntersect(Coordinate p1, Coordinate p2, Coordinate q1, Coordinate q2);

    /*
  public String toString() {
    String str = inputLines[0][0] + "-"
         + inputLines[0][1] + " "
         + inputLines[1][0] + "-"
         + inputLines[1][1] + " : "
               + getTopologySummary();
    return str;
  }
*/
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getTopologySummary() {
        StringBuilder catBuilder = new StringBuilder();
        if (isEndPoint())
            catBuilder.append(" endpoint");
        if (isProper)
            catBuilder.append(" proper");
        if (isCollinear())
            catBuilder.append(" collinear");
        return catBuilder.toString();
    }

    protected boolean isEndPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIntersectionNum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getIntersection(int intIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void computeIntLineIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIntersection(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteriorIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteriorIntersection(int inputLineIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getIntersectionAlongSegment(int segmentIndex, int intIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndexAlongSegment(int segmentIndex, int intIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void computeIntLineIndex(int segmentIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getEdgeDistance(int segmentIndex, int intIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
