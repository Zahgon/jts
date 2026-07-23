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

/**
 * Supports linear referencing along a linear {@link Geometry}
 * using the length along the line as the index.
 * Negative length values are taken as measured in the reverse direction
 * from the end of the geometry.
 * Out-of-range index values are handled by clamping
 * them to the valid range of values.
 * Non-simple lines (i.e. which loop back to cross or touch
 * themselves) are supported.
 */
public class LengthIndexedLine {

    private Geometry linearGeom;

    /**
     * Constructs an object which allows a linear {@link Geometry}
     * to be linearly referenced using length as an index.
     *
     * @param linearGeom the linear geometry to reference along
     */
    public LengthIndexedLine(Geometry linearGeom) {
        this.linearGeom = linearGeom;
    }

    public Coordinate extractPoint(double index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate extractPoint(double index, double offsetDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry extractLine(double startIndex, double endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LinearLocation locationOf(double index) {
        return LengthLocationMap.getLocation(linearGeom, index);
    }

    private LinearLocation locationOf(double index, boolean resolveLower) {
        return LengthLocationMap.getLocation(linearGeom, index, resolveLower);
    }

    public double indexOf(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double indexOfAfter(Coordinate pt, double minIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] indicesOf(Geometry subLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double project(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getEndIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValidIndex(double index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double clampIndex(double index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double positiveIndex(double index) {
        if (index >= 0.0)
            return index;
        return linearGeom.getLength() + index;
    }
}
