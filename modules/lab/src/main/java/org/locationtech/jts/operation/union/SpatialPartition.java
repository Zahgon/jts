/*
 * Copyright (c) 2021 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.union;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.index.ItemVisitor;
import org.locationtech.jts.index.strtree.STRtree;
import org.locationtech.jts.operation.union.DisjointSets.Subsets;

/**
 * Computes a partition of a set of geometries into disjoint subsets,
 * based on a provided equivalence {@link EquivalenceRelation}.
 * Uses a spatial index for efficient processing.
 *
 * @author mdavis
 */
public class SpatialPartition {

    /**
     * An interface for a function to compute an equivalence relation.
     * An equivalence relation must be symmetric, reflexive and transitive.
     * Examples are <code>intersects</code> or <code>withinDistance</code>.
     */
    public interface EquivalenceRelation {

        /**
         * Tests whether two geometry items are equivalent to each other under the relation.
         *
         * @param i the index of a geometry
         * @param j the index of another geometry
         * @return true if the geometry items are equivalent
         */
        boolean isEquivalent(int i, int j);
    }

    private Subsets sets;

    private Geometry[] geoms;

    public SpatialPartition(Geometry[] geoms, EquivalenceRelation rel) {
        this.geoms = geoms;
        sets = build(geoms, rel);
    }

    public int getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSize(int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getItem(int s, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry(int s, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Subsets build(Geometry[] geoms, EquivalenceRelation rel) {
        STRtree index = createIndex(geoms);
        DisjointSets dset = new DisjointSets(geoms.length);
        //--- partition the geometries
        for (int i = 0; i < geoms.length; i++) {
            final int queryIndex = i;
            Geometry queryGeom = geoms[i];
            // TODO: allow expanding query env to account for distance-based relations
            index.query(queryGeom.getEnvelopeInternal(), new ItemVisitor() {

                @Override
                public void visitItem(Object item) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
        }
        return dset.subsets();
    }

    private STRtree createIndex(Geometry[] geoms) {
        STRtree index = new STRtree();
        for (int i = 0; i < geoms.length; i++) {
            index.insert(geoms[i].getEnvelopeInternal(), new Integer(i));
        }
        return index;
    }
}
