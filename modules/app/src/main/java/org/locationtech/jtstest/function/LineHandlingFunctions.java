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
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.dissolve.LineDissolver;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.util.LinearComponentExtracter;
import org.locationtech.jts.operation.linemerge.LineMerger;
import org.locationtech.jts.operation.linemerge.LineSequencer;

public class LineHandlingFunctions {

    public static Geometry mergeLines(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry sequenceLines(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry extractLines(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry extractSegments(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry extractChains(Geometry g, int maxChainSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LineString extractChain(LineString line, int index, int maxChainSize) {
        int size = maxChainSize + 1;
        if (index + size > line.getNumPoints())
            size = line.getNumPoints() - index;
        Coordinate[] pts = new Coordinate[size];
        for (int i = 0; i < size; i++) {
            pts[i] = line.getCoordinateN(index + i);
        }
        return line.getFactory().createLineString(pts);
    }

    public static Geometry dissolve(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
