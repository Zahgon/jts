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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;

/**
 * Supports linear referencing
 * along a linear {@link Geometry}
 * using {@link LinearLocation}s as the index.
 */
public class LocationIndexedLine {

    private Geometry linearGeom;

    /**
     * Constructs an object which allows linear referencing along
     * a given linear {@link Geometry}.
     *
     * @param linearGeom the linear geometry to reference along
     */
    public LocationIndexedLine(Geometry linearGeom) {
        this.linearGeom = linearGeom;
        checkGeometryType();
    }

    private void checkGeometryType() {
        if (!(linearGeom instanceof LineString || linearGeom instanceof MultiLineString))
            throw new IllegalArgumentException("Input geometry must be linear");
    }

    public Coordinate extractPoint(LinearLocation index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate extractPoint(LinearLocation index, double offsetDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry extractLine(LinearLocation startIndex, LinearLocation endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation indexOf(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation indexOfAfter(Coordinate pt, LinearLocation minIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation[] indicesOf(Geometry subLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation project(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation getStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation getEndIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValidIndex(LinearLocation index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation clampIndex(LinearLocation index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
