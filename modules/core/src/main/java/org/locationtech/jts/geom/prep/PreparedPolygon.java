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

import org.locationtech.jts.algorithm.locate.IndexedPointInAreaLocator;
import org.locationtech.jts.algorithm.locate.PointOnGeometryLocator;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Polygonal;
import org.locationtech.jts.noding.FastSegmentSetIntersectionFinder;
import org.locationtech.jts.noding.SegmentStringUtil;
import org.locationtech.jts.operation.predicate.RectangleContains;
import org.locationtech.jts.operation.predicate.RectangleIntersects;

/**
 * A prepared version for {@link Polygonal} geometries.
 * This class supports both {@link Polygon}s and {@link MultiPolygon}s.
 * <p>
 * This class does <b>not</b> support MultiPolygons which are non-valid
 * (e.g. with overlapping elements).
 * <p>
 * Instances of this class are thread-safe and immutable.
 *
 * @author mbdavis
 */
public class PreparedPolygon extends BasicPreparedGeometry {

    private final boolean isRectangle;

    // create these lazily, since they are expensive
    private FastSegmentSetIntersectionFinder segIntFinder = null;

    private PointOnGeometryLocator pia = null;

    public PreparedPolygon(Polygonal poly) {
        super((Geometry) poly);
        isRectangle = getGeometry().isRectangle();
    }

    public synchronized FastSegmentSetIntersectionFinder getIntersectionFinder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized PointOnGeometryLocator getPointLocator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsProperly(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean covers(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
