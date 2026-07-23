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
package org.locationtech.jts.precision;

import org.locationtech.jts.geom.Geometry;

/**
 * Provides versions of Geometry spatial functions which use
 * enhanced precision techniques to reduce the likelihood of robustness problems.
 *
 * @version 1.7
 */
public class EnhancedPrecisionOp {

    public static Geometry intersection(Geometry geom0, Geometry geom1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry union(Geometry geom0, Geometry geom1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry difference(Geometry geom0, Geometry geom1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry symDifference(Geometry geom0, Geometry geom1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry buffer(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
