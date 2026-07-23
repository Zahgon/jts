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
package org.locationtech.jts.util;

import java.util.ArrayList;

/**
 * A priority queue over a set of {@link Comparable} objects.
 *
 * @author Martin Davis
 * @deprecated
 */
public class PriorityQueue {

    // Number of elements in queue
    private int size;

    // The queue binary heap array
    private ArrayList items;

    /**
     * Creates a new empty priority queue
     */
    public PriorityQueue() {
        size = 0;
        items = new ArrayList();
        // create space for sentinel
        items.add(null);
    }

    public void add(Comparable x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Establish heap from an arbitrary arrangement of items.
     */
    /*
   private void buildHeap( ) {
   for( int i = currentSize / 2; i > 0; i-- )
   reorder( i );
   }
   */
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object poll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal method to percolate down in the heap.
     *
     * @param hole the index at which the percolate begins.
     */
    private void reorder(int hole) {
        int child;
        Object tmp = items.get(hole);
        for (; hole * 2 <= size; hole = child) {
            child = hole * 2;
            if (child != size && ((Comparable) items.get(child + 1)).compareTo(items.get(child)) < 0)
                child++;
            if (((Comparable) items.get(child)).compareTo(tmp) < 0)
                items.set(hole, items.get(child));
            else
                break;
        }
        items.set(hole, tmp);
    }
}
