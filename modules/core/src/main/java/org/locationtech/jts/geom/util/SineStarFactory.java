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
package org.locationtech.jts.geom.util;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.util.GeometricShapeFactory;

/**
 * Creates geometries which are shaped like multi-armed stars
 * with each arm shaped like a sine wave.
 * These kinds of geometries are useful as a more complex
 * geometry for testing algorithms.
 *
 * @author Martin Davis
 */
public class SineStarFactory extends GeometricShapeFactory {

    public static Geometry create(Coordinate origin, double size, int nPts, int nArms, double armLengthRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int numArms = 8;

    protected double armLengthRatio = 0.5;

    /**
     * Creates a factory which will create sine stars using the default
     * {@link GeometryFactory}.
     */
    public SineStarFactory() {
        super();
    }

    /**
     * Creates a factory which will create sine stars using the given
     * {@link GeometryFactory}.
     *
     * @param geomFact the factory to use
     */
    public SineStarFactory(GeometryFactory geomFact) {
        super(geomFact);
    }

    public void setNumArms(int numArms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArmLengthRatio(double armLengthRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry createSineStar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
