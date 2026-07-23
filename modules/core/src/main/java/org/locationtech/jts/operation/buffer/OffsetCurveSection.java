/*
 * Copyright (c) 2021 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.buffer;

import java.util.Collections;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;

/**
 * Models a section of a raw offset curve,
 * starting at a given location along the raw curve.
 * The location is a decimal number, with the integer part
 * containing the segment index and the fractional part
 * giving the fractional distance along the segment.
 * The location of the last section segment
 * is also kept, to allow optimizing joining sections together.
 *
 * @author mdavis
 */
class OffsetCurveSection implements Comparable<OffsetCurveSection> {

    public static Geometry toGeometry(List<OffsetCurveSection> sections, GeometryFactory geomFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry toLine(List<OffsetCurveSection> sections, GeometryFactory geomFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OffsetCurveSection create(Coordinate[] srcPts, int start, int end, double loc, double locLast) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] sectionPts;

    private double location;

    private double locLast;

    OffsetCurveSection(Coordinate[] pts, double loc, double locLast) {
        this.sectionPts = pts;
        this.location = loc;
        this.locLast = locLast;
    }

    private Coordinate[] getCoordinates() {
        return sectionPts;
    }

    private boolean isEndInSameSegment(double nextLoc) {
        int segIndex = (int) locLast;
        int nextIndex = (int) nextLoc;
        return segIndex == nextIndex;
    }

    @Override
    public int compareTo(OffsetCurveSection section) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
