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
package org.locationtech.jts.shape.random;

import org.locationtech.jts.algorithm.locate.IndexedPointInAreaLocator;
import org.locationtech.jts.algorithm.locate.PointOnGeometryLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Polygonal;
import org.locationtech.jts.shape.GeometricShapeBuilder;

/**
 * Creates random point sets contained in a
 * region defined by either a rectangular or a polygonal extent.
 *
 * @author mbdavis
 */
public class RandomPointsBuilder extends GeometricShapeBuilder {

    protected Geometry maskPoly = null;

    private PointOnGeometryLocator extentLocator;

    /**
     * Create a shape factory which will create shapes using the default
     * {@link GeometryFactory}.
     */
    public RandomPointsBuilder() {
        super(new GeometryFactory());
    }

    /**
     * Create a shape factory which will create shapes using the given
     * {@link GeometryFactory}.
     *
     * @param geomFact the factory to use
     */
    public RandomPointsBuilder(GeometryFactory geomFact) {
        super(geomFact);
    }

    public void setExtent(Geometry mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isInExtent(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate createCoord(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate createRandomCoord(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
