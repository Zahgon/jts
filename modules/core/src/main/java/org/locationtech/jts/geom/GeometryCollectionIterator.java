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
package org.locationtech.jts.geom;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 *   Iterates over all {@link Geometry}s in a {@link Geometry},
 *   (which may be either a collection or an atomic geometry).
 *   The iteration sequence follows a pre-order, depth-first traversal of the
 *   structure of the <code>GeometryCollection</code>
 *   (which may be nested). The original <code>Geometry</code> object is
 *   returned as well (as the first object), as are all sub-collections and atomic elements.
 *   It is  simple to ignore the intermediate <code>GeometryCollection</code> objects if they are not
 *   needed.
 *
 * @version 1.7
 */
public class GeometryCollectionIterator implements Iterator {

    /**
     *  The <code>Geometry</code> being iterated over.
     */
    private Geometry parent;

    /**
     *  Indicates whether or not the first element
     *  (the root <code>GeometryCollection</code>) has been returned.
     */
    private boolean atStart;

    /**
     *  The number of <code>Geometry</code>s in the the <code>GeometryCollection</code>.
     */
    private int max;

    /**
     *  The index of the <code>Geometry</code> that will be returned when <code>next</code>
     *  is called.
     */
    private int index;

    /**
     *  The iterator over a nested <code>Geometry</code>, or <code>null</code>
     *  if this <code>GeometryCollectionIterator</code> is not currently iterating
     *  over a nested <code>GeometryCollection</code>.
     */
    private GeometryCollectionIterator subcollectionIterator;

    /**
     *   Constructs an iterator over the given <code>Geometry</code>.
     *
     * @param  parent  the geometry over which to iterate; also, the first
     *       element returned by the iterator.
     */
    public GeometryCollectionIterator(Geometry parent) {
        this.parent = parent;
        atStart = true;
        index = 0;
        max = parent.getNumGeometries();
    }

    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isAtomic(Geometry geom) {
        return !(geom instanceof GeometryCollection);
    }

    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
