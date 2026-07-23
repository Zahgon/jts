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

import org.locationtech.jts.util.Assert;

/**
 * A node of a {@link Bintree}.
 *
 * @version 1.7
 */
public class Node extends NodeBase {

    public static Node createNode(Interval itemInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Node createExpanded(Node node, Interval addInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Interval interval;

    private double centre;

    private int level;

    public Node(Interval interval, int level) {
        this.interval = interval;
        this.level = level;
        centre = (interval.getMin() + interval.getMax()) / 2;
    }

    public Interval getInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isSearchMatch(Interval itemInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node getNode(Interval searchInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeBase find(Interval searchInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void insert(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get the subnode for the index.
     * If it doesn't exist, create it
     */
    private Node getSubnode(int index) {
        if (subnode[index] == null) {
            subnode[index] = createSubnode(index);
        }
        return subnode[index];
    }

    private Node createSubnode(int index) {
        // create a new subnode in the appropriate interval
        double min = 0.0;
        double max = 0.0;
        switch(index) {
            case 0:
                min = interval.getMin();
                max = centre;
                break;
            case 1:
                min = centre;
                max = interval.getMax();
                break;
        }
        Interval subInt = new Interval(min, max);
        Node node = new Node(subInt, level - 1);
        return node;
    }
}
