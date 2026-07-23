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

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * One-dimensional version of an STR-packed R-tree. SIR stands for
 * "Sort-Interval-Recursive". STR-packed R-trees are described in:
 * P. Rigaux, Michel Scholl and Agnes Voisard. Spatial Databases With
 * Application To GIS. Morgan Kaufmann, San Francisco, 2002.
 * <p>
 * This class is thread-safe.  Building the tree is synchronized,
 * and querying is stateless.
 *
 * @see STRtree
 *
 * @version 1.7
 */
public class SIRtree extends AbstractSTRtree {

    private Comparator comparator = new Comparator() {

        public int compare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private IntersectsOp intersectsOp = new IntersectsOp() {

        public boolean intersects(Object aBounds, Object bBounds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     * Constructs an SIRtree with the default node capacity.
     */
    public SIRtree() {
        this(10);
    }

    /**
     * Constructs an SIRtree with the given maximum number of child nodes that
     * a node may have
     */
    public SIRtree(int nodeCapacity) {
        super(nodeCapacity);
    }

    protected AbstractNode createNode(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(double x1, double x2, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List query(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List query(double x1, double x2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IntersectsOp getIntersectsOp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Comparator getComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
