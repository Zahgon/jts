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
package org.locationtech.jts.index.strtree;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.index.ItemVisitor;
import org.locationtech.jts.index.SpatialIndex;
import org.locationtech.jts.util.Assert;

/**
 * A query-only R-tree created using the Sort-Tile-Recursive (STR) algorithm.
 * For two-dimensional spatial data.
 * <P>
 * The STR packed R-tree is simple to implement and maximizes space
 * utilization; that is, as many leaves as possible are filled to capacity.
 * Overlap between nodes is far less than in a basic R-tree.
 * However, the index is semi-static; once the tree has been built
 * (which happens automatically upon the first query), items may
 * not be added.
 * Items may be removed from the tree using {@link #remove(Envelope, Object)}.
 * <P>
 * Described in: P. Rigaux, Michel Scholl and Agnes Voisard.
 * <i>Spatial Databases With Application To GIS</i>.
 * Morgan Kaufmann, San Francisco, 2002.
 * <p>
 * <b>Note that inserting items into a tree is not thread-safe.</b>
 * Inserting performed on more than one thread must be synchronized externally.
 * <p>
 * Querying a tree is thread-safe.
 * The building phase is done synchronously,
 * and querying is stateless.
 *
 * @version 1.7
 */
public class STRtree extends AbstractSTRtree implements SpatialIndex, Serializable {

    static final class STRtreeNode extends AbstractNode {

        STRtreeNode(int level) {
            super(level);
        }

        protected Object computeBounds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     */
    private static final long serialVersionUID = 259274702368956900L;

