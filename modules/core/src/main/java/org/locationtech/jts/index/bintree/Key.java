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

import org.locationtech.jts.index.quadtree.DoubleBits;

/**
 * A Key is a unique identifier for a node in a tree.
 * It contains a lower-left point and a level number. The level number
 * is the power of two for the size of the node envelope
 *
 * @version 1.7
 */
public class Key {

    public static int computeLevel(Interval interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // the fields which make up the key
    private double pt = 0.0;

    private int level = 0;

    // auxiliary data which is derived from the key for use in computation
    private Interval interval;

    public Key(Interval interval) {
        computeKey(interval);
    }

    public double getPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Interval getInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeKey(Interval itemInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void computeInterval(int level, Interval itemInterval) {
        double size = DoubleBits.powerOf2(level);
        //double size = pow2.power(level);
        pt = Math.floor(itemInterval.getMin() / size) * size;
        interval.init(pt, pt + size);
    }
}
