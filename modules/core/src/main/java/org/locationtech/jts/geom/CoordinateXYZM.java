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

/**
 * Coordinate subclass supporting XYZM ordinates.
 * <p>
 * This data object is suitable for use with coordinate sequences with <tt>dimension</tt> = 4 and <tt>measures</tt> = 1.
 *
 * @since 1.16
 */
public class CoordinateXYZM extends Coordinate {

    private static final long serialVersionUID = -8763329985881823442L;

    /**
     * Default constructor
     */
    public CoordinateXYZM() {
        super();
        this.m = 0.0;
    }

    /**
     * Constructs a CoordinateXYZM instance with the given ordinates and measure.
     *
     * @param x the X ordinate
     * @param y the Y ordinate
     * @param z the Z ordinate
     * @param m the M measure value
     */
    public CoordinateXYZM(double x, double y, double z, double m) {
        super(x, y, z);
        this.m = m;
    }

    /**
     * Constructs a CoordinateXYZM instance with the ordinates of the given Coordinate.
     *
     * @param coord the coordinate providing the ordinates
     */
    public CoordinateXYZM(Coordinate coord) {
        super(coord);
        m = getM();
    }

    /**
     * Constructs a CoordinateXYZM instance with the ordinates of the given CoordinateXYZM.
     *
     * @param coord the coordinate providing the ordinates
     */
    public CoordinateXYZM(CoordinateXYZM coord) {
        super(coord);
        m = coord.m;
    }

    public CoordinateXYZM copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Coordinate create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The m-measure.
     */
    private double m;

    public double getM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setM(double m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getOrdinate(int ordinateIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCoordinate(Coordinate other) {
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
