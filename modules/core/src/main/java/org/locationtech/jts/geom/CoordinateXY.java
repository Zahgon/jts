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
 * Coordinate subclass supporting XY ordinates.
 * <p>
 * This data object is suitable for use with coordinate sequences with <tt>dimension</tt> = 2.
 * <p>
 * The {@link Coordinate#z} field is visible, but intended to be ignored.
 *
 * @since 1.16
 */
public class CoordinateXY extends Coordinate {

    private static final long serialVersionUID = 3532307803472313082L;

    /**
     * Standard ordinate index value for X
     */
    public static final int X = 0;

    /**
     * Standard ordinate index value for Y
     */
    public static final int Y = 1;

    /**
     * CoordinateXY does not support Z values.
     */
    public static final int Z = -1;

    /**
     * CoordinateXY does not support M measures.
     */
    public static final int M = -1;

    /**
     * Default constructor
     */
    public CoordinateXY() {
        super();
    }

    /**
     * Constructs a CoordinateXY instance with the given ordinates.
     *
     * @param x the X ordinate
     * @param y the Y ordinate
     */
    public CoordinateXY(double x, double y) {
        super(x, y, Coordinate.NULL_ORDINATE);
    }

    /**
     * Constructs a CoordinateXY instance with the x and y ordinates of the given Coordinate.
     *
     * @param coord the Coordinate providing the ordinates
     */
    public CoordinateXY(Coordinate coord) {
        super(coord.x, coord.y);
    }

    /**
     * Constructs a CoordinateXY instance with the x and y ordinates of the given CoordinateXY.
     *
     * @param coord the CoordinateXY providing the ordinates
     */
    public CoordinateXY(CoordinateXY coord) {
        super(coord.x, coord.y);
    }

    public CoordinateXY copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Coordinate create() {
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
