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

import org.locationtech.jts.algorithm.locate.IndexedPointInAreaLocator;
import org.locationtech.jts.algorithm.locate.PointOnGeometryLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Location;

/**
 * Manages the input geometries for an overlay operation.
 * The second geometry is allowed to be null,
 * to support for instance precision reduction.
 *
 * @author Martin Davis
 */
class InputGeometry {

    //private static final PointLocator ptLocator = new PointLocator();
    private Geometry[] geom = new Geometry[2];

    private PointOnGeometryLocator ptLocatorA;

    private PointOnGeometryLocator ptLocatorB;

    private boolean[] isCollapsed = new boolean[2];

    public InputGeometry(Geometry geomA, Geometry geomB) {
        geom = new Geometry[] { geomA, geomB };
    }

    public boolean isSingle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDimension(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelope(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isArea(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAreaIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLine(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAllPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasEdges(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int locatePointInArea(int geomIndex, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PointOnGeometryLocator getLocator(int geomIndex) {
        if (geomIndex == 0) {
            if (ptLocatorA == null)
                ptLocatorA = new IndexedPointInAreaLocator(getGeometry(geomIndex));
            return ptLocatorA;
        } else {
            if (ptLocatorB == null)
                ptLocatorB = new IndexedPointInAreaLocator(getGeometry(geomIndex));
            return ptLocatorB;
        }
    }

    public void setCollapsed(int geomIndex, boolean isGeomCollapsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
