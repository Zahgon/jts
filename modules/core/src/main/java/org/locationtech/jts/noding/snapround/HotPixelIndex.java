/*
 * Copyright (c) 2019 Martin Davis.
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

import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.index.kdtree.KdNode;
import org.locationtech.jts.index.kdtree.KdNodeVisitor;
import org.locationtech.jts.index.kdtree.KdTree;

/**
 * An index which creates unique {@link HotPixel}s for provided points,
 * and performs range queries on them.
 * The points passed to the index do not needed to be
 * rounded to the specified scale factor; this is done internally
 * when creating the HotPixels for them.
 *
 * @author mdavis
 */
class HotPixelIndex {

    private PrecisionModel precModel;

    private double scaleFactor;

    /**
     * Use a kd-tree to index the pixel centers for optimum performance.
     * Since HotPixels have an extent, range queries to the
     * index must enlarge the query range by a suitable value
     * (using the pixel width is safest).
     */
    private KdTree index = new KdTree();

    public HotPixelIndex(PrecisionModel pm) {
        this.precModel = pm;
        scaleFactor = pm.getScale();
    }

    /**
     * Utility class to shuffle an array of {@link Coordinate}s using
     * the Fisher-Yates shuffle algorithm
     *
     * @see <a href="https://en.wikipedia.org/wiki/Fisher%E2%80%93Yates_shuffle">Fihser-Yates shuffle</a>
     */
    private static final class CoordinateShuffler implements Iterator<Coordinate> {

        private final Random rnd = new Random(13);

        private final Coordinate[] coordinates;

        private final int[] indices;

        private int index;

        /**
         * Creates an instance of this class
         * @param pts An array of {@link Coordinate}s.
         */
        public CoordinateShuffler(Coordinate[] pts) {
            coordinates = pts;
            indices = new int[pts.length];
            for (int i = 0; i < pts.length; i++) indices[i] = i;
            index = pts.length - 1;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Coordinate next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void add(Coordinate[] pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNodes(List<Coordinate> pts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HotPixel add(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private HotPixel find(Coordinate pixelPt) {
        KdNode kdNode = index.query(pixelPt);
        if (kdNode == null)
            return null;
        return (HotPixel) kdNode.getData();
    }

    private Coordinate round(Coordinate pt) {
        Coordinate p2 = pt.copy();
        precModel.makePrecise(p2);
        return p2;
    }

    public void query(Coordinate p0, Coordinate p1, KdNodeVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
