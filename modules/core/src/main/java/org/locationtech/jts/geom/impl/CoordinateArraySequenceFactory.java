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

/**
 * Creates {@link CoordinateSequence}s represented as an array of {@link Coordinate}s.
 *
 * @version 1.7
 */
public final class CoordinateArraySequenceFactory implements CoordinateSequenceFactory, Serializable {

    private static final long serialVersionUID = -4099577099607551657L;

    private static final CoordinateArraySequenceFactory instanceObject = new CoordinateArraySequenceFactory();

    private CoordinateArraySequenceFactory() {
    }

    private Object readResolve() {
        // http://www.javaworld.com/javaworld/javatips/jw-javatip122.html
        return CoordinateArraySequenceFactory.instance();
    }

    public static CoordinateArraySequenceFactory instance() {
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

    public CoordinateSequence create(int size, int dimension, int measures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
