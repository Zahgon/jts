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

import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.noding.SegmentStringUtil;

/**
 * Computes the <tt>intersects</tt> spatial relationship predicate for
 * {@link PreparedPolygon}s relative to all other {@link Geometry} classes. Uses
 * short-circuit tests and indexing to improve performance.
 *
 * @author Martin Davis
 */
class PreparedPolygonIntersects extends PreparedPolygonPredicate {

    public static boolean intersects(PreparedPolygon prep, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an instance of this operation.
     *
     * @param prepPoly
     *          the PreparedPolygon to evaluate
     */
    public PreparedPolygonIntersects(PreparedPolygon prepPoly) {
        super(prepPoly);
    }

    public boolean intersects(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
