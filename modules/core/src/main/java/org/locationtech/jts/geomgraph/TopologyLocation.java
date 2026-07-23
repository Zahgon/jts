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
 * A TopologyLocation is the labelling of a
 * GraphComponent's topological relationship to a single Geometry.
 * <p>
 * If the parent component is an area edge, each side and the edge itself
 * have a topological location.  These locations are named
 * <ul>
 * <li> ON: on the edge
 * <li> LEFT: left-hand side of the edge
 * <li> RIGHT: right-hand side
 * </ul>
 * If the parent component is a line edge or node, there is a single
 * topological relationship attribute, ON.
 * <p>
 * The possible values of a topological location are
 * {Location.NONE, Location.EXTERIOR, Location.BOUNDARY, Location.INTERIOR}
 * <p>
 * The labelling is stored in an array location[j] where
 * where j has the values ON, LEFT, RIGHT
 * @version 1.7
 */
public class TopologyLocation {

    int[] location;

    public TopologyLocation(int[] location) {
        init(location.length);
    }

    /**
     * Constructs a TopologyLocation specifying how points on, to the left of, and to the
     * right of some GraphComponent relate to some Geometry. Possible values for the
     * parameters are Location.NULL, Location.EXTERIOR, Location.BOUNDARY,
     * and Location.INTERIOR.
     * @see Location
     * @param on on position
     * @param left left position
     * @param right right position
     */
    public TopologyLocation(int on, int left, int right) {
        init(3);
        location[Position.ON] = on;
        location[Position.LEFT] = left;
        location[Position.RIGHT] = right;
    }

    public TopologyLocation(int on) {
        init(1);
        location[Position.ON] = on;
    }

    public TopologyLocation(TopologyLocation gl) {
        init(gl.location.length);
        if (gl != null) {
            for (int i = 0; i < location.length; i++) {
                location[i] = gl.location[i];
            }
        }
    }

    private void init(int size) {
        location = new int[size];
        setAllLocations(Location.NONE);
    }

    public int get(int posIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAnyNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEqualOnSide(TopologyLocation le, int locIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllLocations(int locValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllLocationsIfNull(int locValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocation(int locIndex, int locValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocation(int locValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getLocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocations(int on, int left, int right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allPositionsEqual(int loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void merge(TopologyLocation gl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
