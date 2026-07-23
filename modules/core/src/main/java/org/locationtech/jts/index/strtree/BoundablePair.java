/*
 * Copyright (c) 2016 Martin Davis.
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

import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import org.locationtech.jts.geom.Envelope;

/**
 * A pair of {@link Boundable}s, whose leaf items
 * support a distance metric between them.
 * Used to compute the distance between the members,
 * and to expand a member relative to the other
 * in order to produce new branches of the
 * Branch-and-Bound evaluation tree.
 * Provides an ordering based on the distance between the members,
 * which allows building a priority queue by minimum distance.
 *
 * @author Martin Davis
 */
class BoundablePair implements Comparable {

    private Boundable boundable1;

    private Boundable boundable2;

    private double distance;

    private ItemDistance itemDistance;

    //private double maxDistance = -1.0;
    public BoundablePair(Boundable boundable1, Boundable boundable2, ItemDistance itemDistance) {
        this.boundable1 = boundable1;
        this.boundable2 = boundable2;
        this.itemDistance = itemDistance;
        distance = distance();
    }

    public Boundable getBoundable(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double maximumDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the distance between the {@link Boundable}s in this pair.
     * The boundables are either composites or leaves.
     * If either is composite, the distance is computed as the minimum distance
     * between the bounds.
     * If both are leaves, the distance is computed by {@link #itemDistance(ItemBoundable, ItemBoundable)}.
     *
     * @return
     */
    private double distance() {
        // if items, compute exact distance
        if (isLeaves()) {
            return itemDistance.distance((ItemBoundable) boundable1, (ItemBoundable) boundable2);
        }
        // otherwise compute distance between bounds of boundables
        return ((Envelope) boundable1.getBounds()).distance(((Envelope) boundable2.getBounds()));
    }

    public double getDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLeaves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isComposite(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double area(Boundable b) {
        return ((Envelope) b.getBounds()).getArea();
    }

    public void expandToQueue(PriorityQueue priQ, double minDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void expand(Boundable bndComposite, Boundable bndOther, boolean isFlipped, PriorityQueue priQ, double minDistance) {
        List children = ((AbstractNode) bndComposite).getChildBoundables();
        for (Iterator i = children.iterator(); i.hasNext(); ) {
            Boundable child = (Boundable) i.next();
            BoundablePair bp;
            if (isFlipped) {
                bp = new BoundablePair(bndOther, child, itemDistance);
            } else {
                bp = new BoundablePair(child, bndOther, itemDistance);
            }
            // only add to queue if this pair might contain the closest points
            // MD - it's actually faster to construct the object rather than called distance(child, bndOther)!
            if (bp.getDistance() < minDistance) {
                priQ.add(bp);
            }
        }
    }
}
