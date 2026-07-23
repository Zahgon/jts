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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.math.MathUtil;
import org.locationtech.jts.shape.GeometricShapeBuilder;

/**
 * Creates random point sets
 * where the points are constrained to lie in the cells of a grid.
 *
 * @author mbdavis
 */
public class RandomPointsInGridBuilder extends GeometricShapeBuilder {

    private boolean isConstrainedToCircle = false;

    private double gutterFraction = 0;

    /**
     * Create a builder which will create shapes using the default
     * {@link GeometryFactory}.
     */
    public RandomPointsInGridBuilder() {
        super(new GeometryFactory());
    }

    /**
     * Create a builder which will create shapes using the given
     * {@link GeometryFactory}.
     *
     * @param geomFact the factory to use
     */
    public RandomPointsInGridBuilder(GeometryFactory geomFact) {
        super(geomFact);
    }

    public void setConstrainedToCircle(boolean isConstrainedToCircle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGutterFraction(double gutterFraction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate randomPointInCell(double orgX, double orgY, double xLen, double yLen) {
        if (isConstrainedToCircle) {
            return randomPointInCircle(orgX, orgY, xLen, yLen);
        }
        return randomPointInGridCell(orgX, orgY, xLen, yLen);
    }

    private Coordinate randomPointInGridCell(double orgX, double orgY, double xLen, double yLen) {
        double x = orgX + xLen * Math.random();
        double y = orgY + yLen * Math.random();
        return createCoord(x, y);
    }

    private static Coordinate randomPointInCircle(double orgX, double orgY, double width, double height) {
        double centreX = orgX + width / 2;
        double centreY = orgY + height / 2;
        double rndAng = 2 * Math.PI * Math.random();
        double rndRadius = Math.random();
        // use square root of radius, since area is proportional to square of radius
        double rndRadius2 = Math.sqrt(rndRadius);
        double rndX = width / 2 * rndRadius2 * Math.cos(rndAng);
        double rndY = height / 2 * rndRadius2 * Math.sin(rndAng);
        double x0 = centreX + rndX;
        double y0 = centreY + rndY;
        return new Coordinate(x0, y0);
    }
}
