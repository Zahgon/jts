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
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFactory;
import org.locationtech.jts.geom.Coordinates;

/**
 * Builds packed array coordinate sequences.
 * The array data type can be either
 * <code>double</code> or <code>float</code>,
 * and defaults to <code>double</code>.
 */
public class PackedCoordinateSequenceFactory implements CoordinateSequenceFactory, Serializable {

    private static final long serialVersionUID = -3558264771905224525L;

    /**
     * Type code for arrays of type <code>double</code>.
     */
    public static final int DOUBLE = 0;

    /**
     * Type code for arrays of type <code>float</code>.
     */
    public static final int FLOAT = 1;

    /**
     * A factory using array type {@link #DOUBLE}
     */
    public static final PackedCoordinateSequenceFactory DOUBLE_FACTORY = new PackedCoordinateSequenceFactory(DOUBLE);

    /**
     * A factory using array type {@link #FLOAT}
     */
    public static final PackedCoordinateSequenceFactory FLOAT_FACTORY = new PackedCoordinateSequenceFactory(FLOAT);

    private static final int DEFAULT_MEASURES = 0;

    private static final int DEFAULT_DIMENSION = 3;

    private int type = DOUBLE;

    /**
     * Creates a new PackedCoordinateSequenceFactory
     * of type DOUBLE.
     */
    public PackedCoordinateSequenceFactory() {
        this(DOUBLE);
    }

    /**
     * Creates a new PackedCoordinateSequenceFactory
     * of the given type.
     * Acceptable type values are
     * {@linkplain PackedCoordinateSequenceFactory#FLOAT}or
     * {@linkplain PackedCoordinateSequenceFactory#DOUBLE}
     */
    public PackedCoordinateSequenceFactory(int type) {
        this.type = type;
    }

    public int getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(CoordinateSequence coordSeq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(double[] packedCoordinates, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(double[] packedCoordinates, int dimension, int measures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(float[] packedCoordinates, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(float[] packedCoordinates, int dimension, int measures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(int size, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(int size, int dimension, int measures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
