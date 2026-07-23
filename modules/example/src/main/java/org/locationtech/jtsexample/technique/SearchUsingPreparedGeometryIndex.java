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
package org.locationtech.jtsexample.technique;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.prep.PreparedGeometry;
import org.locationtech.jts.geom.prep.PreparedGeometryFactory;
import org.locationtech.jts.index.SpatialIndex;
import org.locationtech.jts.index.strtree.STRtree;
import org.locationtech.jts.util.Stopwatch;

/**
 * Demonstrates use of {@link PreparedGeometry}s in a spatial index
 * to optimize spatial search.
 *
 * The example creates a grid of circular polygons, packed into the 1 x 1 square.
 * This set of polygons is spatially indexed as PreparedGeometrys in an STRtree index.
 * A series of random points in the square is generated, and the index
 * is used to determine whether each point intersects any circles.
 * The fraction of points which intersect will approximate the
 * fraction of area covered by the circles.
 *
 * @version 1.12
 */
public class SearchUsingPreparedGeometryIndex {

    static GeometryFactory geomFact = new GeometryFactory();

    static final int MAX_ITER = 200000;

    static final int GRID_SIZE = 10;

    static final int POLYGON_SIZE = 100;

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int runIndexedQuery(PreparedGeometryIndex pgIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int runBruteForceQuery(Collection geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static double area(Collection geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List createCircleGrid(int gridSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry createCircle(Coordinate centre, double radius) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Point createRandomPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List findIntersecting(Collection targetGeoms, Geometry queryGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * A spatial index which indexes {@link PreparedGeometry}s
 * created from a set of {@link Geometry}s.
 * This can be used for efficient testing
 * for intersection with a series of target geomtries.
 *
 * @author Martin Davis
 */
class PreparedGeometryIndex {

    private SpatialIndex index = new STRtree();

    /**
     * Creates a new index
     */
    public PreparedGeometryIndex() {
    }

    public void insert(Collection geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List query(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List intersects(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
