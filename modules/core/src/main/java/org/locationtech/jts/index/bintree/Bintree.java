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
package org.locationtech.jts.index.bintree;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/**
 * An <code>BinTree</code> (or "Binary Interval Tree")
 * is a 1-dimensional version of a quadtree.
 * It indexes 1-dimensional intervals (which may
 * be the projection of 2-D objects on an axis).
 * It supports range searching
 * (where the range may be a single point).
 * This structure is dynamic -
 * new items can be added at any time,
 * and it will support deletion of items
 * (although this is not currently implemented).
 * <p>
 * This implementation does not require specifying the extent of the inserted
 * items beforehand.  It will automatically expand to accommodate any extent
 * of dataset.
 * <p>
 * The bintree structure is used to provide a primary filter
 * for interval queries.  The query() method returns a list of
 * all objects which <i>may</i> intersect the query interval.
 * Note that it may return objects which do not in fact intersect.
 * A secondary filter is required to test for exact intersection.
 * Of course, this secondary filter may consist of other tests besides
 * intersection, such as testing other kinds of spatial relationships.
 * <p>
 * This index is different to the Interval Tree of Edelsbrunner
 * or the Segment Tree of Bentley.
 *
 * @version 1.7
 */
public class Bintree {

    public static Interval ensureExtent(Interval itemInterval, double minExtent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Root root;

    /**
     *  Statistics
     *
     * minExtent is the minimum extent of all items
     * inserted into the tree so far. It is used as a heuristic value
     * to construct non-zero extents for features with zero extent.
     * Start with a non-zero extent, in case the first feature inserted has
     * a zero extent in both directions.  This value may be non-optimal, but
     * only one feature will be inserted with this value.
     */
    private double minExtent = 1.0;

    public Bintree() {
        root = new Root();
    }

    public int depth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(Interval itemInterval, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(Interval itemInterval, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List query(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List query(Interval interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void query(Interval interval, Collection foundItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void collectStats(Interval interval) {
        double del = interval.getWidth();
        if (del < minExtent && del > 0.0)
            minExtent = del;
    }
}
