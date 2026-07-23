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
package org.locationtech.jtstest.testbuilder.topostretch;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateFilter;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.util.LinearComponentExtracter;

/**
 * Stretches the vertices and segments of a @link Geometry}
 * to make the topology more visible.
 *
 * @author Martin Davis
 */
public class TopologyStretcher {

    private double stretchDistance = 0.1;

    private Geometry[] inputGeoms;

    private List[] modifiedCoords;

    public TopologyStretcher(Geometry g) {
        inputGeoms = new Geometry[1];
        inputGeoms[0] = g;
    }

    public TopologyStretcher(Geometry g1, Geometry g2) {
        inputGeoms = new Geometry[2];
        inputGeoms[0] = g1;
        inputGeoms[1] = g2;
    }

    public int numVerticesInMask(Envelope mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry[] stretch(double nearnessTol, double stretchDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry[] stretch(double nearnessTol, double stretchDistance, Envelope mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List[] getModifiedCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List extractLineStrings(Geometry[] geom, Envelope mask) {
        List lines = new ArrayList();
        LinearComponentExtracter lineExtracter = new LinearComponentExtracter(lines);
        for (int i = 0; i < geom.length; i++) {
            if (geom[i] == null)
                continue;
            if (mask != null && !mask.intersects(geom[i].getEnvelopeInternal()))
                continue;
            geom[i].apply(lineExtracter);
        }
        if (mask != null) {
            List masked = new ArrayList();
            for (Iterator i = lines.iterator(); i.hasNext(); ) {
                LineString line = (LineString) i.next();
                if (mask.intersects(line.getEnvelopeInternal()))
                    masked.add(line);
            }
            return masked;
        }
        return lines;
    }

    private Coordinate[] extractPoints(Geometry[] geom, Envelope mask) {
        List<Coordinate> ptsList = new ArrayList<Coordinate>();
        for (int i = 0; i < geom.length; i++) {
            if (geom[i] == null)
                continue;
            if (mask != null && !mask.intersects(geom[i].getEnvelopeInternal()))
                continue;
            Coordinate[] geomPts = geom[i].getCoordinates();
            for (int j = 0; j < geomPts.length; j++) {
                Coordinate p = geomPts[j];
                if (mask == null || mask.contains(p))
                    ptsList.add(p);
            }
        }
        return CoordinateArrays.toCoordinateArray(ptsList);
    }

    private Map getCoordinateMoves(List nearVerts) {
        Map moves = new TreeMap();
        for (Iterator i = nearVerts.iterator(); i.hasNext(); ) {
            StretchedVertex nv = (StretchedVertex) i.next();
            // TODO: check if move would invalidate topology.  If yes, don't move
            Coordinate src = nv.getVertexCoordinate();
            Coordinate moved = nv.getStretchedVertex(stretchDistance);
            if (!moved.equals2D(src))
                moves.put(src, moved);
        }
        return moves;
    }

    private static class VertexInMaskCountCoordinateFilter implements CoordinateFilter {

        private Envelope mask;

        private int count = 0;

        public VertexInMaskCountCoordinateFilter(Envelope mask) {
            this.mask = mask;
        }

        public void filter(Coordinate coord) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
