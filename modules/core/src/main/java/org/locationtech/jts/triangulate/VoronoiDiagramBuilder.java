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
import java.util.Collection;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.triangulate.quadedge.QuadEdgeSubdivision;

/**
 * A utility class which creates Voronoi Diagrams
 * from collections of points.
 * The diagram is returned as a {@link GeometryCollection} of {@link Polygon}s
 * representing the faces of the Voronoi diagram.
 * The faces are clipped to the larger of:
 * <ul>
 * <li> an envelope supplied by {@link #setClipEnvelope(Envelope)}
 * <li> an envelope determined by the input sites
 * </ul>
 * The <tt>userData</tt> attribute of each face <tt>Polygon</tt> is set to
 * the <tt>Coordinate</tt>  of the corresponding input site.
 * This allows using a <tt>Map</tt> to link faces to data associated with sites.
 *
 * @author Martin Davis
 */
public class VoronoiDiagramBuilder {

    private Collection siteCoords;

    private double tolerance = 0.0;

    private QuadEdgeSubdivision subdiv = null;

    private Envelope clipEnv = null;

    private Envelope diagramEnv = null;

    /**
     * Creates a new Voronoi diagram builder.
     */
    public VoronoiDiagramBuilder() {
    }

    public void setSites(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSites(Collection coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClipEnvelope(Envelope clipEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTolerance(double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void create() {
        if (subdiv != null)
            return;
        diagramEnv = clipEnv;
        if (diagramEnv == null) {
            /**
             * If no user-provided clip envelope,
             * use one which encloses all the sites,
             * with a 50% buffer around the edges.
             */
            diagramEnv = DelaunayTriangulationBuilder.envelope(siteCoords);
            // add a 50% buffer around the sites envelope
            double expandBy = diagramEnv.getDiameter();
            diagramEnv.expandBy(expandBy);
        }
        List vertices = DelaunayTriangulationBuilder.toVertices(siteCoords);
        subdiv = new QuadEdgeSubdivision(diagramEnv, tolerance);
        IncrementalDelaunayTriangulator triangulator = new IncrementalDelaunayTriangulator(subdiv);
        /**
         * Avoid creating very narrow triangles along triangulation boundary.
         * These otherwise can cause malformed Voronoi cells.
         */
        triangulator.forceConvex(false);
        triangulator.insertSites(vertices);
    }

    public QuadEdgeSubdivision getSubdivision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getDiagram(GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry clipGeometryCollection(Geometry geom, Envelope clipEnv) {
        Geometry clipPoly = geom.getFactory().toGeometry(clipEnv);
        List clipped = new ArrayList();
        for (int i = 0; i < geom.getNumGeometries(); i++) {
            Geometry g = geom.getGeometryN(i);
            Geometry result = null;
            // don't clip unless necessary
            if (clipEnv.contains(g.getEnvelopeInternal()))
                result = g;
            else if (clipEnv.intersects(g.getEnvelopeInternal())) {
                result = clipPoly.intersection(g);
                // keep vertex key info
                result.setUserData(g.getUserData());
            }
            if (result != null && !result.isEmpty()) {
                clipped.add(result);
            }
        }
        return geom.getFactory().createGeometryCollection(GeometryFactory.toGeometryArray(clipped));
    }
}
