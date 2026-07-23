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
package org.locationtech.jts.noding;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.index.SpatialIndex;
import org.locationtech.jts.index.chain.MonotoneChain;
import org.locationtech.jts.index.chain.MonotoneChainBuilder;
import org.locationtech.jts.index.chain.MonotoneChainOverlapAction;
import org.locationtech.jts.index.strtree.STRtree;

/**
 * Intersects two sets of {@link SegmentString}s using a index based
 * on {@link MonotoneChain}s and a {@link SpatialIndex}.
 *
 * Thread-safe and immutable.
 *
 * @version 1.7
 */
public class MCIndexSegmentSetMutualIntersector implements SegmentSetMutualIntersector {

    /**
     * The {@link SpatialIndex} used should be something that supports
     * envelope (range) queries efficiently (such as a
     * {@link org.locationtech.jts.index.quadtree.Quadtree}
     * or {@link STRtree}.
     */
    private STRtree index = new STRtree();

    private double overlapTolerance = 0.0;

    private Envelope envelope = null;

    /**
     * Constructs a new intersector for a given set of {@link SegmentString}s.
     *
     * @param baseSegStrings the base segment strings to intersect
     */
    public MCIndexSegmentSetMutualIntersector(Collection baseSegStrings) {
        initBaseSegments(baseSegStrings);
    }

    public MCIndexSegmentSetMutualIntersector(Collection baseSegStrings, Envelope env) {
        this.envelope = env;
        initBaseSegments(baseSegStrings);
    }

    public MCIndexSegmentSetMutualIntersector(Collection baseSegStrings, double overlapTolerance) {
        initBaseSegments(baseSegStrings);
        this.overlapTolerance = overlapTolerance;
    }

    public SpatialIndex getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initBaseSegments(Collection<SegmentString> segStrings) {
        for (SegmentString ss : segStrings) {
            if (ss.size() == 0)
                continue;
            addToIndex(ss);
        }
        // build index to ensure thread-safety
        index.build();
    }

    private void addToIndex(SegmentString segStr) {
        List segChains = MonotoneChainBuilder.getChains(segStr.getCoordinates(), segStr);
        for (Iterator i = segChains.iterator(); i.hasNext(); ) {
            MonotoneChain mc = (MonotoneChain) i.next();
            if (envelope == null || envelope.intersects(mc.getEnvelope())) {
                index.insert(mc.getEnvelope(overlapTolerance), mc);
            }
        }
    }

    public void process(Collection segStrings, SegmentIntersector segInt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addToMonoChains(SegmentString segStr, List monoChains) {
        if (segStr.size() == 0)
            return;
        List segChains = MonotoneChainBuilder.getChains(segStr.getCoordinates(), segStr);
        for (Iterator i = segChains.iterator(); i.hasNext(); ) {
            MonotoneChain mc = (MonotoneChain) i.next();
            if (envelope == null || envelope.intersects(mc.getEnvelope())) {
                monoChains.add(mc);
            }
        }
    }

    private void intersectChains(List monoChains, SegmentIntersector segInt) {
        MonotoneChainOverlapAction overlapAction = new SegmentOverlapAction(segInt);
        for (Iterator i = monoChains.iterator(); i.hasNext(); ) {
            MonotoneChain queryChain = (MonotoneChain) i.next();
            Envelope queryEnv = queryChain.getEnvelope(overlapTolerance);
            List overlapChains = index.query(queryEnv);
            for (Iterator j = overlapChains.iterator(); j.hasNext(); ) {
                MonotoneChain testChain = (MonotoneChain) j.next();
                queryChain.computeOverlaps(testChain, overlapTolerance, overlapAction);
                if (segInt.isDone())
                    return;
            }
        }
    }

    public static class SegmentOverlapAction extends MonotoneChainOverlapAction {

        private SegmentIntersector si = null;

        public SegmentOverlapAction(SegmentIntersector si) {
            this.si = si;
        }

        public void overlap(MonotoneChain mc1, int start1, MonotoneChain mc2, int start2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
