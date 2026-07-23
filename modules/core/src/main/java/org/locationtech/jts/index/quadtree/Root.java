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
package org.locationtech.jts.index.quadtree;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.util.Assert;

/**
 * QuadRoot is the root of a single Quadtree.  It is centred at the origin,
 * and does not have a defined extent.
 *
 * @version 1.7
 */
public class Root extends NodeBase {

    // the singleton root quad is centred at the origin.
    private static final Coordinate origin = new Coordinate(0.0, 0.0);

    public Root() {
    }

    public void insert(Envelope itemEnv, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * insert an item which is known to be contained in the tree rooted at
     * the given QuadNode root.  Lower levels of the tree will be created
     * if necessary to hold the item.
     */
    private void insertContained(Node tree, Envelope itemEnv, Object item) {
        Assert.isTrue(tree.getEnvelope().contains(itemEnv));
        /**
         * Do NOT create a new quad for zero-area envelopes - this would lead
         * to infinite recursion. Instead, use a heuristic of simply returning
         * the smallest existing quad containing the query
         */
        boolean isZeroX = IntervalSize.isZeroWidth(itemEnv.getMinX(), itemEnv.getMaxX());
        boolean isZeroY = IntervalSize.isZeroWidth(itemEnv.getMinY(), itemEnv.getMaxY());
        NodeBase node;
        if (isZeroX || isZeroY)
            node = tree.find(itemEnv);
        else
            node = tree.getNode(itemEnv);
        node.add(item);
    }

    protected boolean isSearchMatch(Envelope searchEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
