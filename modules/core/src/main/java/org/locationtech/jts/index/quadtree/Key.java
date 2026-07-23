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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;

/**
 * A Key is a unique identifier for a node in a quadtree.
 * It contains a lower-left point and a level number. The level number
 * is the power of two for the size of the node envelope
 *
 * @version 1.7
 */
public class Key {

    public static int computeQuadLevel(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // the fields which make up the key
    private Coordinate pt = new Coordinate();

    private int level = 0;

    // auxiliary data which is derived from the key for use in computation
    private Envelope env = null;

    public Key(Envelope itemEnv) {
        computeKey(itemEnv);
    }

    public Coordinate getPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCentre() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeKey(Envelope itemEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void computeKey(int level, Envelope itemEnv) {
        double quadSize = DoubleBits.powerOf2(level);
        pt.x = Math.floor(itemEnv.getMinX() / quadSize) * quadSize;
        pt.y = Math.floor(itemEnv.getMinY() / quadSize) * quadSize;
        env.init(pt.x, pt.x + quadSize, pt.y, pt.y + quadSize);
    }
}
