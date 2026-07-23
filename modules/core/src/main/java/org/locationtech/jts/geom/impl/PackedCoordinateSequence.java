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

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.Arrays;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequences;
import org.locationtech.jts.geom.CoordinateXY;
import org.locationtech.jts.geom.CoordinateXYM;
import org.locationtech.jts.geom.CoordinateXYZM;
import org.locationtech.jts.geom.Envelope;

/**
 * A {@link CoordinateSequence} implementation based on a packed arrays.
 * In this implementation, {@link Coordinate}s returned by #toArray and #get are copies
 * of the internal values.
 * To change the actual values, use the provided setters.
 * <p>
 * For efficiency, created Coordinate arrays
 * are cached using a soft reference.
 * The cache is cleared each time the coordinate sequence contents are
 * modified through a setter method.
 *
 * @version 1.7
 */
public abstract class PackedCoordinateSequence implements CoordinateSequence, Serializable {

    private static final long serialVersionUID = -3151899011275603L;

    /**
     * The dimensions of the coordinates held in the packed array
     */
    protected int dimension;

    /**
     * The number of measures of the coordinates held in the packed array.
     */
    protected int measures;

    /**
     * Creates an instance of this class
     * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
     * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
     */
    protected PackedCoordinateSequence(int dimension, int measures) {
        if (dimension - measures < 2) {
            throw new IllegalArgumentException("Must have at least 2 spatial dimensions");
        }
        this.dimension = dimension;
        this.measures = measures;
    }

    /**
     * A soft reference to the Coordinate[] representation of this sequence.
     * Makes repeated coordinate array accesses more efficient.
     */
    protected transient SoftReference<Coordinate[]> coordRef;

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

