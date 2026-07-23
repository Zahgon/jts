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

import java.util.Collection;
import java.util.Iterator;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.triangulate.quadedge.LocateFailureException;
import org.locationtech.jts.triangulate.quadedge.QuadEdge;
import org.locationtech.jts.triangulate.quadedge.QuadEdgeSubdivision;
import org.locationtech.jts.triangulate.quadedge.Vertex;

/**
 * Computes a Delaunay Triangulation of a set of {@link Vertex}es, using an
 * incremental insertion algorithm.
 *
 * @author Martin Davis
 * @version 1.0
 */
public class IncrementalDelaunayTriangulator {

    private QuadEdgeSubdivision subdiv;

    private boolean isUsingTolerance = false;

    private boolean isForceConvex = true;

    /**
     * Creates a new triangulator using the given {@link QuadEdgeSubdivision}.
     * The triangulator uses the tolerance of the supplied subdivision.
     *
     * @param subdiv
     *          a subdivision in which to build the TIN
     */
    public IncrementalDelaunayTriangulator(QuadEdgeSubdivision subdiv) {
        this.subdiv = subdiv;
        isUsingTolerance = subdiv.getTolerance() > 0.0;
    }

    public void forceConvex(boolean isForceConvex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insertSites(Collection vertices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuadEdge insertSite(Vertex v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests if a edge touching a frame vertex
     * creates a concavity in the triangulation boundary.
     *
     * @param e the edge to test
     * @return true if the triangulation boundary is concave at the edge
     */
    private boolean isConcaveBoundary(QuadEdge e) {
        if (subdiv.isFrameVertex(e.dest())) {
            return isConcaveAtOrigin(e);
        }
        if (subdiv.isFrameVertex(e.orig())) {
            return isConcaveAtOrigin(e.sym());
        }
        return false;
    }

    /**
     * Tests if the quadrilateral surrounding an edge is concave at the edge origin.
     * Used to determine if the triangulation boundary has a concavity.
     * @param e
     * @return
     */
    private static boolean isConcaveAtOrigin(QuadEdge e) {
        Coordinate p = e.orig().getCoordinate();
        Coordinate pp = e.oPrev().dest().getCoordinate();
        Coordinate pn = e.oNext().dest().getCoordinate();
        boolean isConcave = Orientation.COUNTERCLOCKWISE == Orientation.index(pp, pn, p);
        return isConcave;
    }

    /**
     * Edges whose adjacent triangles contain
     * a frame vertex and the inserted vertex must not be flipped.
     *
     * @param e the edge to test
     * @param vInsert the inserted vertex
     * @return true if the edge is between the frame and inserted vertex
     */
    private boolean isBetweenFrameAndInserted(QuadEdge e, Vertex vInsert) {
        Vertex v1 = e.oNext().dest();
        Vertex v2 = e.oPrev().dest();
        return (v1 == vInsert && subdiv.isFrameVertex(v2)) || (v2 == vInsert && subdiv.isFrameVertex(v1));
    }
}
