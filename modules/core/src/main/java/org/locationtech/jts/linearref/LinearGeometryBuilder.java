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
package org.locationtech.jts.linearref;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;

/**
 * Builds a linear geometry ({@link LineString} or {@link MultiLineString})
 * incrementally (point-by-point).
 *
 * @version 1.7
 */
public class LinearGeometryBuilder {

    private GeometryFactory geomFact;

    private List lines = new ArrayList();

    private CoordinateList coordList = null;

    private boolean ignoreInvalidLines = false;

    private boolean fixInvalidLines = false;

    private Coordinate lastPt = null;

    public LinearGeometryBuilder(GeometryFactory geomFact) {
        this.geomFact = geomFact;
    }

    public void setIgnoreInvalidLines(boolean ignoreInvalidLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFixInvalidLines(boolean fixInvalidLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Coordinate pt, boolean allowRepeatedPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getLastCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] validCoordinateSequence(Coordinate[] pts) {
        if (pts.length >= 2)
            return pts;
        Coordinate[] validPts = new Coordinate[] { pts[0], pts[0] };
        return validPts;
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
