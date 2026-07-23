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
package org.locationtech.jts.noding.snapround;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.index.ItemVisitor;
import org.locationtech.jts.index.SpatialIndex;
import org.locationtech.jts.index.chain.MonotoneChain;
import org.locationtech.jts.index.chain.MonotoneChainSelectAction;
import org.locationtech.jts.noding.NodedSegmentString;
import org.locationtech.jts.noding.SegmentString;

/**
 * "Snaps" all {@link SegmentString}s in a {@link SpatialIndex} containing
 * {@link MonotoneChain}s to a given {@link HotPixel}.
 *
 * @version 1.7
 */
public class MCIndexPointSnapper {

    //public static final int nSnaps = 0;
    private SpatialIndex index;

    public MCIndexPointSnapper(SpatialIndex index) {
        this.index = index;
    }

    public boolean snap(HotPixel hotPixel, SegmentString parentEdge, int hotPixelVertexIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean snap(HotPixel hotPixel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final double SAFE_ENV_EXPANSION_FACTOR = 0.75;

    public Envelope getSafeEnvelope(HotPixel hp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class HotPixelSnapAction extends MonotoneChainSelectAction {

        private HotPixel hotPixel;

        private SegmentString parentEdge;

        // is -1 if hotPixel is not a vertex
        private int hotPixelVertexIndex;

        private boolean isNodeAdded = false;

        public HotPixelSnapAction(HotPixel hotPixel, SegmentString parentEdge, int hotPixelVertexIndex) {
            this.hotPixel = hotPixel;
            this.parentEdge = parentEdge;
            this.hotPixelVertexIndex = hotPixelVertexIndex;
        }

        public boolean isNodeAdded() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void select(MonotoneChain mc, int startIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean addSnappedNode(HotPixel hotPixel, NodedSegmentString segStr, int segIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
