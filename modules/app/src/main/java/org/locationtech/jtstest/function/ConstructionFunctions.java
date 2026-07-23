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
package org.locationtech.jtstest.function;

import org.locationtech.jts.algorithm.Angle;
import org.locationtech.jts.algorithm.MinimumBoundingCircle;
import org.locationtech.jts.algorithm.MinimumDiameter;
import org.locationtech.jts.algorithm.MinimumAreaRectangle;
import org.locationtech.jts.algorithm.construct.LargestEmptyCircle;
import org.locationtech.jts.algorithm.construct.MaximumInscribedCircle;
import org.locationtech.jts.algorithm.hull.ConcaveHull;
import org.locationtech.jts.densify.Densifier;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.OctagonalEnvelope;
import org.locationtech.jtstest.geomfunction.Metadata;

public class ConstructionFunctions {

    public static Geometry octagonalEnvelope(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry minimumDiameter(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double minimumDiameterLength(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry minimumDiameterRectangle(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry minimumAreaRectangle(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry minimumBoundingCircle(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double minimumBoundingCircleDiameterLen(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry maximumDiameter(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double maximumDiameterLength(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry boundary(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry convexHull(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry centroid(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry interiorPoint(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry densify(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //--------------------------------------------
    @Metadata(description = "Constructs the Maximum Inscribed Circle of a polygonal geometry")
    public static Geometry maximumInscribedCircle(Geometry g, @Metadata(title = "Distance tolerance") double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Constructs the center point of the Maximum Inscribed Circle of a polygonal geometry")
    public static Geometry maximumInscribedCircleCenter(Geometry g, @Metadata(title = "Distance tolerance") double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Constructs a radius line of the Maximum Inscribed Circle of a polygonal geometry")
    public static Geometry maximumInscribedCircleRadius(Geometry g, @Metadata(title = "Distance tolerance") double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Computes the radius of the Maximum Inscribed Circle of a polygonal geometry")
    public static double maximumInscribedCircleRadiusLen(Geometry g, @Metadata(title = "Distance tolerance") double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //--------------------------------------------
    @Metadata(description = "Constructs the Largest Empty Circle in a set of obstacles")
    public static Geometry largestEmptyCircle(Geometry obstacles, Geometry boundary, @Metadata(title = "Accuracy distance tolerance") double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Computes a radius line of the Largest Empty Circle in a set of obstacles")
    public static Geometry largestEmptyCircleCenter(Geometry obstacles, Geometry boundary, @Metadata(title = "Accuracy distance tolerance") double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Computes a radius line of the Largest Empty Circle in a set of obstacles")
    public static Geometry largestEmptyCircleRadius(Geometry obstacles, Geometry boundary, @Metadata(title = "Accuracy distance tolerance") double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //--------------------------------------------
    @Metadata(description = "Constructs an n-point circle from a 2-point line giving the radius")
    public static Geometry circleByRadiusLine(Geometry radiusLine, @Metadata(title = "Number of vertices") int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullByLen(Geometry geom, @Metadata(title = "Length") double maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullWithHolesByLen(Geometry geom, @Metadata(title = "Length") double maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullByLenRatio(Geometry geom, @Metadata(title = "Length Ratio") double maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry concaveHullWithHolesByLenRatio(Geometry geom, @Metadata(title = "Length Ratio") double maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double concaveHullLenGuess(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double concaveness(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
