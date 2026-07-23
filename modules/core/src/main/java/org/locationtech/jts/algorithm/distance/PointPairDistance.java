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
package org.locationtech.jts.algorithm.distance;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.io.WKTWriter;

/**
 * Contains a pair of points and the distance between them.
 * Provides methods to update with a new point pair with
 * either maximum or minimum distance.
 */
public class PointPairDistance {

    private final Coordinate[] pt = { new Coordinate(), new Coordinate() };

    private double distance = Double.NaN;

    private boolean isNull = true;

    /**
     * Creates an instance of this class
     */
    public PointPairDistance() {
    }

    public void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initialize(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void initialize(Coordinate p0, Coordinate p1, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaximum(PointPairDistance ptDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaximum(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinimum(PointPairDistance ptDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinimum(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
