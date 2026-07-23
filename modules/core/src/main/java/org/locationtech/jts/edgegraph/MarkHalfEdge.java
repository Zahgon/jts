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
package org.locationtech.jts.edgegraph;

import org.locationtech.jts.geom.Coordinate;

/**
 * A {@link HalfEdge} which supports
 * marking edges with a boolean flag.
 * Useful for algorithms which perform graph traversals.
 *
 * @author Martin Davis
 */
public class MarkHalfEdge extends HalfEdge {

    public static boolean isMarked(HalfEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void mark(HalfEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setMark(HalfEdge e, boolean isMarked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setMarkBoth(HalfEdge e, boolean isMarked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void markBoth(HalfEdge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isMarked = false;

    /**
     * Creates a new marked edge.
     *
     * @param orig the coordinate of the edge origin
     */
    public MarkHalfEdge(Coordinate orig) {
        super(orig);
    }

    public boolean isMarked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMark(boolean isMarked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
