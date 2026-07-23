/*
 * Copyright (c) 2021 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.triangulate.polygon;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.util.PolygonExtracter;
import org.locationtech.jts.triangulate.tri.Tri;
import org.locationtech.jts.triangulate.tri.TriangulationBuilder;

/**
 * Computes the Constrained Delaunay Triangulation of polygons.
 * The Constrained Delaunay Triangulation of a polygon is a set of triangles
 * covering the polygon, with the maximum total interior angle over all
 * possible triangulations.  It provides the "best quality" triangulation
 * of the polygon.
 * <p>
 * Holes are supported.
 */
public class ConstrainedDelaunayTriangulator {

    public static Geometry triangulate(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final GeometryFactory geomFact;

    private final Geometry inputGeom;

    private List<Tri> triList;

    /**
     * Constructs a new Constrained Delaunay triangulator.
     *
     * @param inputGeom the input geometry
     */
    public ConstrainedDelaunayTriangulator(Geometry inputGeom) {
        geomFact = inputGeom.getFactory();
        this.inputGeom = inputGeom;
    }

    public Geometry getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Tri> getTriangles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void compute() {
        if (triList != null)
            return;
        List<Polygon> polys = PolygonExtracter.getPolygons(inputGeom);
        triList = new ArrayList<Tri>();
        for (Polygon poly : polys) {
            List<Tri> polyTriList = triangulatePolygon(poly);
            triList.addAll(polyTriList);
        }
    }

    List<Tri> triangulatePolygon(Polygon poly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
