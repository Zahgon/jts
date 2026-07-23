/*
 * Copyright (c) 2023 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.relateng;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.locationtech.jts.algorithm.BoundaryNodeRule;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Dimension;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryCollectionIterator;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.util.ComponentCoordinateExtracter;
import org.locationtech.jts.geom.util.PointExtracter;

class RelateGeometry {

    public static final boolean GEOM_A = true;

    public static final boolean GEOM_B = false;

    public static String name(boolean isA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry geom;

    private boolean isPrepared = false;

    private Envelope geomEnv;

    private int geomDim = Dimension.FALSE;

    private Set<Coordinate> uniquePoints;

    private BoundaryNodeRule boundaryNodeRule;

    private RelatePointLocator locator;

    private int elementId = 0;

    private boolean hasPoints;

    private boolean hasLines;

    private boolean hasAreas;

    private boolean isLineZeroLen;

    private boolean isGeomEmpty;

    public RelateGeometry(Geometry input) {
        this(input, false, BoundaryNodeRule.OGC_SFS_BOUNDARY_RULE);
    }

    public RelateGeometry(Geometry input, BoundaryNodeRule bnRule) {
        this(input, false, bnRule);
    }

    public RelateGeometry(Geometry input, boolean isPrepared, BoundaryNodeRule bnRule) {
        this.geom = input;
        this.geomEnv = input.getEnvelopeInternal();
        this.isPrepared = isPrepared;
        this.boundaryNodeRule = bnRule;
        //-- cache geometry metadata
        isGeomEmpty = geom.isEmpty();
        geomDim = input.getDimension();
        analyzeDimensions();
        isLineZeroLen = isZeroLengthLine(geom);
    }

    private boolean isZeroLengthLine(Geometry geom) {
        // avoid expensive zero-length calculation if not linear
        if (getDimension() != Dimension.L)
            return false;
        return isZeroLength(geom);
    }

    private void analyzeDimensions() {
        if (isGeomEmpty) {
            return;
        }
        if (geom instanceof Point || geom instanceof MultiPoint) {
            hasPoints = true;
            geomDim = Dimension.P;
            return;
        }
        if (geom instanceof LineString || geom instanceof MultiLineString) {
            hasLines = true;
            geomDim = Dimension.L;
            return;
        }
        if (geom instanceof Polygon || geom instanceof MultiPolygon) {
            hasAreas = true;
            geomDim = Dimension.A;
            return;
        }
        //-- analyze a (possibly mixed type) collection
        Iterator geomi = new GeometryCollectionIterator(geom);
        while (geomi.hasNext()) {
            Geometry elem = (Geometry) geomi.next();
            if (elem.isEmpty())
                continue;
            if (elem instanceof Point) {
                hasPoints = true;
                if (geomDim < Dimension.P)
                    geomDim = Dimension.P;
            }
            if (elem instanceof LineString) {
                hasLines = true;
                if (geomDim < Dimension.L)
                    geomDim = Dimension.L;
            }
            if (elem instanceof Polygon) {
                hasAreas = true;
                if (geomDim < Dimension.A)
                    geomDim = Dimension.A;
            }
        }
    }

    /**
     * Tests if all geometry linear elements are zero-length.
     * For efficiency the test avoids computing actual length.
     *
     * @param geom
     * @return
     */
    private static boolean isZeroLength(Geometry geom) {
        Iterator geomi = new GeometryCollectionIterator(geom);
        while (geomi.hasNext()) {
            Geometry elem = (Geometry) geomi.next();
            if (elem instanceof LineString) {
                if (!isZeroLength((LineString) elem))
                    return false;
            }
        }
        return true;
    }

    private static boolean isZeroLength(LineString line) {
        if (line.getNumPoints() >= 2) {
            Coordinate p0 = line.getCoordinateN(0);
            for (int i = 0; i < line.getNumPoints(); i++) {
                Coordinate pi = line.getCoordinateN(i);
                //-- most non-zero-len lines will trigger this right away
                if (!p0.equals2D(pi))
                    return false;
            }
        }
        return true;
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrepared() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDimension(int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDimensionReal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RelatePointLocator getLocator() {
        if (locator == null)
            locator = new RelatePointLocator(geom, isPrepared, boundaryNodeRule);
        return locator;
    }

    public boolean isNodeInArea(Coordinate nodePt, Geometry parentPolygonal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int locateLineEndWithDim(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int locateAreaVertex(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int locateNode(Coordinate pt, Geometry parentPolygonal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int locateWithDim(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelfNodingRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPolygonal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Coordinate> getUniquePoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Set<Coordinate> createUniquePoints() {
        //-- only called on P geometries
        List<Coordinate> pts = ComponentCoordinateExtracter.getCoordinates(geom);
        Set<Coordinate> set = new HashSet<Coordinate>();
        set.addAll(pts);
        return set;
    }

    public List<Point> getEffectivePoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RelateSegmentString> extractSegmentStrings(boolean isA, Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void extractSegmentStrings(boolean isA, Envelope env, Geometry geom, List<RelateSegmentString> segStrings) {
        //-- record if parent is MultiPolygon
        MultiPolygon parentPolygonal = null;
        if (geom instanceof MultiPolygon) {
            parentPolygonal = (MultiPolygon) geom;
        }
        for (int i = 0; i < geom.getNumGeometries(); i++) {
            Geometry g = geom.getGeometryN(i);
            if (g instanceof GeometryCollection) {
                extractSegmentStrings(isA, env, g, segStrings);
            } else {
                extractSegmentStringsFromAtomic(isA, g, parentPolygonal, env, segStrings);
            }
        }
    }

    private void extractSegmentStringsFromAtomic(boolean isA, Geometry geom, MultiPolygon parentPolygonal, Envelope env, List<RelateSegmentString> segStrings) {
        if (geom.isEmpty())
            return;
        boolean doExtract = env == null || env.intersects(geom.getEnvelopeInternal());
        if (!doExtract)
            return;
        elementId++;
        if (geom instanceof LineString) {
            RelateSegmentString ss = RelateSegmentString.createLine(geom.getCoordinates(), isA, elementId, this);
            segStrings.add(ss);
        } else if (geom instanceof Polygon) {
            Polygon poly = (Polygon) geom;
            Geometry parentPoly = parentPolygonal != null ? parentPolygonal : poly;
            extractRingToSegmentString(isA, poly.getExteriorRing(), 0, env, parentPoly, segStrings);
            for (int i = 0; i < poly.getNumInteriorRing(); i++) {
                extractRingToSegmentString(isA, poly.getInteriorRingN(i), i + 1, env, parentPoly, segStrings);
            }
        }
    }

    private void extractRingToSegmentString(boolean isA, LinearRing ring, int ringId, Envelope env, Geometry parentPoly, List<RelateSegmentString> segStrings) {
        if (ring.isEmpty())
            return;
        if (env != null && !env.intersects(ring.getEnvelopeInternal()))
            return;
        //-- orient the points if required
        boolean requireCW = ringId == 0;
        Coordinate[] pts = orient(ring.getCoordinates(), requireCW);
        RelateSegmentString ss = RelateSegmentString.createRing(pts, isA, elementId, ringId, parentPoly, this);
        segStrings.add(ss);
    }

    public static Coordinate[] orient(Coordinate[] pts, boolean orientCW) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
