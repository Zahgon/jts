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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.LineStringExtracter;
import org.locationtech.jts.geom.util.LinearComponentExtracter;
import org.locationtech.jts.operation.polygonize.Polygonizer;

public class PolygonizeFunctions {

    private static Geometry polygonize(Geometry g, boolean extractOnlyPolygonal) {
        Collection lines = LinearComponentExtracter.getLines(g);
        Polygonizer polygonizer = new Polygonizer(extractOnlyPolygonal);
        polygonizer.add(lines);
        return polygonizer.getGeometry();
    }

    public static Geometry polygonize(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry polygonizeValidPolygonal(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry polygonizeDangles(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry polygonizeCutEdges(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry polygonizeInvalidRingLines(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry polygonizeAllErrors(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