    public void getCoordinate(int i, Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] toCoordinateArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] getCachedCoords() {
        if (coordRef != null) {
            Coordinate[] coords = (Coordinate[]) coordRef.get();
            if (coords != null) {
                return coords;
            } else {
                // System.out.print("-");
                coordRef = null;
                return null;
            }
        } else {
            // System.out.print("-");
            return null;
        }
    }

    public double getX(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see CoordinateSequence#getOrdinate(int, int)
     */
    public abstract double getOrdinate(int index, int ordinateIndex);

    public void setX(int index, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setY(int index, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object readResolve() throws ObjectStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a Coordinate representation of the specified coordinate, by always
     * building a new Coordinate object
     *
     * @param index  the coordinate index
     * @return  the {@link Coordinate} at the given index
     */
    protected abstract Coordinate getCoordinateInternal(int index);

    /**
     * @see java.lang.Object#clone()
     * @see CoordinateSequence#clone()
     * @deprecated
     */
    public abstract Object clone();

    public abstract PackedCoordinateSequence copy();

    /**
     * Sets the ordinate of a coordinate in this sequence.
     * <br>
     * Warning: for performance reasons the ordinate index is not checked
     * - if it is over dimensions you may not get an exception but a meaningless value.
     *
     * @param index
     *          the coordinate index
     * @param ordinate
     *          the ordinate index in the coordinate, 0 based, smaller than the
     *          number of dimensions
     * @param value
     *          the new ordinate value
     */
    public abstract void setOrdinate(int index, int ordinate, double value);

    /**
     * Packed coordinate sequence implementation based on doubles
     */
    public static class Double extends PackedCoordinateSequence {

        private static final long serialVersionUID = 5777450686367912719L;

        /**
         * The packed coordinate array
         */
        double[] coords;

        /**
         * Builds a new packed coordinate sequence
         *
         * @param coords  an array of <code>double</code> values that contains the ordinate values of the sequence
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Double(double[] coords, int dimension, int measures) {
            super(dimension, measures);
            if (coords.length % dimension != 0) {
                throw new IllegalArgumentException("Packed array does not contain " + "an integral number of coordinates");
            }
            this.coords = coords;
        }

        /**
         * Builds a new packed coordinate sequence out of a float coordinate array
         *
         * @param coords  an array of <code>float</code> values that contains the ordinate values of the sequence
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Double(float[] coords, int dimension, int measures) {
            super(dimension, measures);
            this.coords = new double[coords.length];
            for (int i = 0; i < coords.length; i++) {
                this.coords[i] = coords[i];
            }
        }

        /**
         * Builds a new packed coordinate sequence out of a coordinate array
         *
         * @param coordinates an array of {@link Coordinate}s
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         */
        public Double(Coordinate[] coordinates, int dimension) {
            this(coordinates, dimension, Math.max(0, dimension - 3));
        }

        /**
         * Builds a new packed coordinate sequence out of a coordinate array
         *
         * @param coordinates an array of {@link Coordinate}s
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Double(Coordinate[] coordinates, int dimension, int measures) {
            super(dimension, measures);
            if (coordinates == null)
                coordinates = new Coordinate[0];
            coords = new double[coordinates.length * this.dimension];
            for (int i = 0; i < coordinates.length; i++) {
                int offset = i * dimension;
                coords[offset] = coordinates[i].x;
                coords[offset + 1] = coordinates[i].y;
                if (dimension >= 3)
                    // Z or M
                    coords[offset + 2] = coordinates[i].getOrdinate(2);
                if (dimension >= 4)
                    // M
                    coords[offset + 3] = coordinates[i].getOrdinate(3);
            }
        }

        /**
         * Builds a new packed coordinate sequence out of a coordinate array
         *
         * @param coordinates an array of {@link Coordinate}s
         */
        public Double(Coordinate[] coordinates) {
            this(coordinates, 3, 0);
        }

        /**
         * Builds a new empty packed coordinate sequence of a given size and dimension
         *
         * @param size the number of coordinates in this sequence
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Double(int size, int dimension, int measures) {
            super(dimension, measures);
            coords = new double[size * this.dimension];
        }

        public Coordinate getCoordinateInternal(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double[] getRawCoordinates() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object clone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Double copy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getOrdinate(int index, int ordinate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setOrdinate(int index, int ordinate, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Envelope expandEnvelope(Envelope env) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Packed coordinate sequence implementation based on floats
     */
    public static class Float extends PackedCoordinateSequence {

        private static final long serialVersionUID = -2902252401427938986L;

        /**
         * The packed coordinate array
         */
        float[] coords;

        /**
         * Constructs a packed coordinate sequence from an array of <code>float</code>s
         *
         * @param coords  an array of <code>float</code> values that contains the ordinate values of the sequence
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Float(float[] coords, int dimension, int measures) {
            super(dimension, measures);
            if (coords.length % dimension != 0) {
                throw new IllegalArgumentException("Packed array does not contain " + "an integral number of coordinates");
            }
            this.coords = coords;
        }

        /**
         * Constructs a packed coordinate sequence from an array of <code>double</code>s
         *
         * @param coords  an array of <code>double</code> values that contains the ordinate values of the sequence
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Float(double[] coords, int dimension, int measures) {
            super(dimension, measures);
            this.coords = new float[coords.length];
            for (int i = 0; i < coords.length; i++) {
                this.coords[i] = (float) coords[i];
            }
        }

        /**
         * Builds a new packed coordinate sequence out of a coordinate array
         *
         * @param coordinates an array of {@link Coordinate}s
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         */
        public Float(Coordinate[] coordinates, int dimension) {
            this(coordinates, dimension, Math.max(0, dimension - 3));
        }

        /**
         * Constructs a packed coordinate sequence out of a coordinate array
         *
         * @param coordinates an array of {@link Coordinate}s
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Float(Coordinate[] coordinates, int dimension, int measures) {
            super(dimension, measures);
            if (coordinates == null)
                coordinates = new Coordinate[0];
            coords = new float[coordinates.length * dimension];
            for (int i = 0; i < coordinates.length; i++) {
                int offset = i * dimension;
                coords[offset] = (float) coordinates[i].x;
                coords[offset + 1] = (float) coordinates[i].y;
                if (dimension >= 3)
                    // Z or M
                    coords[offset + 2] = (float) coordinates[i].getOrdinate(2);
                if (dimension >= 4)
                    // M
                    coords[offset + 3] = (float) coordinates[i].getOrdinate(3);
            }
        }

        /**
         * Constructs an empty packed coordinate sequence of a given size and dimension
         *
         * @param size the number of coordinates in this sequence
         * @param dimension the total number of ordinates that make up a {@link Coordinate} in this sequence.
         * @param measures the number of measure-ordinates each {@link Coordinate} in this sequence has.
         */
        public Float(int size, int dimension, int measures) {
            super(dimension, measures);
            coords = new float[size * this.dimension];
        }

        public Coordinate getCoordinateInternal(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public float[] getRawCoordinates() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object clone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Float copy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getOrdinate(int index, int ordinate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setOrdinate(int index, int ordinate, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Envelope expandEnvelope(Envelope env) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
