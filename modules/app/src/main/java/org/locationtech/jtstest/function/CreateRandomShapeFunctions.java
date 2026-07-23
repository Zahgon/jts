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

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.shape.random.RandomPointsBuilder;
import org.locationtech.jts.shape.random.RandomPointsInGridBuilder;
import org.locationtech.jtstest.geomfunction.Metadata;

public class CreateRandomShapeFunctions {

    public static Geometry randomPointsInGrid(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomPointsInGridCircles(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomPointsInGridWithGutter(Geometry g, int nPts, @Metadata(title = "Gutter fraction") double gutterFraction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomPoints(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomPointsInPolygon(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomPointsInTriangle(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate randomPointInTriangle(Coordinate p0, Coordinate p1, Coordinate p2) {
        double s = Math.random();
        double t = Math.random();
        if (s + t > 1) {
            s = 1.0 - s;
            t = 1.0 - t;
        }
        double a = 1 - (s + t);
        double b = s;
        double c = t;
        double rpx = a * p0.x + b * p1.x + c * p2.x;
        double rpy = a * p0.y + b * p1.y + c * p2.y;
        return new Coordinate(rpx, rpy);
    }

    public static Geometry randomRadialPoints(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Create Halton points using bases 2 and 3")
    public static Geometry haltonPoints(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Create Halton points using bases 5 and 7")
    public static Geometry haltonPoints57(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Create Halton points using provided bases")
    public static Geometry haltonPointsWithBases(Geometry g, int nPts, @Metadata(title = "Base 1") int basei, @Metadata(title = "Base 2") int basej) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double haltonOrdinate(int index, int base) {
        double result = 0;
        double f = 1.0 / base;
        int i = index;
        while (i > 0) {
            result = result + f * (i % base);
            i = (int) Math.floor(i / (double) base);
            f = f / base;
        }
        return result;
    }

    static final double PHI2 = 1.32471795724474602596;

    @Metadata(description = "Create Roberts quasi-random points")
    public static Geometry robertsPoints(Geometry geom, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double quasirandom(double curr, double alpha) {
        double next = curr + alpha;
        if (next < 1)
            return next;
        return next - Math.floor(next);
    }

    public static Geometry randomSegments(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomSegmentsInGrid(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomSegmentsRectilinear(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomLineString(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry randomRectilinearWalk(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int randomQuadrant(int exclude) {
        while (true) {
            int quad = (int) (Math.random() * 4);
            if (quad > 3)
                quad = 3;
            if (quad != exclude)
                return quad;
        }
    }

    private static Coordinate randomPtInRectangleAround(Coordinate centre, double width, double height) {
        double x0 = centre.x + width * (Math.random() - 0.5);
        double y0 = centre.y + height * (Math.random() - 0.5);
        return new Coordinate(x0, y0);
    }
}
