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

import java.util.Arrays;
import java.util.Comparator;

/**
 * A data structure that represents a partition of a set
 * into disjoint subsets, and allows merging subsets.
 * Set items are represented by integer indices
 * (which will typically be an index into an array
 * of the objects actually being partitioned).
 * Initially each item is in its own subset.
 * Client code can merge subsets of items as required for the
 * algorithm being performed (e.g. set partitioning or clustering).
 * The current partitioning can be computed at any time,
 * and subset items accessed
 * using the {@link Subsets} accessor.
 * <p>
 * See the Wikipedia article on
 *  <a href='https://en.wikipedia.org/wiki/Disjoint-set_data_structure'>disjoint set data structures</a>.
 *
 * @author Martin Davis
 */
public class DisjointSets {

    private int[] parent;

    private int[] setSize;

    private int numSets;

    /**
     * Creates a new set containing a given number of items.
     *
     * @param size the number of items contained in the set
     */
    public DisjointSets(int size) {
        parent = arrayOfIndex(size);
        setSize = arrayOfValue(size, 1);
        numSets = size;
    }

    public boolean isInSameSubset(int i, int j) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void merge(int i, int j) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int findRoot(int i) {
        // find set root
        int root = i;
        while (parent[root] != root) {
            // do path compression by halving
            parent[root] = parent[parent[root]];
            root = parent[root];
        }
        return root;
    }

    public Subsets subsets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Integer[] itemsSortedBySubset() {
        // can only use comparator on Integer array
        Integer[] itemsSort = arrayOfIntegerIndex(parent.length);
        // sort items by their subset root
        Arrays.sort(itemsSort, new Comparator<Integer>() {

            @Override
            public int compare(Integer i1, Integer i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        return itemsSort;
    }

    private static int[] arrayOfIndex(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        return arr;
    }

    private static Integer[] arrayOfIntegerIndex(int size) {
        Integer[] arr = new Integer[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        return arr;
    }

    private static int[] arrayOfValue(int size, int val) {
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = val;
        }
        return arr;
    }

    /**
     * A representation of a partition of a set of items into disjoint subsets.
     * It provides accessors for the number of subsets,
     * the size of each subset, and the items of each subset.
     * <p>
     * The item indices in each subset are sorted.
     * This means that the item ordering is stable; that is,
     * the items have the same order they did in the original set.
     */
    public class Subsets {

        private Integer[] item;

        private int[] size;

        private int[] start;

        Subsets() {
            this.item = null;
            this.size = new int[0];
            this.start = null;
        }

        Subsets(Integer[] item, int[] size, int[] start) {
            this.item = item;
            this.size = size;
            this.start = start;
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
    }
}
