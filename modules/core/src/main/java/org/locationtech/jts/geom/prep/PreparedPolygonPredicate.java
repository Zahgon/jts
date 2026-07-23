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
import org.locationtech.jts.algorithm.locate.PointOnGeometryLocator;
import org.locationtech.jts.algorithm.locate.SimplePointInAreaLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.util.ComponentCoordinateExtracter;

/**
 * A base class for predicate operations on {@link PreparedPolygon}s.
 *
 * @author mbdavis
 */
abstract class PreparedPolygonPredicate {

    protected PreparedPolygon prepPoly;

    private PointOnGeometryLocator targetPointLocator;

    /**
     * Creates an instance of this operation.
     *
     * @param prepPoly the PreparedPolygon to evaluate
     */
    public PreparedPolygonPredicate(PreparedPolygon prepPoly) {
        this.prepPoly = prepPoly;
        targetPointLocator = prepPoly.getPointLocator();
    }

    protected boolean isAllTestComponentsInTarget(Geometry testGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAllTestComponentsInTargetInterior(Geometry testGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAnyTestComponentInTarget(Geometry testGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAllTestPointsInTarget(Geometry testGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAnyTestPointInTargetInterior(Geometry testGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAnyTargetComponentInAreaTest(Geometry testGeom, List targetRepPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
