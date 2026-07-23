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
package org.locationtech.jts.geom.util;

import org.locationtech.jts.algorithm.Angle;
import org.locationtech.jts.geom.Coordinate;

/**
 * Supports creating {@link AffineTransformation}s defined by various kinds of
 * inputs and transformation mapping rules.
 *
 * @author Martin Davis
 */
public class AffineTransformationFactory {

    public static AffineTransformation createFromControlVectors(Coordinate src0, Coordinate src1, Coordinate src2, Coordinate dest0, Coordinate dest1, Coordinate dest2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation createFromControlVectors(Coordinate src0, Coordinate src1, Coordinate dest0, Coordinate dest1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation createFromControlVectors(Coordinate src0, Coordinate dest0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation createFromControlVectors(Coordinate[] src, Coordinate[] dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation createFromBaseLines(Coordinate src0, Coordinate src1, Coordinate dest0, Coordinate dest1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
