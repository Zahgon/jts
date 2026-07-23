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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/**
 * A list of {@link Coordinate}s, which may
 * be set to prevent repeated coordinates from occurring in the list.
 *
 * @version 1.7
 */
public class CoordinateList extends ArrayList<Coordinate> {

    private static final long serialVersionUID = -1626110935756089896L;

    //With contributions from Markus Schaber [schabios@logi-track.com]
    //[Jon Aquino 2004-03-25]
    private final static Coordinate[] coordArrayType = new Coordinate[0];

    /**
     * Constructs a new list without any coordinates
     */
    public CoordinateList() {
    }

    /**
     * Constructs a new list from an array of Coordinates, allowing repeated points.
     * (I.e. this constructor produces a {@link CoordinateList} with exactly the same set of points
     * as the input array.)
     *
     * @param coord the initial coordinates
     */
    public CoordinateList(Coordinate[] coord) {
        ensureCapacity(coord.length);
        add(coord, true);
    }

    /**
     * Constructs a new list from an array of Coordinates,
     * allowing caller to specify if repeated points are to be removed.
     *
     * @param coord the array of coordinates to load into the list
     * @param allowRepeated if <code>false</code>, repeated points are removed
     */
    public CoordinateList(Coordinate[] coord, boolean allowRepeated) {
        ensureCapacity(coord.length);
        add(coord, allowRepeated);
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean add(Coordinate[] coord, boolean allowRepeated, int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean add(Coordinate[] coord, boolean allowRepeated, boolean direction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean add(Coordinate[] coord, boolean allowRepeated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean add(Object obj, boolean allowRepeated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Coordinate coord, boolean allowRepeated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(int i, Coordinate coord, boolean allowRepeated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addAll(Collection<? extends Coordinate> coll, boolean allowRepeated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] toCoordinateArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] toCoordinateArray(boolean isForward) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
