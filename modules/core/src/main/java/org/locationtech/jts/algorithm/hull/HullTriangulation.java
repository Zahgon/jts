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
package org.locationtech.jts.algorithm.hull;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Triangle;
import org.locationtech.jts.operation.overlayng.CoverageUnion;
import org.locationtech.jts.triangulate.DelaunayTriangulationBuilder;
import org.locationtech.jts.triangulate.quadedge.QuadEdge;
import org.locationtech.jts.triangulate.quadedge.QuadEdgeSubdivision;
import org.locationtech.jts.triangulate.quadedge.TriangleVisitor;
import org.locationtech.jts.triangulate.tri.Tri;
import org.locationtech.jts.triangulate.tri.TriangulationBuilder;
import org.locationtech.jts.util.Assert;

/**
 * Functions to operate on triangulations represented as
 * lists of {@link HullTri}s.
 *
 * @author mdavis
 */
class HullTriangulation {

    public static List<HullTri> createDelaunayTriangulation(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<HullTri> toTris(QuadEdgeSubdivision subdiv) {
        HullTriVisitor visitor = new HullTriVisitor();
        subdiv.visitTriangles(visitor, false);
        List<HullTri> triList = visitor.getTriangles();
        TriangulationBuilder.build(triList);
        return triList;
    }

    private static class HullTriVisitor implements TriangleVisitor {

        private List<HullTri> triList = new ArrayList<HullTri>();

        public HullTriVisitor() {
        }

        public void visit(QuadEdge[] triEdges) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<HullTri> getTriangles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Geometry union(List<? extends Tri> triList, GeometryFactory geomFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry traceBoundaryPolygon(List<HullTri> triList, GeometryFactory geomFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts the coordinates of the edges along the boundary of a triangulation,
     * by tracing CW around the border triangles.
     * Assumption: there are at least 2 tris, they are connected,
     * and there are no holes.
     * So each tri has at least one non-boundary edge, and there is only one boundary.
     *
     * @param triList the triangulation
     * @return the points in the boundary of the triangulation
     */
    private static Coordinate[] traceBoundary(List<HullTri> triList) {
        HullTri triStart = findBorderTri(triList);
        CoordinateList coordList = new CoordinateList();
        HullTri tri = triStart;
        do {
            int boundaryIndex = tri.boundaryIndexCCW();
            //-- add border vertex
            coordList.add(tri.getCoordinate(boundaryIndex).copy(), false);
            int nextIndex = Tri.next(boundaryIndex);
            //-- if next edge is also on boundary, add it and move to next
            if (tri.isBoundary(nextIndex)) {
                coordList.add(tri.getCoordinate(nextIndex).copy(), false);
                boundaryIndex = nextIndex;
            }
            //-- find next border tri CCW around non-boundary edge
            tri = nextBorderTri(tri);
        } while (tri != triStart);
        coordList.closeRing();
        return coordList.toCoordinateArray();
    }

    private static HullTri findBorderTri(List<HullTri> triList) {
        for (HullTri tri : triList) {
            if (tri.isBorder())
                return tri;
        }
        Assert.shouldNeverReachHere("No border triangles found");
        return null;
    }

    public static HullTri nextBorderTri(HullTri triStart) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
