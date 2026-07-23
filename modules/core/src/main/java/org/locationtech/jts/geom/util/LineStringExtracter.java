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
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFilter;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;

/**
 * Extracts all the {@link LineString} elements from a {@link Geometry}.
 *
 * @version 1.7
 * @see GeometryExtracter
 */
public class LineStringExtracter implements GeometryFilter {

    public static List getLines(Geometry geom, List lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List getLines(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getGeometry(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List comps;

    /**
     * Constructs a filter with a list in which to store the elements found.
     */
    public LineStringExtracter(List comps) {
        this.comps = comps;
    }

    public void filter(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
