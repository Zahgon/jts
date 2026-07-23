/*
 * Copyright (c) 2021 Martin Davis.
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
import org.locationtech.jts.geom.Quadrant;

/**
 * Functions to compute topological information
 * about nodes (ring intersections) in polygonal geometry.
 *
 * @author mdavis
 */
public class PolygonNodeTopology {

    public static boolean isCrossing(Coordinate nodePt, Coordinate a0, Coordinate a1, Coordinate b0, Coordinate b1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInteriorSegment(Coordinate nodePt, Coordinate a0, Coordinate a1, Coordinate b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests if an edge p is between edges e0 and e1,
     * where the edges all originate at a common origin.
     * The "inside" of e0 and e1 is the arc which does not include the origin.
     * The edges are assumed to be distinct (non-collinear).
     *
     * @param origin the origin
     * @param p the destination point of edge p
     * @param e0 the destination point of edge e0
     * @param e1 the destination point of edge e1
     * @return true if p is between e0 and e1
     */
    private static boolean isBetween(Coordinate origin, Coordinate p, Coordinate e0, Coordinate e1) {
        boolean isGreater0 = isAngleGreater(origin, p, e0);
        if (!isGreater0)
            return false;
        boolean isGreater1 = isAngleGreater(origin, p, e1);
        return !isGreater1;
    }

    /**
     * Compares whether an edge p is between or outside the edges e0 and e1,
     * where the edges all originate at a common origin.
     * The "inside" of e0 and e1 is the arc which does not include
     * the positive X-axis at the origin.
     * If p is collinear with an edge 0 is returned.
     *
     * @param origin the origin
     * @param p the destination point of edge p
     * @param e0 the destination point of edge e0
     * @param e1 the destination point of edge e1
     * @return a negative integer, zero or positive integer as the vector P lies outside, collinear with, or inside the vectors E0 and E1
     */
    private static int compareBetween(Coordinate origin, Coordinate p, Coordinate e0, Coordinate e1) {
        int comp0 = compareAngle(origin, p, e0);
        if (comp0 == 0)
            return 0;
        int comp1 = compareAngle(origin, p, e1);
        if (comp1 == 0)
            return 0;
        if (comp0 > 0 && comp1 < 0)
            return 1;
        return -1;
    }

    /**
     * Tests if the angle with the origin of a vector P is greater than that of the
     * vector Q.
     *
     * @param origin the origin of the vectors
     * @param p the endpoint of the vector P
     * @param q the endpoint of the vector Q
     * @return true if vector P has angle greater than Q
     */
    private static boolean isAngleGreater(Coordinate origin, Coordinate p, Coordinate q) {
        int quadrantP = quadrant(origin, p);
        int quadrantQ = quadrant(origin, q);
        /**
         * If the vectors are in different quadrants,
         * that determines the ordering
         */
        if (quadrantP > quadrantQ)
            return true;
        if (quadrantP < quadrantQ)
            return false;
        //--- vectors are in the same quadrant
        // Check relative orientation of vectors
        // P > Q if it is CCW of Q
        int orient = Orientation.index(origin, q, p);
        return orient == Orientation.COUNTERCLOCKWISE;
    }

    public static int compareAngle(Coordinate origin, Coordinate p, Coordinate q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int quadrant(Coordinate origin, Coordinate p) {
        double dx = p.getX() - origin.getX();
        double dy = p.getY() - origin.getY();
        return Quadrant.quadrant(dx, dy);
    }
}
