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
import org.locationtech.jts.geom.CoordinateSequenceFactory;

/**
 * Creates ExtendedCoordinateSequenceFactory internally represented
 * as an array of {@link ExtendedCoordinate}s.
 *
 * @version 1.7
 */
public class ExtendedCoordinateSequenceFactory implements CoordinateSequenceFactory {

    private static ExtendedCoordinateSequenceFactory instance = new ExtendedCoordinateSequenceFactory();

    private ExtendedCoordinateSequenceFactory() {
    }

    public static ExtendedCoordinateSequenceFactory instance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(CoordinateSequence coordSeq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoordinateSequence create(int size, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CoordinateSequence create(int size, int dimension, int measures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
