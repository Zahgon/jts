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
package org.locationtech.jts.precision;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateFilter;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;

/**
 * Removes common most-significant mantissa bits
 * from one or more {@link Geometry}s.
 * <p>
 * The CommonBitsRemover "scavenges" precision
 * which is "wasted" by a large displacement of the geometry
 * from the origin.
 * For example, if a small geometry is displaced from the origin
 * by a large distance,
 * the displacement increases the significant figures in the coordinates,
 * but does not affect the <i>relative</i> topology of the geometry.
 * Thus the geometry can be translated back to the origin
 * without affecting its topology.
 * In order to compute the translation without affecting
 * the full precision of the coordinate values,
 * the translation is performed at the bit level by
 * removing the common leading mantissa bits.
 * <p>
 * If the geometry envelope already contains the origin,
 * the translation procedure cannot be applied.
 * In this case, the common bits value is computed as zero.
 * <p>
 * If the geometry crosses the Y axis but not the X axis
 * (and <i>mutatis mutandum</i>),
 * the common bits for Y are zero,
 * but the common bits for X are non-zero.
 *
 * @version 1.7
 */
public class CommonBitsRemover {

    private Coordinate commonCoord;

    private CommonCoordinateFilter ccFilter = new CommonCoordinateFilter();

    public CommonBitsRemover() {
    }

    public void add(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCommonCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry removeCommonBits(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCommonBits(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class CommonCoordinateFilter implements CoordinateFilter {

        private CommonBits commonBitsX = new CommonBits();

        private CommonBits commonBitsY = new CommonBits();

        public void filter(Coordinate coord) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate getCommonCoordinate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Translater implements CoordinateSequenceFilter {

        Coordinate trans = null;

        public Translater(Coordinate trans) {
            this.trans = trans;
        }

        public void filter(CoordinateSequence seq, int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isGeometryChanged() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
