/*
 * Copyright (c) 2022 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.triangulate.polygon;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.noding.MCIndexNoder;
import org.locationtech.jts.noding.NodedSegmentString;
import org.locationtech.jts.noding.SegmentIntersector;
import org.locationtech.jts.noding.SegmentString;

/**
 * Adds node vertices to the rings of a polygon
 * where holes touch the shell or each other.
 * The structure of the polygon is preserved.
 * <p>
 * This does not fix invalid polygon topology
 * (such as self-touching or crossing rings).
 * Invalid input remains invalid after noding,
 * and does not trigger an error.
 */
class PolygonNoder {

    private boolean[] isHoleTouching;

    private List<NodedSegmentString> nodedRings;

    public PolygonNoder(Coordinate[] shellRing, Coordinate[][] holeRings) {
        nodedRings = createNodedSegmentStrings(shellRing, holeRings);
        isHoleTouching = new boolean[holeRings.length];
    }

    public void node() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isShellNoded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHoleNoded(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getNodedShell() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getNodedHole(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean[] getHolesTouching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<NodedSegmentString> createNodedSegmentStrings(Coordinate[] shellRing, Coordinate[][] holeRings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static NodedSegmentString createNodedSegString(Coordinate[] ringPts, int i) {
        return new NodedSegmentString(ringPts, i);
    }

    /**
     * A {@link SegmentIntersector} that added node vertices
     * to {@link NodedSegmentStrings} where a segment touches another
     * segment in its interior.
     *
     * @author mdavis
     */
    private static class NodeAdder implements SegmentIntersector {

        private LineIntersector li = new RobustLineIntersector();

        private boolean[] isHoleTouching;

        public NodeAdder(boolean[] isHoleTouching) {
            this.isHoleTouching = isHoleTouching;
        }

        @Override
        public void processIntersections(SegmentString ss0, int segIndex0, SegmentString ss1, int segIndex1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void addTouch(SegmentString ss) {
            int holeIndex = (int) ss.getData();
            if (holeIndex >= 0) {
                isHoleTouching[holeIndex] = true;
            }
        }

        @Override
        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
