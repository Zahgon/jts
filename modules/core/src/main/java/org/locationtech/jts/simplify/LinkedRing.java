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
package org.locationtech.jts.simplify;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;

class LinkedRing {

    private static final int NO_COORD_INDEX = -1;

    private final Coordinate[] coord;

    private int[] next = null;

    private int[] prev = null;

    private int size;

    public LinkedRing(Coordinate[] pts) {
        coord = pts;
        size = pts.length - 1;
        next = createNextLinks(size);
        prev = createPrevLinks(size);
    }

    private static int[] createNextLinks(int size) {
        int[] next = new int[size];
        for (int i = 0; i < size; i++) {
            next[i] = i + 1;
        }
        next[size - 1] = 0;
        return next;
    }

    private static int[] createPrevLinks(int size) {
        int[] prev = new int[size];
        for (int i = 0; i < size; i++) {
            prev[i] = i - 1;
        }
        prev[0] = size - 1;
        return prev;
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int next(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int prev(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate prevCoordinate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate nextCoordinate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCoordinate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
