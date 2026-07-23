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
package org.locationtech.jts.geomgraph;

import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Position;

/**
 * A Depth object records the topological depth of the sides
 * of an Edge for up to two Geometries.
 * @version 1.7
 */
public class Depth {

    private final static int NULL_VALUE = -1;

    public static int depthAtLocation(int location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int[][] depth = new int[2][3];

    public Depth() {
        // initialize depth array to a sentinel value
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                depth[i][j] = NULL_VALUE;
            }
        }
    }

    public int getDepth(int geomIndex, int posIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDepth(int geomIndex, int posIndex, int depthValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLocation(int geomIndex, int posIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(int geomIndex, int posIndex, int location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull(int geomIndex, int posIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Label lbl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDelta(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
