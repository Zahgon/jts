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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * The base class for nodes in a {@link Bintree}.
 *
 * @version 1.7
 */
public abstract class NodeBase {

    public static int getSubnodeIndex(Interval interval, double centre) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List items = new ArrayList();

    /**
     * subnodes are numbered as follows:
     *
     *  0 | 1
     */
    protected Node[] subnode = new Node[2];

    public NodeBase() {
    }

    public List getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List addAllItems(List items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract boolean isSearchMatch(Interval interval);

    public void addAllItemsFromOverlapping(Interval interval, Collection resultItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(Interval itemInterval, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrunable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int depth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
