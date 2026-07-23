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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.util.Assert;

/**
 * A GraphComponent is the parent class for the objects'
 * that form a graph.  Each GraphComponent can carry a
 * Label.
 * @version 1.7
 */
abstract public class GraphComponent {

    protected Label label;

    /**
     * isInResult indicates if this component has already been included in the result
     */
    private boolean isInResult = false;

    private boolean isCovered = false;

    private boolean isCoveredSet = false;

    private boolean isVisited = false;

    public GraphComponent() {
    }

    public GraphComponent(Label label) {
        this.label = label;
    }

    public Label getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabel(Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInResult(boolean isInResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCovered(boolean isCovered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCovered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCoveredSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVisited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVisited(boolean isVisited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return a coordinate in this component (or null, if there are none)
     */
    abstract public Coordinate getCoordinate();

    /**
     * Compute the contribution to an IM for this component.
     *
     * @param im Intersection matrix
     */
    abstract protected void computeIM(IntersectionMatrix im);

    /**
     * An isolated component is one that does not intersect or touch any other
     * component.  This is the case if the label has valid locations for
     * only a single Geometry.
     *
     * @return true if this component is isolated
     */
    abstract public boolean isIsolated();

    public void updateIM(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
