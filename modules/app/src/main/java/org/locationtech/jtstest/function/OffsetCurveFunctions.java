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
package org.locationtech.jtstest.function;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.util.GeometryCombiner;
import org.locationtech.jts.operation.buffer.BufferParameters;
import org.locationtech.jts.operation.buffer.OffsetCurve;
import org.locationtech.jtstest.geomfunction.Metadata;

public class OffsetCurveFunctions {

    public static Geometry offsetCurve(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry offsetCurveWithParams(Geometry geom, Double distance, @Metadata(title = "Quadrant Segs") Integer quadrantSegments, @Metadata(title = "NOT USED") Integer capStyle, @Metadata(title = "Join style") Integer joinStyle, @Metadata(title = "Mitre limit") Double mitreLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry offsetCurveJoined(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry offsetCurveBoth(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry offsetCurveBothWithParams(Geometry geom, Double distance, @Metadata(title = "Quadrant Segs") Integer quadrantSegments, @Metadata(title = "NOT USED") Integer capStyle, @Metadata(title = "Join style") Integer joinStyle, @Metadata(title = "Mitre limit") Double mitreLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry rawCurve(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry rawCurveWithParams(Geometry geom, Double distance, @Metadata(title = "Quadrant Segs") Integer quadrantSegments, @Metadata(title = "NOT USED") Integer capStyle, @Metadata(title = "Join style") Integer joinStyle, @Metadata(title = "Mitre limit") Double mitreLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
