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

/**
 * Computes the {@link LinearLocation} for a given length
 * along a linear {@link Geometry}.
 * Negative lengths are measured in reverse from end of the linear geometry.
 * Out-of-range values are clamped.
 * <p>
 * <b>Note:</b><br/>
 * This class is intended for internal use only, and it
 * might be made package-private in a future version of this library
 */
public class LengthLocationMap {

    // TODO: cache computed cumulative length for each vertex
    // TODO: support user-defined measures
    // TODO: support measure index for fast mapping to a location
    public static LinearLocation getLocation(Geometry linearGeom, double length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinearLocation getLocation(Geometry linearGeom, double length, boolean resolveLower) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double getLength(Geometry linearGeom, LinearLocation loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Geometry linearGeom;

    public LengthLocationMap(Geometry linearGeom) {
        this.linearGeom = linearGeom;
    }

    public LinearLocation getLocation(double length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearLocation getLocation(double length, boolean resolveLower) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LinearLocation getLocationForward(double length) {
        if (length <= 0.0)
            return new LinearLocation();
        double totalLength = 0.0;
        LinearIterator it = new LinearIterator(linearGeom);
        while (it.hasNext()) {
            /*
       * Special handling is required for the situation when the
       * length references exactly to a component endpoint.
       * In this case, the endpoint location of the current component
       * is returned,
       * rather than the startpoint location of the next component.
       * This produces consistent behaviour with the project method.
       */
            if (it.isEndOfLine()) {
                if (totalLength == length) {
                    int compIndex = it.getComponentIndex();
                    int segIndex = it.getVertexIndex();
                    return new LinearLocation(compIndex, segIndex, 0.0);
                }
            } else {
                Coordinate p0 = it.getSegmentStart();
                Coordinate p1 = it.getSegmentEnd();
                double segLen = p1.distance(p0);
                // length falls in this segment
                if (totalLength + segLen > length) {
                    double frac = (length - totalLength) / segLen;
                    int compIndex = it.getComponentIndex();
                    int segIndex = it.getVertexIndex();
                    return new LinearLocation(compIndex, segIndex, frac);
                }
                totalLength += segLen;
            }
            it.next();
        }
        // length is longer than line - return end location
        return LinearLocation.getEndLocation(linearGeom);
    }

    private LinearLocation resolveHigher(LinearLocation loc) {
        if (!loc.isEndpoint(linearGeom))
            return loc;
        int compIndex = loc.getComponentIndex();
        // if last component can't resolve any higher
        if (compIndex >= linearGeom.getNumGeometries() - 1)
            return loc;
        do {
            compIndex++;
        } while (compIndex < linearGeom.getNumGeometries() - 1 && linearGeom.getGeometryN(compIndex).getLength() == 0);
        // resolve to next higher location
        return new LinearLocation(compIndex, 0, 0.0);
    }

    public double getLength(LinearLocation loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
