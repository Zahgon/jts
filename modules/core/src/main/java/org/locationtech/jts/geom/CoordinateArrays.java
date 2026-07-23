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

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Comparator;
import org.locationtech.jts.math.MathUtil;

/**
 * Useful utility functions for handling Coordinate arrays
 *
 * @version 1.7
 */
public class CoordinateArrays {

    private final static Coordinate[] coordArrayType = new Coordinate[0];

    private CoordinateArrays() {
    }

    public static int dimension(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int measures(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void enforceConsistency(Coordinate[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] enforceConsistency(Coordinate[] array, int dimension, int measures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRing(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate ptNotInList(Coordinate[] testPts, Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(Coordinate[] pts1, Coordinate[] pts2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A {@link Comparator} for {@link Coordinate} arrays
     * in the forward direction of their coordinates,
     * using lexicographic ordering.
     */
    public static class ForwardComparator implements Comparator {

        public int compare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static int increasingDirection(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines whether two {@link Coordinate} arrays of equal length
     * are equal in opposite directions.
     *
     * @param pts1
     * @param pts2
     * @return <code>true</code> if the two arrays are equal in opposite directions.
     */
    private static boolean isEqualReversed(Coordinate[] pts1, Coordinate[] pts2) {
        for (int i = 0; i < pts1.length; i++) {
            Coordinate p1 = pts1[i];
            Coordinate p2 = pts2[pts1.length - i - 1];
            if (p1.compareTo(p2) != 0)
                return false;
        }
        return true;
    }

    /**
     * A {@link Comparator} for {@link Coordinate} arrays
     * modulo their directionality.
     * E.g. if two coordinate arrays are identical but reversed
     * they will compare as equal under this ordering.
     * If the arrays are not equal, the ordering returned
     * is the ordering in the forward direction.
     */
    public static class BidirectionalComparator implements Comparator {

        public int compare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int OLDcompare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Coordinate[] copyDeep(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyDeep(Coordinate[] src, int srcStart, Coordinate[] dest, int destStart, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] toCoordinateArray(Collection coordList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasRepeatedPoints(Coordinate[] coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] atLeastNCoordinatesOrNothing(int n, Coordinate[] c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] removeRepeatedPoints(Coordinate[] coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasRepeatedOrInvalidPoints(Coordinate[] coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] removeRepeatedOrInvalidPoints(Coordinate[] coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] removeNull(Coordinate[] coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reverse(Coordinate[] coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean equals(Coordinate[] coord1, Coordinate[] coord2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean equals(Coordinate[] coord1, Coordinate[] coord2, Comparator coordinateComparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate minCoordinate(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void scroll(Coordinate[] coordinates, Coordinate firstCoordinate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void scroll(Coordinate[] coordinates, int indexOfFirstCoordinate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void scroll(Coordinate[] coordinates, int indexOfFirstCoordinate, boolean ensureRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int indexOf(Coordinate coordinate, Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] extract(Coordinate[] pts, int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Envelope envelope(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] intersection(Coordinate[] coordinates, Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
