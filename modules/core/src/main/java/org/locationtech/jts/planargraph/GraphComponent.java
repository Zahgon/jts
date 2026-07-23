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
package org.locationtech.jts.planargraph;

import java.util.Iterator;

/**
 * The base class for all graph component classes.
 * Maintains flags of use in generic graph algorithms.
 * Provides two flags:
 * <ul>
 * <li><b>marked</b> - typically this is used to indicate a state that persists
 * for the course of the graph's lifetime.  For instance, it can be
 * used to indicate that a component has been logically deleted from the graph.
 * <li><b>visited</b> - this is used to indicate that a component has been processed
 * or visited by an single graph algorithm.  For instance, a breadth-first traversal of the
 * graph might use this to indicate that a node has already been traversed.
 * The visited flag may be set and cleared many times during the lifetime of a graph.
 * </ul>
 *
 * <p>
 * Graph components support storing user context data.  This will typically be
 * used by client algorithms which use planar graphs.
 *
 * @version 1.7
 */
public abstract class GraphComponent {

    public static void setVisited(Iterator i, boolean visited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setMarked(Iterator i, boolean marked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GraphComponent getComponentWithVisitedState(Iterator i, boolean visitedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isMarked = false;

    protected boolean isVisited = false;

    private Object data;

    public GraphComponent() {
    }

    public boolean isVisited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVisited(boolean isVisited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMarked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMarked(boolean isMarked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContext(Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests whether this component has been removed from its containing graph
     *
     * @return <code>true</code> if this component is removed
     */
    public abstract boolean isRemoved();
}
