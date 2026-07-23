/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.overlayng;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.precision.GeometryPrecisionReducer;

/**
 * Functions to reduce the precision of a geometry
 * by rounding it to a given precision model.
 * <p>
 * This class handles only polygonal and linear inputs.
 * For full functionality see {@link org.locationtech.jts.precision.GeometryPrecisionReducer}.
 *
 * @see org.locationtech.jts.precision.GeometryPrecisionReducer
 * @author Martin Davis
 */
public class PrecisionReducer {

    public static Geometry reducePrecision(Geometry geom, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PrecisionReducer() {
        // no instantiation for now
    }
}
