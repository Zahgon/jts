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
package org.locationtech.jtsexample.geom;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Envelope;

/**
 * Demonstrates how to implement a CoordinateSequence for a new kind of
 * coordinate (an {@link ExtendedCoordinate} in this example). In this
 * implementation, Coordinates returned by #toArray and #get are live -- parties
 * that change them are actually changing the ExtendedCoordinateSequence's
 * underlying data.
 *
 * @version 1.7
 */
public class ExtendedCoordinateSequence implements CoordinateSequence {

    public static ExtendedCoordinate[] copy(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExtendedCoordinate[] copy(CoordinateSequence coordSeq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ExtendedCoordinate[] coordinates;

    /**
     * Copy constructor -- simply aliases the input array, for better performance.
     */
    public ExtendedCoordinateSequence(ExtendedCoordinate[] coordinates) {
        this.coordinates = coordinates;
    }

    /**
     * Constructor that makes a copy of an array of Coordinates.
     * Always makes a copy of the input array, since the actual class
     * of the Coordinates in the input array may be different from ExtendedCoordinate.
     */
    public ExtendedCoordinateSequence(Coordinate[] copyCoords) {
        coordinates = copy(copyCoords);
    }

    /**
     * Constructor that makes a copy of a CoordinateSequence.
     */
    public ExtendedCoordinateSequence(CoordinateSequence coordSeq) {
        coordinates = copy(coordSeq);
    }

    /**
     * Constructs a sequence of a given size, populated
     * with new {@link ExtendedCoordinate}s.
     *
     * @param size the size of the sequence to create
     */
    public ExtendedCoordinateSequence(int size) {
        coordinates = new ExtendedCoordinate[size];
        for (int i = 0; i < size; i++) {
            coordinates[i] = new ExtendedCoordinate();
        }
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMeasures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Coordinate createCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinateCopy(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void getCoordinate(int index, Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getX(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getOrdinate(int index, int ordinateIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrdinate(int index, int ordinateIndex, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExtendedCoordinateSequence copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] toCoordinateArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope expandEnvelope(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
