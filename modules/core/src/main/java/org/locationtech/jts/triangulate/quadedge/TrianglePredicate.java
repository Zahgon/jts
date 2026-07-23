/*
 * Copyright (c) 2016 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.triangulate.quadedge;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.geom.impl.CoordinateArraySequence;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.math.DD;

/**
 * Algorithms for computing values and predicates
 * associated with triangles.
 * For some algorithms extended-precision
 * implementations are provided, which are more robust
 * (i.e. they produce correct answers in more cases).
 * Also, some more robust formulations of
 * some algorithms are provided, which utilize
 * normalization to the origin.
 *
 * @author Martin Davis
 */
public class TrianglePredicate {

    public static boolean isInCircleNonRobust(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInCircleNormalized(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes twice the area of the oriented triangle (a, b, c), i.e., the area is positive if the
     * triangle is oriented counterclockwise.
     *
     * @param a a vertex of the triangle
     * @param b a vertex of the triangle
     * @param c a vertex of the triangle
     */
    private static double triArea(Coordinate a, Coordinate b, Coordinate c) {
        return (b.x - a.x) * (c.y - a.y) - (b.y - a.y) * (c.x - a.x);
    }

    public static boolean isInCircleRobust(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInCircleDDSlow(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DD triAreaDDSlow(DD ax, DD ay, DD bx, DD by, DD cx, DD cy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInCircleDDFast(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DD triAreaDDFast(Coordinate a, Coordinate b, Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInCircleDDNormalized(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInCircleCC(Coordinate a, Coordinate b, Coordinate c, Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    /**
     * Checks if the computed value for isInCircle is correct, using
     * double-double precision arithmetic.
     *
     * @param a a vertex of the triangle
     * @param b a vertex of the triangle
     * @param c a vertex of the triangle
     * @param p the point to test
     */
    /*
  private static void checkRobustInCircle(Coordinate a, Coordinate b, Coordinate c,
      Coordinate p) 
  {
    boolean nonRobustInCircle = isInCircleNonRobust(a, b, c, p);
    boolean isInCircleDD = TrianglePredicate.isInCircleDDSlow(a, b, c, p);
    boolean isInCircleCC = TrianglePredicate.isInCircleCC(a, b, c, p);
  
    Coordinate circumCentre = Triangle.circumcentre(a, b, c);
    System.out.println("p radius diff a = "
        + Math.abs(p.distance(circumCentre) - a.distance(circumCentre))
        / a.distance(circumCentre));
  
    if (nonRobustInCircle != isInCircleDD || nonRobustInCircle != isInCircleCC) {
      System.out.println("inCircle robustness failure (double result = "
          + nonRobustInCircle 
          + ", DD result = " + isInCircleDD
          + ", CC result = " + isInCircleCC + ")");
      System.out.println(WKTWriter.toLineString(new CoordinateArraySequence(
          new Coordinate[] { a, b, c, p })));
      System.out.println("Circumcentre = " + WKTWriter.toPoint(circumCentre)
          + " radius = " + a.distance(circumCentre));
      System.out.println("p radius diff a = "
          + Math.abs(p.distance(circumCentre)/a.distance(circumCentre) - 1));
      System.out.println("p radius diff b = "
          + Math.abs(p.distance(circumCentre)/b.distance(circumCentre) - 1));
      System.out.println("p radius diff c = "
          + Math.abs(p.distance(circumCentre)/c.distance(circumCentre) - 1));
      System.out.println();
    }
  }
*/
}
