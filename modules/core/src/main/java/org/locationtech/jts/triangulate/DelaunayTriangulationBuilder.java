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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.triangulate.quadedge.QuadEdgeSubdivision;
import org.locationtech.jts.triangulate.quadedge.Vertex;

/**
 * A utility class which creates Delaunay Triangulations
 * from collections of points and extract the resulting
 * triangulation edges or triangles as geometries.
 *
 * @author Martin Davis
 */
public class DelaunayTriangulationBuilder {

    public static CoordinateList extractUniqueCoordinates(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoordinateList unique(Coordinate[] coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List toVertices(Collection coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Envelope envelope(Collection coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Collection siteCoords;

    private double tolerance = 0.0;

    private QuadEdgeSubdivision subdiv = null;

    /**
     * Creates a new triangulation builder.
     */
    public DelaunayTriangulationBuilder() {
    }

    public void setSites(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSites(Collection coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTolerance(double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void create() {
        if (subdiv != null)
            return;
        Envelope siteEnv = envelope(siteCoords);
        List vertices = toVertices(siteCoords);
        subdiv = new QuadEdgeSubdivision(siteEnv, tolerance);
        IncrementalDelaunayTriangulator triangulator = new IncrementalDelaunayTriangulator(subdiv);
        triangulator.insertSites(vertices);
    }

    public QuadEdgeSubdivision getSubdivision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getEdges(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getTriangles(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
