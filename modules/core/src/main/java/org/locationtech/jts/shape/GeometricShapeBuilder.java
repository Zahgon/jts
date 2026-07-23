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
package org.locationtech.jts.shape;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;

public abstract class GeometricShapeBuilder {

    protected Envelope extent = new Envelope(0, 1, 0, 1);

    protected int numPts = 0;

    protected GeometryFactory geomFactory;

    public GeometricShapeBuilder(GeometryFactory geomFactory) {
        this.geomFactory = geomFactory;
    }

    public void setExtent(Envelope extent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getExtent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCentre() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDiameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getRadius() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineSegment getSquareBaseLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getSquareExtent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumPoints(int numPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Geometry getGeometry();

    protected Coordinate createCoord(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
