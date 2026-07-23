/*
 * Copyright (c) 2020 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.overlayng;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.util.Assert;

/**
 * Utility methods for overlay processing.
 *
 * @author mdavis
 */
class OverlayUtil {

    static boolean isFloating(PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Envelope clippingEnvelope(int opCode, InputGeometry inputGeom, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes an envelope which covers the extent of the result of
     * a given overlay operation for given inputs.
     * The operations which have a result envelope smaller than the extent of the inputs
     * are:
     * <ul>
     * <li>{@link OverlayNG#INTERSECTION}: result envelope is the intersection of the input envelopes
     * <li>{@link OverlayNG#DIFERENCE}: result envelope is the envelope of the A input geometry
     * </ul>
     * Otherwise, <code>null</code> is returned to indicate full extent.
     *
     * @param opCode
     * @param inputGeom
     * @param pm
     * @return the result envelope, or null if the full extent
     */
    private static Envelope resultEnvelope(int opCode, InputGeometry inputGeom, PrecisionModel pm) {
        Envelope overlapEnv = null;
        switch(opCode) {
            case OverlayNG.INTERSECTION:
                // use safe envelopes for intersection to ensure they contain rounded coordinates
                Envelope envA = safeEnv(inputGeom.getEnvelope(0), pm);
                Envelope envB = safeEnv(inputGeom.getEnvelope(1), pm);
                overlapEnv = envA.intersection(envB);
                break;
            case OverlayNG.DIFFERENCE:
                overlapEnv = safeEnv(inputGeom.getEnvelope(0), pm);
                break;
        }
        // return null for UNION and SYMDIFFERENCE to indicate no clipping
        return overlapEnv;
    }

    /**
     * Determines a safe geometry envelope for clipping,
     * taking into account the precision model being used.
     *
     * @param env a geometry envelope
     * @param pm the precision model
     * @return a safe envelope to use for clipping
     */
    private static Envelope safeEnv(Envelope env, PrecisionModel pm) {
        double envExpandDist = safeExpandDistance(env, pm);
        Envelope safeEnv = env.copy();
        safeEnv.expandBy(envExpandDist);
        return safeEnv;
    }

    private static final double SAFE_ENV_BUFFER_FACTOR = 0.1;

    private static final int SAFE_ENV_GRID_FACTOR = 3;

    private static double safeExpandDistance(Envelope env, PrecisionModel pm) {
        double envExpandDist;
        if (isFloating(pm)) {
            // if PM is FLOAT then there is no scale factor, so add 10%
            double minSize = Math.min(env.getHeight(), env.getWidth());
            // heuristic to ensure zero-width envelopes don't cause total clipping
            if (minSize <= 0.0) {
                minSize = Math.max(env.getHeight(), env.getWidth());
            }
            envExpandDist = SAFE_ENV_BUFFER_FACTOR * minSize;
        } else {
            // if PM is fixed, add a small multiple of the grid size
            double gridSize = 1.0 / pm.getScale();
            envExpandDist = SAFE_ENV_GRID_FACTOR * gridSize;
        }
        return envExpandDist;
    }

    static boolean isEmptyResult(int opCode, Geometry a, Geometry b, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isEmpty(Geometry geom) {
        return geom == null || geom.isEmpty();
    }

    static boolean isEnvDisjoint(Geometry a, Geometry b, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests for disjoint envelopes adjusting for rounding
     * caused by a fixed precision model.
     * Assumes envelopes are non-empty.
     *
     * @param envA an envelope
     * @param envB an envelope
     * @param pm the precision model
     * @return true if the envelopes are disjoint
     */
    private static boolean isDisjoint(Envelope envA, Envelope envB, PrecisionModel pm) {
        if (pm.makePrecise(envB.getMinX()) > pm.makePrecise(envA.getMaxX()))
            return true;
        if (pm.makePrecise(envB.getMaxX()) < pm.makePrecise(envA.getMinX()))
            return true;
        if (pm.makePrecise(envB.getMinY()) > pm.makePrecise(envA.getMaxY()))
            return true;
        if (pm.makePrecise(envB.getMaxY()) < pm.makePrecise(envA.getMinY()))
            return true;
        return false;
    }

    static Geometry createEmptyResult(int dim, GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int resultDimension(int opCode, int dim0, int dim1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry createResultGeometry(List<Polygon> resultPolyList, List<LineString> resultLineList, List<Point> resultPointList, GeometryFactory geometryFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry toLines(OverlayGraph graph, boolean isOutputEdges, GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String labelForResult(OverlayEdge edge) {
        return edge.getLabel().toString(edge.isForward()) + (edge.isInResultArea() ? " Res" : "");
    }

    public static Coordinate round(Point pt, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate round(Coordinate p, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final double AREA_HEURISTIC_TOLERANCE = 0.1;

    public static boolean isResultAreaConsistent(Geometry geom0, Geometry geom1, int opCode, Geometry result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests if the area of a difference is greater than the minimum possible difference area.
     * This is a heuristic which will only detect gross overlay errors.
     * @param areaA the area of A
     * @param areaB the area of B
     * @param areaResult the result area
     * @param tolFrac the area tolerance fraction
     *
     * @return true if the difference area is consistent.
     */
    private static boolean isDifferenceAreaConsistent(double areaA, double areaB, double areaResult, double tolFrac) {
        if (!isLess(areaResult, areaA, tolFrac))
            return false;
        double areaDiffMin = areaA - areaB - tolFrac * areaA;
        return areaResult > areaDiffMin;
    }

    private static boolean isLess(double v1, double v2, double tol) {
        return v1 <= v2 * (1 + tol);
    }

    private static boolean isGreater(double v1, double v2, double tol) {
        return v1 >= v2 * (1 - tol);
    }
}
