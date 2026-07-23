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

/**
 * Coordinate subclass supporting XYM ordinates.
 * <p>
 * This data object is suitable for use with coordinate sequences with <tt>dimension</tt> = 3 and <tt>measures</tt> = 1.
 * <p>
 * The {@link Coordinate#z} field is visible, but intended to be ignored.
 *
 * @since 1.16
 */
public class CoordinateXYM extends Coordinate {

    private static final long serialVersionUID = 2842127537691165613L;

    /**
     * Standard ordinate index value for X
     */
    public static final int X = 0;

    /**
     * Standard ordinate index value for Y
     */
    public static final int Y = 1;

    /**
     * CoordinateXYM does not support Z values.
     */
    public static final int Z = -1;

    /**
     * Standard ordinate index value for M in XYM sequences.
     *
     * <p>This constant assumes XYM coordinate sequence definition.  Check this assumption using
     * {@link CoordinateSequence#getDimension()} and {@link CoordinateSequence#getMeasures()} before use.
     */
    public static final int M = 2;

    /**
     * Default constructor
     */
    public CoordinateXYM() {
        super();
        this.m = 0.0;
    }

    /**
     * Constructs a CoordinateXYM instance with the given ordinates and measure.
     *
     * @param x the X ordinate
     * @param y the Y ordinate
     * @param m the M measure value
     */
    public CoordinateXYM(double x, double y, double m) {
        super(x, y, Coordinate.NULL_ORDINATE);
        this.m = m;
    }

    /**
     * Constructs a CoordinateXYM instance with the x and y ordinates of the given Coordinate.
     *
     * @param coord the coordinate providing the ordinates
     */
    public CoordinateXYM(Coordinate coord) {
        super(coord.x, coord.y);
        m = getM();
    }

    /**
     * Constructs a CoordinateXY instance with the x and y ordinates of the given CoordinateXYM.
     *
     * @param coord the coordinate providing the ordinates
     */
    public CoordinateXYM(CoordinateXYM coord) {
        super(coord.x, coord.y);
        m = coord.m;
    }

    public CoordinateXYM copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Coordinate create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The m-measure.
     */
    protected double m;

    public double getM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setM(double m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setZ(double z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCoordinate(Coordinate other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getOrdinate(int ordinateIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setOrdinate(int ordinateIndex, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
