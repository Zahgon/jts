/*
 * Copyright (c) 2023 Martin Davis.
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
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;

class Rectangle {

    public static Polygon createFromSidePts(Coordinate baseRightPt, Coordinate baseLeftPt, Coordinate oppositePt, Coordinate leftSidePt, Coordinate rightSidePt, GeometryFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the constant C in the standard line equation Ax + By = C
     * from A and B and a point on the line.
     *
     * @param a the X coefficient
     * @param b the Y coefficient
     * @param p a point on the line
     * @return the constant C
     */
    private static double computeLineEquationC(double a, double b, Coordinate p) {
        return a * p.y - b * p.x;
    }

    private static LineSegment createLineForStandardEquation(double a, double b, double c) {
        Coordinate p0;
        Coordinate p1;
        /*
    * Line equation is ax + by = c
    * Slope m = -a/b.
    * Y-intercept = c/b
    * X-intercept = c/a
    * 
    * If slope is low, use constant X values; if high use Y values.
    * This handles lines that are vertical (b = 0, m = Inf ) 
    * and horizontal (a = 0, m = 0).
    */
        if (Math.abs(b) > Math.abs(a)) {
            //-- abs(m) < 1
            p0 = new Coordinate(0.0, c / b);
            p1 = new Coordinate(1.0, c / b - a / b);
        } else {
            //-- abs(m) >= 1
            p0 = new Coordinate(c / a, 0.0);
            p1 = new Coordinate(c / a - b / a, 1.0);
        }
        return new LineSegment(p0, p1);
    }
}