    private static Comparator xComparator = new Comparator() {

        public int compare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private static Comparator yComparator = new Comparator() {

        public int compare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private static double centreX(Envelope e) {
        return avg(e.getMinX(), e.getMaxX());
    }

    private static double centreY(Envelope e) {
        return avg(e.getMinY(), e.getMaxY());
    }

    private static double avg(double a, double b) {
        return (a + b) / 2d;
    }

    private static IntersectsOp intersectsOp = new IntersectsOp() {

        public boolean intersects(Object aBounds, Object bBounds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    protected List createParentBoundables(List childBoundables, int newLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List createParentBoundablesFromVerticalSlices(List[] verticalSlices, int newLevel) {
        Assert.isTrue(verticalSlices.length > 0);
        List parentBoundables = new ArrayList();
        for (int i = 0; i < verticalSlices.length; i++) {
            parentBoundables.addAll(createParentBoundablesFromVerticalSlice(verticalSlices[i], newLevel));
        }
        return parentBoundables;
    }

    protected List createParentBoundablesFromVerticalSlice(List childBoundables, int newLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List[] verticalSlices(List childBoundables, int sliceCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int DEFAULT_NODE_CAPACITY = 10;

    /**
     * Constructs an STRtree with the default node capacity.
     */
    public STRtree() {
        this(DEFAULT_NODE_CAPACITY);
    }

    /**
     * Constructs an STRtree with the given maximum number of child nodes that
     * a node may have.
     * <p>
     * The minimum recommended capacity setting is 4.
     */
    public STRtree(int nodeCapacity) {
        super(nodeCapacity);
    }

    /**
     * Constructs an STRtree with the given maximum number of child nodes that
     * a node may have, and the root that links to all other nodes
     * <p>
     * The minimum recommended capacity setting is 4.
     */
    public STRtree(int nodeCapacity, STRtreeNode root) {
        super(nodeCapacity, root);
    }

    /**
     * Constructs an STRtree with the given maximum number of child nodes that
     * a node may have, and all leaf nodes in the tree
     * <p>
     * The minimum recommended capacity setting is 4.
     */
    public STRtree(int nodeCapacity, ArrayList itemBoundables) {
        super(nodeCapacity, itemBoundables);
    }

    protected AbstractNode createNode(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IntersectsOp getIntersectsOp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(Envelope itemEnv, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List query(Envelope searchEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void query(Envelope searchEnv, ItemVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(Envelope itemEnv, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int depth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Comparator getComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] nearestNeighbour(ItemDistance itemDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object nearestNeighbour(Envelope env, Object item, ItemDistance itemDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] nearestNeighbour(STRtree tree, ItemDistance itemDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object[] nearestNeighbour(BoundablePair initBndPair) {
        double distanceLowerBound = Double.POSITIVE_INFINITY;
        BoundablePair minPair = null;
        // initialize search queue
        PriorityQueue priQ = new PriorityQueue();
        priQ.add(initBndPair);
        while (!priQ.isEmpty() && distanceLowerBound > 0.0) {
            // pop head of queue and expand one side of pair
            BoundablePair bndPair = (BoundablePair) priQ.poll();
            double pairDistance = bndPair.getDistance();
            /**
             * If the distance for the first pair in the queue
             * is >= current minimum distance, other nodes
             * in the queue must also have a greater distance.
             * So the current minDistance must be the true minimum,
             * and we are done.
             */
            if (pairDistance >= distanceLowerBound)
                break;
            /**
             * If the pair members are leaves
             * then their distance is the exact lower bound.
             * Update the distanceLowerBound to reflect this
             * (which must be smaller, due to the test
             * immediately prior to this).
             */
            if (bndPair.isLeaves()) {
                // assert: currentDistance < minimumDistanceFound
                distanceLowerBound = pairDistance;
                minPair = bndPair;
            } else {
                /**
                 * Otherwise, expand one side of the pair,
                 * and insert the expanded pairs into the queue.
                 * The choice of which side to expand is determined heuristically.
                 */
                bndPair.expandToQueue(priQ, distanceLowerBound);
            }
        }
        if (minPair == null)
            return null;
        // done - return items with min distance
        return new Object[] { ((ItemBoundable) minPair.getBoundable(0)).getItem(), ((ItemBoundable) minPair.getBoundable(1)).getItem() };
    }

    public boolean isWithinDistance(STRtree tree, ItemDistance itemDist, double maxDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Performs a withinDistance search on the tree node pairs.
     * This is a different search algorithm to nearest neighbour.
     * It can utilize the {@link BoundablePair#maximumDistance()} between
     * tree nodes to confirm if two internal nodes must
     * have items closer than the maxDistance,
     * and short-circuit the search.
     *
     * @param initBndPair the initial pair containing the tree root nodes
     * @param maxDistance the maximum distance to search for
     * @return true if two items lie within the given distance
     */
    private boolean isWithinDistance(BoundablePair initBndPair, double maxDistance) {
        double distanceUpperBound = Double.POSITIVE_INFINITY;
        // initialize search queue
        PriorityQueue priQ = new PriorityQueue();
        priQ.add(initBndPair);
        while (!priQ.isEmpty()) {
            // pop head of queue and expand one side of pair
            BoundablePair bndPair = (BoundablePair) priQ.poll();
            double pairDistance = bndPair.getDistance();
            /**
             * If the distance for the first pair in the queue
             * is > maxDistance, all other pairs
             * in the queue must have a greater distance as well.
             * So can conclude no items are within the distance
             * and terminate with result = false
             */
            if (pairDistance > maxDistance)
                return false;
            /**
             * If the maximum distance between the nodes
             * is less than the maxDistance,
             * than all items in the nodes must be
             * closer than the max distance.
             * Then can terminate with result = true.
             *
             * NOTE: using Envelope MinMaxDistance
             * would provide a tighter bound,
             * but not much performance improvement has been observed
             */
            if (bndPair.maximumDistance() <= maxDistance)
                return true;
            /**
             * If the pair items are leaves
             * then their actual distance is an upper bound.
             * Update the distanceUpperBound to reflect this
             */
            if (bndPair.isLeaves()) {
                // assert: currentDistance < minimumDistanceFound
                distanceUpperBound = pairDistance;
                /**
                 * If the items are closer than maxDistance
                 * can terminate with result = true.
                 */
                if (distanceUpperBound <= maxDistance)
                    return true;
            } else {
                /**
                 * Otherwise, expand one side of the pair,
                 * and insert the expanded pairs into the queue.
                 * The choice of which side to expand is determined heuristically.
                 */
                bndPair.expandToQueue(priQ, distanceUpperBound);
            }
        }
        return false;
    }

    public Object[] nearestNeighbour(Envelope env, Object item, ItemDistance itemDist, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object[] nearestNeighbourK(BoundablePair initBndPair, int k) {
        return nearestNeighbourK(initBndPair, Double.POSITIVE_INFINITY, k);
    }

    private Object[] nearestNeighbourK(BoundablePair initBndPair, double maxDistance, int k) {
        double distanceLowerBound = maxDistance;
        // initialize internal structures
        PriorityQueue priQ = new PriorityQueue();
        // initialize queue
        priQ.add(initBndPair);
        PriorityQueue kNearestNeighbors = new PriorityQueue();
        while (!priQ.isEmpty() && distanceLowerBound >= 0.0) {
            // pop head of queue and expand one side of pair
            BoundablePair bndPair = (BoundablePair) priQ.poll();
            double pairDistance = bndPair.getDistance();
            /**
             * If the distance for the first node in the queue
             * is >= the current maximum distance in the k queue , all other nodes
             * in the queue must also have a greater distance.
             * So the current minDistance must be the true minimum,
             * and we are done.
             */
            if (pairDistance >= distanceLowerBound) {
                break;
            }
            /**
             * If the pair members are leaves
             * then their distance is the exact lower bound.
             * Update the distanceLowerBound to reflect this
             * (which must be smaller, due to the test
             * immediately prior to this).
             */
            if (bndPair.isLeaves()) {
                // assert: currentDistance < minimumDistanceFound
                if (kNearestNeighbors.size() < k) {
                    kNearestNeighbors.add(bndPair);
                } else {
                    BoundablePair bp1 = (BoundablePair) kNearestNeighbors.peek();
                    if (bp1.getDistance() > pairDistance) {
                        kNearestNeighbors.poll();
                        kNearestNeighbors.add(bndPair);
                    }
                    /*
    		   * minDistance should be the farthest point in the K nearest neighbor queue.
    		   */
                    BoundablePair bp2 = (BoundablePair) kNearestNeighbors.peek();
                    distanceLowerBound = bp2.getDistance();
                }
            } else {
                /**
                 * Otherwise, expand one side of the pair,
                 * (the choice of which side to expand is heuristically determined)
                 * and insert the new expanded pairs into the queue
                 */
                bndPair.expandToQueue(priQ, distanceLowerBound);
            }
        }
        // done - return items with min distance
        return getItems(kNearestNeighbors);
    }

    private static Object[] getItems(PriorityQueue kNearestNeighbors) {
        /**
         * Iterate the K Nearest Neighbour Queue and retrieve the item from each BoundablePair
         * in this queue
         */
        Object[] items = new Object[kNearestNeighbors.size()];
        int count = 0;
        while (!kNearestNeighbors.isEmpty()) {
            BoundablePair bp = (BoundablePair) kNearestNeighbors.poll();
            items[count] = ((ItemBoundable) bp.getBoundable(0)).getItem();
            count++;
        }
        return items;
    }
}
