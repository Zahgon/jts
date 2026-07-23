/*
 * Copyright (c) 2016 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.buffer;

import java.util.ArrayList;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.PrecisionModel;

/**
 * A dynamic list of the vertices in a constructed offset curve.
 * Automatically removes adjacent vertices
 * which are closer than a given tolerance.
 *
 * @author Martin Davis
 */
class OffsetSegmentString {

    private static final Coordinate[] COORDINATE_ARRAY_TYPE = new Coordinate[0];

    private ArrayList ptList;

    private PrecisionModel precisionModel = null;

    /**
     * The distance below which two adjacent points on the curve
     * are considered to be coincident.
     * This is chosen to be a small fraction of the offset distance.
     */
    private double minimimVertexDistance = 0.0;

    public OffsetSegmentString() {
        ptList = new ArrayList();
    }

    public void setPrecisionModel(PrecisionModel precisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinimumVertexDistance(double minimimVertexDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPt(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPts(Coordinate[] pt, boolean isForward) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests whether the given point is redundant
     * relative to the previous
     * point in the list (up to tolerance).
     *
     * @param pt
     * @return true if the point is redundant
     */
    private boolean isRedundant(Coordinate pt) {
        if (ptList.size() < 1)
            return false;
        Coordinate lastPt = (Coordinate) ptList.get(ptList.size() - 1);
        double ptDist = pt.distance(lastPt);
        if (ptDist < minimimVertexDistance)
            return true;
        return false;
    }

    public void closeRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
