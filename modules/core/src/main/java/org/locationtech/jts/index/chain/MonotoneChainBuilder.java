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
package org.locationtech.jts.index.chain;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Quadrant;

/**
 * Constructs {@link MonotoneChain}s
 * for sequences of {@link Coordinate}s.
 *
 * @version 1.7
 */
public class MonotoneChainBuilder {

    public static List getChains(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List getChains(Coordinate[] pts, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of the last point in a monotone chain
     * starting at a given point.
     * Repeated points (0-length segments) are included
     * in the monotone chain returned.
     *
     * @param pts the points to scan
     * @param start the index of the start of this chain
     * @return the index of the last point in the monotone chain
     * starting at <code>start</code>.
     */
    private static int findChainEnd(Coordinate[] pts, int start) {
        int safeStart = start;
        // skip any zero-length segments at the start of the sequence
        // (since they cannot be used to establish a quadrant)
        while (safeStart < pts.length - 1 && pts[safeStart].equals2D(pts[safeStart + 1])) {
            safeStart++;
        }
        // check if there are NO non-zero-length segments
        if (safeStart >= pts.length - 1) {
            return pts.length - 1;
        }
        // determine overall quadrant for chain (which is the starting quadrant)
        int chainQuad = Quadrant.quadrant(pts[safeStart], pts[safeStart + 1]);
        int last = start + 1;
        while (last < pts.length) {
            // skip zero-length segments, but include them in the chain
            if (!pts[last - 1].equals2D(pts[last])) {
                // compute quadrant for next possible segment in chain
                int quad = Quadrant.quadrant(pts[last - 1], pts[last]);
                if (quad != chainQuad)
                    break;
            }
            last++;
        }
        return last - 1;
    }
}
