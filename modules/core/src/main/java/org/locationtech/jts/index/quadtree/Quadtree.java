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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.index.ArrayListVisitor;
import org.locationtech.jts.index.ItemVisitor;
import org.locationtech.jts.index.SpatialIndex;

/**
 * A Quadtree is a spatial index structure for efficient range querying
 * of items bounded by 2D rectangles.
 * {@link Geometry}s can be indexed by using their
 * {@link Envelope}s.
 * Any type of Object can also be indexed as
 * long as it has an extent that can be represented by an {@link Envelope}.
 * <p>
 * This Quadtree index provides a <b>primary filter</b>
 * for range rectangle queries.  The various query methods return a list of
 * all items which <i>may</i> intersect the query rectangle.  Note that
 * it may thus return items which do <b>not</b> in fact intersect the query rectangle.
 * A secondary filter is required to test for actual intersection
 * between the query rectangle and the envelope of each candidate item.
 * The secondary filter may be performed explicitly,
 * or it may be provided implicitly by subsequent operations executed on the items
 * (for instance, if the index query is followed by computing a spatial predicate
 * between the query geometry and tree items,
 * the envelope intersection check is performed automatically.
 * <p>
 * This implementation does not require specifying the extent of the inserted
 * items beforehand.  It will automatically expand to accommodate any extent
 * of dataset.
 * <p>
 * This data structure is also known as an <i>MX-CIF quadtree</i>
 * following the terminology of Samet and others.
 *
 * @version 1.7
 */
public class Quadtree implements SpatialIndex, Serializable {

    private static final long serialVersionUID = -7461163625812743604L;

    public static Envelope ensureExtent(Envelope itemEnv, double minExtent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Root root;

    /**
     * minExtent is the minimum envelope extent of all items
     * inserted into the tree so far. It is used as a heuristic value
     * to construct non-zero envelopes for features with zero X and/or Y extent.
     * Start with a non-zero extent, in case the first feature inserted has
     * a zero extent in both directions.  This value may be non-optimal, but
     * only one feature will be inserted with this value.
     */
    private double minExtent = 1.0;

    /**
     * Constructs a Quadtree with zero items.
     */
    public Quadtree() {
        root = new Root();
    }

    public int depth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(Envelope itemEnv, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(Envelope itemEnv, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
  public List OLDquery(Envelope searchEnv)
  {
    /**
     * the items that are matched are the items in quads which
     * overlap the search envelope
     */
    /*
    List foundItems = new ArrayList();
    root.addAllItemsFromOverlapping(searchEnv, foundItems);
    return foundItems;
  }
*/
    public List query(Envelope searchEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void query(Envelope searchEnv, ItemVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List queryAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void collectStats(Envelope itemEnv) {
        double delX = itemEnv.getWidth();
        if (delX < minExtent && delX > 0.0)
            minExtent = delX;
        double delY = itemEnv.getHeight();
        if (delY < minExtent && delY > 0.0)
            minExtent = delY;
    }

    Root getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
