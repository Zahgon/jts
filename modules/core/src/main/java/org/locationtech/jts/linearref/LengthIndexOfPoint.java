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
package org.locationtech.jts.linearref;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.util.Assert;

/**
 * Computes the length index of the point
 * on a linear {@link Geometry} nearest a given {@link Coordinate}.
 * The nearest point is not necessarily unique; this class
 * always computes the nearest point closest to
 * the start of the geometry.
 */
class LengthIndexOfPoint {

    public static double indexOf(Geometry linearGeom, Coordinate inputPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double indexOfAfter(Geometry linearGeom, Coordinate inputPt, double minIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry linearGeom;

    public LengthIndexOfPoint(Geometry linearGeom) {
        this.linearGeom = linearGeom;
    }

    public double indexOf(Coordinate inputPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double indexOfAfter(Coordinate inputPt, double minIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double indexOfFromStart(Coordinate inputPt, double minIndex) {
        double minDistance = Double.MAX_VALUE;
        double ptMeasure = minIndex;
        double segmentStartMeasure = 0.0;
        LineSegment seg = new LineSegment();
        LinearIterator it = new LinearIterator(linearGeom);
        while (it.hasNext()) {
            if (!it.isEndOfLine()) {
                seg.p0 = it.getSegmentStart();
                seg.p1 = it.getSegmentEnd();
                double segDistance = seg.distance(inputPt);
                double segMeasureToPt = segmentNearestMeasure(seg, inputPt, segmentStartMeasure);
                if (segDistance < minDistance && segMeasureToPt > minIndex) {
                    ptMeasure = segMeasureToPt;
                    minDistance = segDistance;
                }
                segmentStartMeasure += seg.getLength();
            }
            it.next();
        }
        return ptMeasure;
    }

    private double segmentNearestMeasure(LineSegment seg, Coordinate inputPt, double segmentStartMeasure) {
        // found new minimum, so compute location distance of point
        double projFactor = seg.projectionFactor(inputPt);
        if (projFactor <= 0.0)
            return segmentStartMeasure;
        if (projFactor <= 1.0)
            return segmentStartMeasure + projFactor * seg.getLength();
        // projFactor > 1.0
        return segmentStartMeasure + seg.getLength();
    }
}
