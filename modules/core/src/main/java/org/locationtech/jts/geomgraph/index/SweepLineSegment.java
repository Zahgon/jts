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
package org.locationtech.jts.geomgraph.index;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geomgraph.Edge;

/**
 * @version 1.7
 */
public class SweepLineSegment {

    Edge edge;

    Coordinate[] pts;

    int ptIndex;

    public SweepLineSegment(Edge edge, int ptIndex) {
        this.edge = edge;
        this.ptIndex = ptIndex;
        pts = edge.getCoordinates();
    }

    public double getMinX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMaxX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeIntersections(SweepLineSegment ss, SegmentIntersector si) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
