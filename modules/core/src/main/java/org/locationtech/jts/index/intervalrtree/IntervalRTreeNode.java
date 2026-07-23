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
package org.locationtech.jts.index.intervalrtree;

import java.util.Comparator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.index.ItemVisitor;
import org.locationtech.jts.io.WKTWriter;

public abstract class IntervalRTreeNode {

    protected double min = Double.POSITIVE_INFINITY;

    protected double max = Double.NEGATIVE_INFINITY;

    public double getMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void query(double queryMin, double queryMax, ItemVisitor visitor);

    protected boolean intersects(double queryMin, double queryMax) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class NodeComparator implements Comparator {

        public int compare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
