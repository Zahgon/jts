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
package org.locationtech.jts.triangulate;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.triangulate.quadedge.Vertex;

/**
 * A vertex in a Constrained Delaunay Triangulation.
 * The vertex may or may not lie on a constraint.
 * If it does it may carry extra information about the original constraint.
 *
 * @author Martin Davis
 */
public class ConstraintVertex extends Vertex {

    private boolean isOnConstraint;

    private Object constraint = null;

    /**
     * Creates a new constraint vertex
     *
     * @param p the location of the vertex
     */
    public ConstraintVertex(Coordinate p) {
        super(p);
    }

    public void setOnConstraint(boolean isOnConstraint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnConstraint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConstraint(Object constraint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getConstraint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void merge(ConstraintVertex other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
