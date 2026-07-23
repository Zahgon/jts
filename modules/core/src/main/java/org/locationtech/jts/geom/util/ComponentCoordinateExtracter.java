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

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryComponentFilter;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;

/**
 * Extracts a representative {@link Coordinate}
 * from each connected component of a {@link Geometry}.
 *
 * @version 1.9
 */
public class ComponentCoordinateExtracter implements GeometryComponentFilter {

    public static List getCoordinates(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List coords;

    /**
     * Constructs a LineExtracterFilter with a list in which to store LineStrings found.
     */
    public ComponentCoordinateExtracter(List coords) {
        this.coords = coords;
    }

    public void filter(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
