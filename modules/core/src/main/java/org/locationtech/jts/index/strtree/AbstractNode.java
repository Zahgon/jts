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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.util.Assert;

/**
 * A node of an {@link AbstractSTRtree}. A node is one of:
 * <ul>
 * <li>empty
 * <li>an <i>interior node</i> containing child {@link AbstractNode}s
 * <li>a <i>leaf node</i> containing data items ({@link ItemBoundable}s).
 * </ul>
 * A node stores the bounds of its children, and its level within the index tree.
 *
 * @version 1.7
 */
public abstract class AbstractNode implements Boundable, Serializable {

    /**
     */
    private static final long serialVersionUID = 6493722185909573708L;

    private ArrayList childBoundables = new ArrayList();

    private Object bounds = null;

    private int level;

    /**
     * Default constructor required for serialization.
     */
    public AbstractNode() {
    }

    /**
     * Constructs an AbstractNode at the given level in the tree
     * @param level 0 if this node is a leaf, 1 if a parent of a leaf, and so on; the
     * root node will have the highest level
     */
    public AbstractNode(int level) {
        this.level = level;
    }

    public List getChildBoundables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a representation of space that encloses this Boundable,
     * preferably not much bigger than this Boundable's boundary yet fast to
     * test for intersection with the bounds of other Boundables. The class of
     * object returned depends on the subclass of AbstractSTRtree.
     *
     * @return an Envelope (for STRtrees), an Interval (for SIRtrees), or other
     *         object (for other subclasses of AbstractSTRtree)
     * @see AbstractSTRtree.IntersectsOp
     */
    protected abstract Object computeBounds();

    public Object getBounds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addChildBoundable(Boundable childBoundable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setChildBoundables(ArrayList childBoundables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
