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

import org.locationtech.jts.geom.Geometry;

/**
 * Computes the <tt>covers</tt> spatial relationship predicate
 * for a {@link PreparedPolygon} relative to all other {@link Geometry} classes.
 * Uses short-circuit tests and indexing to improve performance.
 * <p>
 * It is not possible to short-circuit in all cases, in particular
 * in the case where the test geometry touches the polygon linework.
 * In this case full topology must be computed.
 *
 * @author Martin Davis
 */
class PreparedPolygonCovers extends AbstractPreparedPolygonContains {

    public static boolean covers(PreparedPolygon prep, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an instance of this operation.
     *
     * @param prepPoly the PreparedPolygon to evaluate
     */
    public PreparedPolygonCovers(PreparedPolygon prepPoly) {
        super(prepPoly);
        requireSomePointInInterior = false;
    }

    public boolean covers(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean fullTopologicalPredicate(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
