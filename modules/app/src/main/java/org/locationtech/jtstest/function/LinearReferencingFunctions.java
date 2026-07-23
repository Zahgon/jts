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
import org.locationtech.jts.linearref.LengthIndexedLine;
import org.locationtech.jtstest.geomfunction.Metadata;

public class LinearReferencingFunctions {

    public static Geometry extractPoint(Geometry g, double index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry extractLine(Geometry g, @Metadata(title = "Start length") double start, @Metadata(title = "End length") double end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry project(Geometry g, Geometry g2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double projectIndex(Geometry g, Geometry g2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
