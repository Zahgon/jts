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

import org.locationtech.jts.io.OrdinateFormat;

/**
 * Utility functions for manipulating {@link CoordinateSequence}s
 *
 * @version 1.7
 */
public class CoordinateSequences {

    public static void reverse(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void swap(CoordinateSequence seq, int i, int j) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copy(CoordinateSequence src, int srcPos, CoordinateSequence dest, int destPos, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyCoord(CoordinateSequence src, int srcPos, CoordinateSequence dest, int destPos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRing(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoordinateSequence ensureValidRing(CoordinateSequenceFactory fact, CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static CoordinateSequence createClosedRing(CoordinateSequenceFactory fact, CoordinateSequence seq, int size) {
        CoordinateSequence newseq = fact.create(size, seq.getDimension());
        int n = seq.size();
        copy(seq, 0, newseq, 0, n);
        // fill remaining coordinates with start point
        for (int i = n; i < size; i++) copy(seq, 0, newseq, i, 1);
        return newseq;
    }

    public static CoordinateSequence extend(CoordinateSequenceFactory fact, CoordinateSequence seq, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEqual(CoordinateSequence cs1, CoordinateSequence cs2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(CoordinateSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate minCoordinate(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int minCoordinateIndex(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int minCoordinateIndex(CoordinateSequence seq, int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void scroll(CoordinateSequence seq, Coordinate firstCoordinate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void scroll(CoordinateSequence seq, int indexOfFirstCoordinate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void scroll(CoordinateSequence seq, int indexOfFirstCoordinate, boolean ensureRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int indexOf(Coordinate coordinate, CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
