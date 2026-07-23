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
package org.locationtech.jtstest.testbuilder.geom;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.io.WKTWriter;

/**
 * Models the location of a point on a Geometry
 *
 * @author Martin Davis
 */
public class GeometryLocation {

    /**
     * The top-level geometry containing the location
     */
    private Geometry parent;

    /**
     * The Geometry component containing the location
     */
    private Geometry component;

    /**
     * The path of indexes to the component containing the location
     */
    private int[] componentPath;

    /**
     * The index of the vertex or segment the location occurs on
     */
    private int index;

    /**
     * Indicates whether this location is a vertex of the geometry
     */
    private boolean isVertex = true;

    /**
     * The actual coordinate for the location
     */
    private Coordinate pt;

    public GeometryLocation(Geometry parent, Geometry component, int[] componentPath) {
        this.parent = parent;
        this.component = component;
        this.componentPath = componentPath;
    }

    public GeometryLocation(Geometry parent, Geometry component, int index, Coordinate pt) {
        this.parent = parent;
        this.component = component;
        this.index = index;
        this.pt = pt;
    }

    public GeometryLocation(Geometry parent, Geometry component, int segmentIndex, boolean isVertex, Coordinate pt) {
        this.parent = parent;
        this.component = component;
        this.index = segmentIndex;
        this.isVertex = isVertex;
        this.pt = pt;
    }

    public GeometryLocation(Geometry parent, Geometry component, int[] componentPath, int segmentIndex, boolean isVertex, Coordinate pt) {
        this.parent = parent;
        this.component = component;
        this.componentPath = componentPath;
        this.index = segmentIndex;
        this.isVertex = isVertex;
        this.pt = pt;
    }

    public Geometry getComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry insert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry delete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String pathString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toFacetString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
