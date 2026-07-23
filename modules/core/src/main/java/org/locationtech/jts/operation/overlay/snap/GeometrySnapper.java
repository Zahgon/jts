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
package org.locationtech.jts.operation.overlay.snap;

import java.util.Set;
import java.util.TreeSet;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Polygonal;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.util.GeometryTransformer;

/**
 * Snaps the vertices and segments of a {@link Geometry}
 * to another Geometry's vertices.
 * A snap distance tolerance is used to control where snapping is performed.
 * Snapping one geometry to another can improve
 * robustness for overlay operations by eliminating
 * nearly-coincident edges
 * (which cause problems during noding and intersection calculation).
 * It can also be used to eliminate artifacts such as narrow slivers, spikes and gores.
 * <p>
 * Too much snapping can result in invalid topology
 * being created, so the number and location of snapped vertices
 * is decided using heuristics to determine when it
 * is safe to snap.
 * This can result in some potential snaps being omitted, however.
 *
 * @author Martin Davis
 * @version 1.7
 */
public class GeometrySnapper {

    private static final double SNAP_PRECISION_FACTOR = 1e-9;

    public static double computeOverlaySnapTolerance(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double computeSizeBasedSnapTolerance(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double computeOverlaySnapTolerance(Geometry g0, Geometry g1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry[] snap(Geometry g0, Geometry g1, double snapTolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry snapToSelf(Geometry geom, double snapTolerance, boolean cleanResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry srcGeom;

    /**
     * Creates a new snapper acting on the given geometry
     *
     * @param srcGeom the geometry to snap
     */
    public GeometrySnapper(Geometry srcGeom) {
        this.srcGeom = srcGeom;
    }

    public Geometry snapTo(Geometry snapGeom, double snapTolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry snapToSelf(double snapTolerance, boolean cleanResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] extractTargetCoordinates(Geometry g) {
        // TODO: should do this more efficiently.  Use CoordSeq filter to get points, KDTree for uniqueness & queries
        Set ptSet = new TreeSet();
        Coordinate[] pts = g.getCoordinates();
        for (int i = 0; i < pts.length; i++) {
            ptSet.add(pts[i]);
        }
        return (Coordinate[]) ptSet.toArray(new Coordinate[0]);
    }

    /**
     * Computes the snap tolerance based on the input geometries.
     *
     * @param ringPts
     * @return
     */
    private double computeSnapTolerance(Coordinate[] ringPts) {
        double minSegLen = computeMinimumSegmentLength(ringPts);
        // use a small percentage of this to be safe
        double snapTol = minSegLen / 10;
        return snapTol;
    }

    private double computeMinimumSegmentLength(Coordinate[] pts) {
        double minSegLen = Double.MAX_VALUE;
        for (int i = 0; i < pts.length - 1; i++) {
            double segLen = pts[i].distance(pts[i + 1]);
            if (segLen < minSegLen)
                minSegLen = segLen;
        }
        return minSegLen;
    }
}

class SnapTransformer extends GeometryTransformer {

    private double snapTolerance;

    private Coordinate[] snapPts;

    private boolean isSelfSnap = false;

    SnapTransformer(double snapTolerance, Coordinate[] snapPts) {
        this.snapTolerance = snapTolerance;
        this.snapPts = snapPts;
    }

    SnapTransformer(double snapTolerance, Coordinate[] snapPts, boolean isSelfSnap) {
        this.snapTolerance = snapTolerance;
        this.snapPts = snapPts;
        this.isSelfSnap = isSelfSnap;
    }

    protected CoordinateSequence transformCoordinates(CoordinateSequence coords, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Coordinate[] snapLine(Coordinate[] srcPts, Coordinate[] snapPts) {
        LineStringSnapper snapper = new LineStringSnapper(srcPts, snapTolerance);
        snapper.setAllowSnappingToSourceVertices(isSelfSnap);
        return snapper.snapTo(snapPts);
    }
}
