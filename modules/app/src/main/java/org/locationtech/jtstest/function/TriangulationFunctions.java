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
package org.locationtech.jtstest.function;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.triangulate.ConformingDelaunayTriangulationBuilder;
import org.locationtech.jts.triangulate.DelaunayTriangulationBuilder;
import org.locationtech.jts.triangulate.VertexTaggedGeometryDataMapper;
import org.locationtech.jts.triangulate.VoronoiDiagramBuilder;
import org.locationtech.jts.triangulate.quadedge.LocateFailureException;
import org.locationtech.jtstest.util.GeometryDataUtil;

public class TriangulationFunctions {

    private static final double TRIANGULATION_TOLERANCE = 0.0;

    public static Geometry delaunayEdges(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry delaunayTriangles(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry delaunayEdgesWithTolerance(Geometry geom, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry delaunayTrianglesWithTolerance(Geometry geom, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry delaunayTrianglesWithToleranceNoError(Geometry geom, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry voronoiDiagram(Geometry sitesGeom, Geometry clipGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry voronoiDiagramWithData(Geometry sitesGeom, Geometry clipGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry voronoiRelaxation(Geometry sitesGeom, Geometry clipGeom, int nIter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry centroids(Geometry polygons) {
        int npolys = polygons.getNumGeometries();
        Point[] centroids = new Point[npolys];
        for (int i = 0; i < npolys; i++) {
            centroids[i] = polygons.getGeometryN(i).getCentroid();
        }
        return polygons.getFactory().createMultiPoint(centroids);
    }

    public static Geometry conformingDelaunayEdges(Geometry sites, Geometry constraints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry conformingDelaunayEdgesWithTolerance(Geometry sites, Geometry constraints, double tol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry conformingDelaunayTriangles(Geometry sites, Geometry constraints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry conformingDelaunayTrianglesWithTolerance(Geometry sites, Geometry constraints, double tol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
