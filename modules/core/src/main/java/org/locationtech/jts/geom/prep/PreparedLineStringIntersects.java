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
package org.locationtech.jts.geom.prep;

import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.PointLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.ComponentCoordinateExtracter;
import org.locationtech.jts.noding.SegmentStringUtil;

/**
 * Computes the <tt>intersects</tt> spatial relationship predicate
 * for a target {@link PreparedLineString} relative to other {@link Geometry} classes.
 * Uses short-circuit tests and indexing to improve performance.
 *
 * @author Martin Davis
 */
class PreparedLineStringIntersects {

    public static boolean intersects(PreparedLineString prep, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PreparedLineString prepLine;

    /**
     * Creates an instance of this operation.
     *
     * @param prepPoly the target PreparedLineString
     */
    public PreparedLineStringIntersects(PreparedLineString prepLine) {
        this.prepLine = prepLine;
    }

    public boolean intersects(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAnyTestPointInTarget(Geometry testGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
