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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

/**
 * Computes the minimum diameter of a {@link Geometry}.
 * The minimum diameter is defined to be the
 * width of the smallest band that contains the geometry,
 * where a band is a strip of the plane defined by two parallel lines.
 * This can be thought of as the smallest hole that the geometry can be
 * moved through, with a single rotation.
 * <p>
 * The first step in the algorithm is computing the convex hull of the Geometry.
 * If the input Geometry is known to be convex, a hint can be supplied to
 * avoid this computation.
 * <p>
 * This class can also be used to compute:
 * <ul>
 * <li>a line segment representing the minimum diameter
 * <li>the <b>supporting line segment</b> of the minimum diameter
 * <li>the <b>minimum-width rectangle</b> of the input geometry.
 * The rectangle has width equal to the minimum diameter, and has one side
 * parallel to the supporting segment.
 * In degenerate cases the rectangle may be a LineString or a Point.
 * (Note that this may not be the enclosing rectangle with minimum area;
 * use {@link MinimumAreaRectangle} to compute this.)
 * </ul>
 *
 * @see ConvexHull
 * @see MinimumAreaRectangle
 *
 * @version 1.7
 */
public class MinimumDiameter {

    public static Geometry getMinimumRectangle(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getMinimumDiameter(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Geometry inputGeom;

    private final boolean isConvex;

    private Coordinate[] convexHullPts = null;

    private LineSegment minBaseSeg = new LineSegment();

    private Coordinate minWidthPt = null;

    private int minPtIndex;

    private double minWidth = 0.0;

    /**
     * Compute a minimum diameter for a given {@link Geometry}.
     *
     * @param inputGeom a Geometry
     */
    public MinimumDiameter(Geometry inputGeom) {
        this(inputGeom, false);
    }

    /**
     * Compute a minimum diameter for a giver {@link Geometry},
     * with a hint if
     * the Geometry is convex
     * (e.g. a convex Polygon or LinearRing,
     * or a two-point LineString, or a Point).
     *
     * @param inputGeom a Geometry which is convex
     * @param isConvex <code>true</code> if the input geometry is convex
     */
    public MinimumDiameter(Geometry inputGeom, boolean isConvex) {
        this.inputGeom = inputGeom;
        this.isConvex = isConvex;
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getWidthCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString getSupportingSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString getDiameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void computeMinimumDiameter() {
        // check if computation is cached
        if (minWidthPt != null)
            return;
        if (isConvex)
            computeWidthConvex(inputGeom);
        else {
            Geometry convexGeom = (new ConvexHull(inputGeom)).getConvexHull();
            computeWidthConvex(convexGeom);
        }
    }

    private void computeWidthConvex(Geometry convexGeom) {
        //System.out.println("Input = " + geom);
        if (convexGeom instanceof Polygon)
            convexHullPts = ((Polygon) convexGeom).getExteriorRing().getCoordinates();
        else
            convexHullPts = convexGeom.getCoordinates();
        // special cases for lines or points or degenerate rings
        if (convexHullPts.length == 0) {
            minWidth = 0.0;
            minWidthPt = null;
            minBaseSeg = null;
        } else if (convexHullPts.length == 1) {
            minWidth = 0.0;
            minWidthPt = convexHullPts[0];
            minBaseSeg.p0 = convexHullPts[0];
            minBaseSeg.p1 = convexHullPts[0];
        } else if (convexHullPts.length == 2 || convexHullPts.length == 3) {
            minWidth = 0.0;
            minWidthPt = convexHullPts[0];
            minBaseSeg.p0 = convexHullPts[0];
            minBaseSeg.p1 = convexHullPts[1];
        } else
            computeConvexRingMinDiameter(convexHullPts);
    }

    /**
     * Compute the width information for a ring of {@link Coordinate}s.
     * Leaves the width information in the instance variables.
     *
     * @param pts
     */
    private void computeConvexRingMinDiameter(Coordinate[] pts) {
        // for each segment in the ring
        minWidth = Double.MAX_VALUE;
        int currMaxIndex = 1;
        LineSegment seg = new LineSegment();
        // for each segment, find a vertex at max distance, and pick the minimum
        for (int i = 0; i < pts.length - 1; i++) {
            seg.p0 = pts[i];
            seg.p1 = pts[i + 1];
            currMaxIndex = findMaxPerpDistance(pts, seg, currMaxIndex);
        }
    }

    private int findMaxPerpDistance(Coordinate[] pts, LineSegment seg, int startIndex) {
        double maxPerpDistance = seg.distancePerpendicular(pts[startIndex]);
        double nextPerpDistance = maxPerpDistance;
        int maxIndex = startIndex;
        int nextIndex = maxIndex;
        while (nextPerpDistance >= maxPerpDistance) {
            maxPerpDistance = nextPerpDistance;
            maxIndex = nextIndex;
            nextIndex = nextIndex(pts, maxIndex);
            if (nextIndex == startIndex)
                break;
            nextPerpDistance = seg.distancePerpendicular(pts[nextIndex]);
        }
        // found maximum width for this segment - update global min dist if appropriate
        if (maxPerpDistance < minWidth) {
            minPtIndex = maxIndex;
            minWidth = maxPerpDistance;
            minWidthPt = pts[minPtIndex];
            minBaseSeg = new LineSegment(seg);
            //      System.out.println(minBaseSeg);
            //      System.out.println(minWidth);
        }
        return maxIndex;
    }

    private static int nextIndex(Coordinate[] pts, int index) {
        index++;
        if (index >= pts.length)
            index = 0;
        return index;
    }

    public Geometry getMinimumRectangle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a line of maximum extent from the provided vertices
     * @param pts the vertices
     * @param factory the geometry factory
     * @return the line of maximum extent
     */
    private static LineString computeMaximumLine(Coordinate[] pts, GeometryFactory factory) {
        //-- find max and min pts for X and Y
        Coordinate ptMinX = null;
        Coordinate ptMaxX = null;
        Coordinate ptMinY = null;
        Coordinate ptMaxY = null;
        for (Coordinate p : pts) {
            if (ptMinX == null || p.getX() < ptMinX.getX())
                ptMinX = p;
            if (ptMaxX == null || p.getX() > ptMaxX.getX())
                ptMaxX = p;
            if (ptMinY == null || p.getY() < ptMinY.getY())
                ptMinY = p;
            if (ptMaxY == null || p.getY() > ptMaxY.getY())
                ptMaxY = p;
        }
        Coordinate p0 = ptMinX;
        Coordinate p1 = ptMaxX;
        //-- line is vertical - use Y pts
        if (p0.getX() == p1.getX()) {
            p0 = ptMinY;
            p1 = ptMaxY;
        }
        return factory.createLineString(new Coordinate[] { p0.copy(), p1.copy() });
    }

    private static double computeC(double a, double b, Coordinate p) {
        return a * p.y - b * p.x;
    }

    private static LineSegment computeSegmentForLine(double a, double b, double c) {
        Coordinate p0;
        Coordinate p1;
        /*
    * Line eqn is ax + by = c
    * Slope is a/b.
    * If slope is steep, use y values as the inputs
    */
        if (Math.abs(b) > Math.abs(a)) {
            p0 = new Coordinate(0.0, c / b);
            p1 = new Coordinate(1.0, c / b - a / b);
        } else {
            p0 = new Coordinate(c / a, 0.0);
            p1 = new Coordinate(c / a - b / a, 1.0);
        }
        return new LineSegment(p0, p1);
    }
}
