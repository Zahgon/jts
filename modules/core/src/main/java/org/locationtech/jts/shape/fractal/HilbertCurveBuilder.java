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
package org.locationtech.jts.shape.fractal;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.shape.GeometricShapeBuilder;
import static org.locationtech.jts.shape.fractal.HilbertCode.decode;
import static org.locationtech.jts.shape.fractal.HilbertCode.level;
import static org.locationtech.jts.shape.fractal.HilbertCode.maxOrdinate;
import static org.locationtech.jts.shape.fractal.HilbertCode.size;

/**
 * Generates a {@link LineString} representing the Hilbert Curve
 * at a given level.
 *
 * @author Martin Davis
 * @see HilbertCode
 */
public class HilbertCurveBuilder extends GeometricShapeBuilder {

    private int order = -1;

    /**
     * Creates a new instance using the provided {@link GeometryFactory}.
     *
     * @param geomFactory the geometry factory to use
     */
    public HilbertCurveBuilder(GeometryFactory geomFactory) {
        super(geomFactory);
        // use a null extent to indicate no transformation
        // (may be set by client)
        extent = null;
    }

    public void setLevel(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double transform(double val, double scale, double offset) {
        return val * scale + offset;
    }
}
