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
 * Computes the {@link LinearLocation} of the point
 * on a linear {@link Geometry} nearest a given {@link Coordinate}.
 * The nearest point is not necessarily unique; this class
 * always computes the nearest point closest to
 * the start of the geometry.
 */
class LocationIndexOfPoint {

    public static LinearLocation indexOf(Geometry linearGeom, Coordinate inputPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinearLocation indexOfAfter(Geometry linearGeom, Coordinate inputPt, LinearLocation minIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry linearGeom;

    public LocationIndexOfPoint(Geometry linearGeom) {
        this.linearGeom = linearGeom;
    }

    public LinearLocation indexOf(Coordinate inputPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation indexOfAfter(Coordinate inputPt, LinearLocation minIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LinearLocation indexOfFromStart(Coordinate inputPt, LinearLocation minIndex) {
        double minDistance = Double.MAX_VALUE;
        int minComponentIndex = 0;
        int minSegmentIndex = 0;
        double minFrac = -1.0;
        LineSegment seg = new LineSegment();
        for (LinearIterator it = new LinearIterator(linearGeom); it.hasNext(); it.next()) {
            if (!it.isEndOfLine()) {
                seg.p0 = it.getSegmentStart();
                seg.p1 = it.getSegmentEnd();
                double segDistance = seg.distance(inputPt);
                double segFrac = seg.segmentFraction(inputPt);
                int candidateComponentIndex = it.getComponentIndex();
                int candidateSegmentIndex = it.getVertexIndex();
                if (segDistance < minDistance) {
                    // ensure after minLocation, if any
                    if (minIndex == null || minIndex.compareLocationValues(candidateComponentIndex, candidateSegmentIndex, segFrac) < 0) {
                        // otherwise, save this as new minimum
                        minComponentIndex = candidateComponentIndex;
                        minSegmentIndex = candidateSegmentIndex;
                        minFrac = segFrac;
                        minDistance = segDistance;
                    }
                }
            }
        }
        if (minDistance == Double.MAX_VALUE) {
            // no minimum was found past minLocation, so return it
            return new LinearLocation(minIndex);
        }
        // otherwise, return computed location
        LinearLocation loc = new LinearLocation(minComponentIndex, minSegmentIndex, minFrac);
        return loc;
    }
    /**
     * Computes the fraction of distance (in <tt>[0.0, 1.0]</tt>)
     * that a point occurs along a line segment.
     * If the point is beyond either ends of the line segment,
     * the closest fractional value (<tt>0.0</tt> or <tt>1.0</tt>) is returned.
     *
     * @param seg the line segment to use
     * @param inputPt the point
     * @return the fraction along the line segment the point occurs
     */
    /*
   // MD - no longer needed
  private static double segmentFraction(
      LineSegment seg,
      Coordinate inputPt)
  {
    double segFrac = seg.projectionFactor(inputPt);
    if (segFrac < 0.0)
      segFrac = 0.0;
    else if (segFrac > 1.0)
      segFrac = 1.0;
    return segFrac;
  }
  */
}
