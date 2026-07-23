/*
 * Copyright (c) 2018 Martin Davis
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jtslab.edgeray;

import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Polygon;

public class EdgeRayArea {

    public static double area(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry geom;

    public EdgeRayArea(Geometry geom) {
        this.geom = geom;
    }

    public double getArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
