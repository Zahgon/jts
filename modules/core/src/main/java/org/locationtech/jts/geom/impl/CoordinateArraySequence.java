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
package org.locationtech.jts.geom.impl;

import java.io.Serializable;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Coordinates;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;

/**
 * A {@link CoordinateSequence} backed by an array of {@link Coordinate}s.
 * This is the implementation that {@link Geometry}s use by default.
 * Coordinates returned by #toArray and #getCoordinate are live --
 * modifications to them are actually changing the
 * CoordinateSequence's underlying data.
 * A dimension may be specified for the coordinates in the sequence,
 * which may be 2 or 3.
 * The actual coordinates will always have 3 ordinates,
 * but the dimension is useful as metadata in some situations.
 *
 * @version 1.7
 */
public class CoordinateArraySequence implements CoordinateSequence, Serializable {

    //With contributions from Markus Schaber [schabios@logi-track.com] 2004-03-26
    private static final long serialVersionUID = -915438501601840650L;

    /**
     * The actual dimension of the coordinates in the sequence.
     * Allowable values are 2, 3 or 4.
     */
    private int dimension = 3;

    /**
     * The number of measures of the coordinates in the sequence.
     * Allowable values are 0 or 1.
     */
    private int measures = 0;

    private Coordinate[] coordinates;

    /**
     * Constructs a sequence based on the given array
     * of {@link Coordinate}s (the
     * array is not copied).
     * The coordinate dimension defaults to 3.
     *
     * @param coordinates the coordinate array that will be referenced.
     */
    public CoordinateArraySequence(Coordinate[] coordinates) {
        this(coordinates, CoordinateArrays.dimension(coordinates), CoordinateArrays.measures(coordinates));
    }

    /**
     * Constructs a sequence based on the given array
     * of {@link Coordinate}s (the
     * array is not copied).
     *
     * @param coordinates the coordinate array that will be referenced.
     * @param dimension the dimension of the coordinates
     */
    public CoordinateArraySequence(Coordinate[] coordinates, int dimension) {
        this(coordinates, dimension, CoordinateArrays.measures(coordinates));
    }

    /**
     * Constructs a sequence based on the given array
     * of {@link Coordinate}s (the array is not copied).
     * <p>
     * It is your responsibility to ensure the array contains Coordinates of the
     * indicated dimension and measures (See
     * {@link CoordinateArrays#enforceConsistency(Coordinate[])} ).</p>
     *
     * @param coordinates the coordinate array that will be referenced.
     * @param dimension the dimension of the coordinates
     */
    public CoordinateArraySequence(Coordinate[] coordinates, int dimension, int measures) {
        this.dimension = dimension;
        this.measures = measures;
        if (coordinates == null) {
            this.coordinates = new Coordinate[0];
        } else {
            this.coordinates = coordinates;
        }
    }

    /**
     * Constructs a sequence of a given size, populated
     * with new {@link Coordinate}s.
     *
     * @param size the size of the sequence to create
     */
    public CoordinateArraySequence(int size) {
        coordinates = new Coordinate[size];
        for (int i = 0; i < size; i++) {
            coordinates[i] = new Coordinate();
        }
    }

    /**
     * Constructs a sequence of a given size, populated
     * with new {@link Coordinate}s.
     *
     * @param size the size of the sequence to create
     * @param dimension the dimension of the coordinates
     */
    public CoordinateArraySequence(int size, int dimension) {
        coordinates = new Coordinate[size];
        this.dimension = dimension;
        for (int i = 0; i < size; i++) {
            coordinates[i] = Coordinates.create(dimension);
        }
    }

    /**
     * Constructs a sequence of a given size, populated
     * with new {@link Coordinate}s.
     *
     * @param size the size of the sequence to create
     * @param dimension the dimension of the coordinates
     */
    public CoordinateArraySequence(int size, int dimension, int measures) {
        coordinates = new Coordinate[size];
        this.dimension = dimension;
        this.measures = measures;
        for (int i = 0; i < size; i++) {
            coordinates[i] = createCoordinate();
        }
    }

    /**
     * Creates a new sequence based on a deep copy of the given {@link CoordinateSequence}.
     * The coordinate dimension is set to equal the dimension of the input.
     *
     * @param coordSeq the coordinate sequence that will be copied.
     */
    public CoordinateArraySequence(CoordinateSequence coordSeq) {
        // NOTE: this will make a sequence of the default dimension
        if (coordSeq == null) {
            coordinates = new Coordinate[0];
            return;
        }
        dimension = coordSeq.getDimension();
        measures = coordSeq.getMeasures();
        coordinates = new Coordinate[coordSeq.size()];
        for (int i = 0; i < coordinates.length; i++) {
            coordinates[i] = coordSeq.getCoordinateCopy(i);
        }
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMeasures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinateCopy(int i) {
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

    public double getZ(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getM(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getOrdinate(int index, int ordinateIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateArraySequence copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrdinate(int index, int ordinateIndex, double value) {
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
