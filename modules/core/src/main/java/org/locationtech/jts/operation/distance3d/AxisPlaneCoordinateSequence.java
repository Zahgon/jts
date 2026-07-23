/*
 * Copyright (c) 2016 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.distance3d;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Envelope;

/**
 * A CoordinateSequence wrapper which
 * projects 3D coordinates into one of the
 * three Cartesian axis planes,
 * using the standard orthonormal projection
 * (i.e. simply selecting the appropriate ordinates into the XY ordinates).
 * The projected data is represented as 2D coordinates.
 *
 * @author mdavis
 */
public class AxisPlaneCoordinateSequence implements CoordinateSequence {

    public static CoordinateSequence projectToXY(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoordinateSequence projectToXZ(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoordinateSequence projectToYZ(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int[] XY_INDEX = new int[] { 0, 1 };

    private static final int[] XZ_INDEX = new int[] { 0, 2 };

    private static final int[] YZ_INDEX = new int[] { 1, 2 };

    private CoordinateSequence seq;

    private int[] indexMap;

    private AxisPlaneCoordinateSequence(CoordinateSequence seq, int[] indexMap) {
        this.seq = seq;
        this.indexMap = indexMap;
    }

    public int getDimension() {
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

    public double getOrdinate(int index, int ordinateIndex) {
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

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AxisPlaneCoordinateSequence copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
