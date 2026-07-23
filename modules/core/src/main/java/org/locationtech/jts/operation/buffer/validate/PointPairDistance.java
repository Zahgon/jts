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
package org.locationtech.jts.operation.buffer.validate;

import org.locationtech.jts.geom.Coordinate;

/**
 * Contains a pair of points and the distance between them.
 * Provides methods to update with a new point pair with
 * either maximum or minimum distance.
 */
public class PointPairDistance {

    private Coordinate[] pt = { new Coordinate(), new Coordinate() };

    private double distance = Double.NaN;

    private boolean isNull = true;

    public PointPairDistance() {
    }

    public void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initialize(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initializes the points, avoiding recomputing the distance.
     * @param p0
     * @param p1
     * @param distance the distance between p0 and p1
     */
    private void initialize(Coordinate p0, Coordinate p1, double distance) {
        pt[0].setCoordinate(p0);
        pt[1].setCoordinate(p1);
        this.distance = distance;
        isNull = false;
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
}
