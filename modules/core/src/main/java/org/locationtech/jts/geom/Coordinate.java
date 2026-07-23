/*
 * Copyright (c) 2018 Vivid Solutions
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

import java.io.Serializable;
import java.util.Comparator;
import org.locationtech.jts.util.Assert;
import org.locationtech.jts.util.NumberUtil;

/**
 * A lightweight class used to store coordinates on the 2-dimensional Cartesian plane.
 * <p>
 * It is distinct from {@link Point}, which is a subclass of {@link Geometry}.
 * Unlike objects of type {@link Point} (which contain additional
 * information such as an envelope, a precision model, and spatial reference
 * system information), a <code>Coordinate</code> only contains ordinate values
 * and accessor methods. </p>
 * <p>
 * <code>Coordinate</code>s are two-dimensional points, with an additional Z-ordinate.
 * If an Z-ordinate value is not specified or not defined,
 * constructed coordinates have a Z-ordinate of <code>NaN</code>
 * (which is also the value of <code>NULL_ORDINATE</code>).
 * The standard comparison functions ignore the Z-ordinate.
 * Apart from the basic accessor functions, JTS supports
 * only specific operations involving the Z-ordinate.</p>
 * <p>
 * Implementations may optionally support Z-ordinate and M-measure values
 * as appropriate for a {@link CoordinateSequence}.
 * Use of {@link #getZ()} and {@link #getM()}
 * accessors, or {@link #getOrdinate(int)} are recommended.</p>
 *
 * @version 1.16
 */
public class Coordinate implements Comparable<Coordinate>, Cloneable, Serializable {

    private static final long serialVersionUID = 6683108902428366910L;

    /**
     * The value used to indicate a null or missing ordinate value.
     * In particular, used for the value of ordinates for dimensions
     * greater than the defined dimension of a coordinate.
     */
    public static final double NULL_ORDINATE = Double.NaN;

    /**
     * Standard ordinate index value for, where X is 0
     */
    public static final int X = 0;

    /**
     * Standard ordinate index value for, where Y is 1
     */
    public static final int Y = 1;

    /**
     * Standard ordinate index value for, where Z is 2.
     *
     * <p>This constant assumes XYZM coordinate sequence definition, please check this assumption
     * using {@link CoordinateSequence#getDimension()} and {@link CoordinateSequence#getMeasures()}
     * before use.
     */
    public static final int Z = 2;

    /**
     * Standard ordinate index value for, where M is 3.
     *
     * <p>This constant assumes XYZM coordinate sequence definition, please check this assumption
     * using {@link CoordinateSequence#getDimension()} and {@link CoordinateSequence#getMeasures()}
     * before use.
     */
    public static final int M = 3;

    /**
     * The x-ordinate.
     */
    public double x;

    /**
     * The y-ordinate.
     */
    public double y;

    /**
     * The z-ordinate.
     * <p>
     * Direct access to this field is discouraged; use {@link #getZ()}.
     */
    public double z;

    /**
     *   Constructs a <code>Coordinate</code> at (x,y,z).
     *
     * @param  x  the x-ordinate
     * @param  y  the y-ordinate
     * @param  z  the z-ordinate
     */
    public Coordinate(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /**
     *  Constructs a <code>Coordinate</code> at (0,0,NaN).
     */
    public Coordinate() {
        this(0.0, 0.0);
    }

    /**
     *   Constructs a <code>Coordinate</code> having the same (x,y,z) values as
     *   <code>other</code>.
     *
     * @param  c  the <code>Coordinate</code> to copy.
     */
    public Coordinate(Coordinate c) {
        this(c.x, c.y, c.getZ());
    }

    /**
     *   Constructs a <code>Coordinate</code> at (x,y,NaN).
     *
     * @param  x  the x-value
     * @param  y  the y-value
     */
    public Coordinate(double x, double y) {
        this(x, y, NULL_ORDINATE);
    }

    public void setCoordinate(Coordinate other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setX(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setY(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setZ(double z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setM(double m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getOrdinate(int ordinateIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrdinate(int ordinateIndex, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals2D(Coordinate other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals2D(Coordinate c, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals3D(Coordinate other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalInZ(Coordinate c, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Coordinate o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distance(Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double distance3D(Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int hashCode(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compares two {@link Coordinate}s, allowing for either a 2-dimensional
     * or 3-dimensional comparison, and handling NaN values correctly.
     */
    public static class DimensionalComparator implements Comparator<Coordinate> {

        public static int compare(double a, double b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private int dimensionsToTest = 2;

        /**
         * Creates a comparator for 2 dimensional coordinates.
         */
        public DimensionalComparator() {
            this(2);
        }

        /**
         * Creates a comparator for 2 or 3 dimensional coordinates, depending
         * on the value provided.
         *
         * @param dimensionsToTest the number of dimensions to test
         */
        public DimensionalComparator(int dimensionsToTest) {
            if (dimensionsToTest != 2 && dimensionsToTest != 3)
                throw new IllegalArgumentException("only 2 or 3 dimensions may be specified");
            this.dimensionsToTest = dimensionsToTest;
        }

        public int compare(Coordinate c1, Coordinate c2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
