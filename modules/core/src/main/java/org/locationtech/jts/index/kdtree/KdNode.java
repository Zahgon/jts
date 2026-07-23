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
package org.locationtech.jts.index.kdtree;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;

/**
 * A node of a {@link KdTree}, which represents one or more points in the same location.
 *
 * @author dskea
 */
public class KdNode {

    private Coordinate p = null;

    private Object data;

    private KdNode left;

    private KdNode right;

    private int count;

    /**
     * Creates a new KdNode.
     *
     * @param _x coordinate of point
     * @param _y coordinate of point
     * @param data a data objects to associate with this node
     */
    public KdNode(double _x, double _y, Object data) {
        p = new Coordinate(_x, _y);
        left = null;
        right = null;
        count = 1;
        this.data = data;
    }

    /**
     * Creates a new KdNode.
     *
     * @param p point location of new node
     * @param data a data objects to associate with this node
     */
    public KdNode(Coordinate p, Object data) {
        this.p = new Coordinate(p);
        left = null;
        right = null;
        count = 1;
        this.data = data;
    }

    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double splitValue(boolean isSplitOnX) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KdNode getLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KdNode getRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Increments counts of points at this location
    void increment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRepeated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Sets left node value
    void setLeft(KdNode _left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Sets right node value
    void setRight(KdNode _right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isRangeOverLeft(boolean isSplitOnX, Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isRangeOverRight(boolean isSplitOnX, Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isPointOnLeft(boolean isSplitOnX, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
