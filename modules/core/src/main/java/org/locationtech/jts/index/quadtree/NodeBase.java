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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.index.ItemVisitor;

/**
 * The base class for nodes in a {@link Quadtree}.
 *
 * @version 1.7
 */
public abstract class NodeBase implements Serializable {

    //DEBUG private static int itemCount = 0;  // debugging
    public static int getSubnodeIndex(Envelope env, double centrex, double centrey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List items = Collections.synchronizedList(new ArrayList());

    /**
     * subquads are numbered as follows:
     * <pre>
     *  2 | 3
     *  --+--
     *  0 | 1
     * </pre>
     */
    protected Node[] subnode = new Node[4];

    public NodeBase() {
    }

    public List getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(Envelope itemEnv, Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrunable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //<<TODO:RENAME?>> Sounds like this method adds resultItems to items
    //(like List#addAll). Perhaps it should be renamed to "addAllItemsTo" [Jon Aquino]
    public List addAllItems(List resultItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract boolean isSearchMatch(Envelope searchEnv);

    public void addAllItemsFromOverlapping(Envelope searchEnv, List resultItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visit(Envelope searchEnv, ItemVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitItems(Envelope searchEnv, ItemVisitor visitor) {
        // would be nice to filter items based on search envelope, but can't until they contain an envelope
        synchronized (items) {
            for (int i = 0; i < items.size(); i++) {
                visitor.visitItem(items.get(i));
            }
        }
    }

    //<<TODO:RENAME?>> In Samet's terminology, I think what we're returning here is
    //actually level+1 rather than depth. (See p. 4 of his book) [Jon Aquino]
    int depth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int getNodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
