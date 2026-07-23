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
package org.locationtech.jts.geom.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryComponentFilter;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiLineString;

/**
 * Extracts all the 1-dimensional ({@link LineString}) components from a {@link Geometry}.
 * For polygonal geometries, this will extract all the component {@link LinearRing}s.
 * If desired, <code>LinearRing</code>s can be forced to be returned as <code>LineString</code>s.
 *
 * @version 1.7
 */
public class LinearComponentExtracter implements GeometryComponentFilter {

    public static Collection getLines(Collection geoms, Collection lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection getLines(Collection geoms, Collection lines, boolean forceToLineString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection getLines(Geometry geom, Collection lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection getLines(Geometry geom, Collection lines, boolean forceToLineString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List getLines(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List getLines(Geometry geom, boolean forceToLineString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getGeometry(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry getGeometry(Geometry geom, boolean forceToLineString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Collection lines;

    private boolean isForcedToLineString = false;

    /**
     * Constructs a LineExtracterFilter with a list in which to store LineStrings found.
     */
    public LinearComponentExtracter(Collection lines) {
        this.lines = lines;
    }

    /**
     * Constructs a LineExtracterFilter with a list in which to store LineStrings found.
     */
    public LinearComponentExtracter(Collection lines, boolean isForcedToLineString) {
        this.lines = lines;
        this.isForcedToLineString = isForcedToLineString;
    }

    public void setForceToLineString(boolean isForcedToLineString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filter(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
