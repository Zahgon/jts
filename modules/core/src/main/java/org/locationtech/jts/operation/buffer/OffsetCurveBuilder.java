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
package org.locationtech.jts.operation.buffer;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geom.PrecisionModel;

/**
 * Computes the raw offset curve for a
 * single {@link Geometry} component (ring, line or point).
 * A raw offset curve line is not noded -
 * it may contain self-intersections (and usually will).
 * The final buffer polygon is computed by forming a topological graph
 * of all the noded raw curves and tracing outside contours.
 * The points in the raw curve are rounded
 * to a given {@link PrecisionModel}.
 * <p>
 * Note: this may not produce correct results if the input
 * contains repeated or invalid points.
 * Repeated points should be removed before calling.
 * See {@link CoordinateArrays#removeRepeatedOrInvalidPoints(Coordinate[])}.
 *
 * @version 1.7
 */
public class OffsetCurveBuilder {

    private double distance = 0.0;

    private PrecisionModel precisionModel;

    private BufferParameters bufParams;

    public OffsetCurveBuilder(PrecisionModel precisionModel, BufferParameters bufParams) {
        this.precisionModel = precisionModel;
        this.bufParams = bufParams;
    }

    public BufferParameters getBufferParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getLineCurve(Coordinate[] inputPts, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLineOffsetEmpty(double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getRingCurve(Coordinate[] inputPts, int side, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate[] getOffsetCurve(Coordinate[] inputPts, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] copyCoordinates(Coordinate[] pts) {
        Coordinate[] copy = new Coordinate[pts.length];
        for (int i = 0; i < copy.length; i++) {
            copy[i] = pts[i].copy();
        }
        return copy;
    }

    private OffsetSegmentGenerator getSegGen(double distance) {
        return new OffsetSegmentGenerator(precisionModel, bufParams, distance);
    }

    /**
     * Computes the distance tolerance to use during input
     * line simplification.
     *
     * @param bufDistance the buffer distance
     * @return the simplification tolerance
     */
    private double simplifyTolerance(double bufDistance) {
        return bufDistance * bufParams.getSimplifyFactor();
    }

    private void computePointCurve(Coordinate pt, OffsetSegmentGenerator segGen) {
        switch(bufParams.getEndCapStyle()) {
            case BufferParameters.CAP_ROUND:
                segGen.createCircle(pt);
                break;
            case BufferParameters.CAP_SQUARE:
                segGen.createSquare(pt);
                break;
        }
    }

    private void computeLineBufferCurve(Coordinate[] inputPts, OffsetSegmentGenerator segGen) {
        double distTol = simplifyTolerance(distance);
        //--------- compute points for left side of line
        // Simplify the appropriate side of the line before generating
        Coordinate[] simp1 = BufferInputLineSimplifier.simplify(inputPts, distTol);
        // MD - used for testing only (to eliminate simplification)
        //    Coordinate[] simp1 = inputPts;
        int n1 = simp1.length - 1;
        segGen.initSideSegments(simp1[0], simp1[1], Position.LEFT);
        for (int i = 2; i <= n1; i++) {
            segGen.addNextSegment(simp1[i], true);
        }
        segGen.addLastSegment();
        // add line cap for end of line
        segGen.addLineEndCap(simp1[n1 - 1], simp1[n1]);
        //---------- compute points for right side of line
        // Simplify the appropriate side of the line before generating
        Coordinate[] simp2 = BufferInputLineSimplifier.simplify(inputPts, -distTol);
        // MD - used for testing only (to eliminate simplification)
        //    Coordinate[] simp2 = inputPts;
        int n2 = simp2.length - 1;
        // since we are traversing line in opposite order, offset position is still LEFT
        segGen.initSideSegments(simp2[n2], simp2[n2 - 1], Position.LEFT);
        for (int i = n2 - 2; i >= 0; i--) {
            segGen.addNextSegment(simp2[i], true);
        }
        segGen.addLastSegment();
        // add line cap for start of line
        segGen.addLineEndCap(simp2[1], simp2[0]);
        segGen.closeRing();
    }

    private void computeSingleSidedBufferCurve(Coordinate[] inputPts, boolean isRightSide, OffsetSegmentGenerator segGen) {
        double distTol = simplifyTolerance(distance);
        if (isRightSide) {
            // add original line
            segGen.addSegments(inputPts, true);
            //---------- compute points for right side of line
            // Simplify the appropriate side of the line before generating
            Coordinate[] simp2 = BufferInputLineSimplifier.simplify(inputPts, -distTol);
            // MD - used for testing only (to eliminate simplification)
            //    Coordinate[] simp2 = inputPts;
            int n2 = simp2.length - 1;
            // since we are traversing line in opposite order, offset position is still LEFT
            segGen.initSideSegments(simp2[n2], simp2[n2 - 1], Position.LEFT);
            segGen.addFirstSegment();
            for (int i = n2 - 2; i >= 0; i--) {
                segGen.addNextSegment(simp2[i], true);
            }
        } else {
            // add original line
            segGen.addSegments(inputPts, false);
            //--------- compute points for left side of line
            // Simplify the appropriate side of the line before generating
            Coordinate[] simp1 = BufferInputLineSimplifier.simplify(inputPts, distTol);
            // MD - used for testing only (to eliminate simplification)
            //      Coordinate[] simp1 = inputPts;
            int n1 = simp1.length - 1;
            segGen.initSideSegments(simp1[0], simp1[1], Position.LEFT);
            segGen.addFirstSegment();
            for (int i = 2; i <= n1; i++) {
                segGen.addNextSegment(simp1[i], true);
            }
        }
        segGen.addLastSegment();
        segGen.closeRing();
    }

    private void computeOffsetCurve(Coordinate[] inputPts, boolean isRightSide, OffsetSegmentGenerator segGen) {
        double distTol = simplifyTolerance(Math.abs(distance));
        if (isRightSide) {
            //---------- compute points for right side of line
            // Simplify the appropriate side of the line before generating
            Coordinate[] simp2 = BufferInputLineSimplifier.simplify(inputPts, -distTol);
            // MD - used for testing only (to eliminate simplification)
            //    Coordinate[] simp2 = inputPts;
            int n2 = simp2.length - 1;
            // since we are traversing line in opposite order, offset position is still LEFT
            segGen.initSideSegments(simp2[n2], simp2[n2 - 1], Position.LEFT);
            segGen.addFirstSegment();
            for (int i = n2 - 2; i >= 0; i--) {
                segGen.addNextSegment(simp2[i], true);
            }
        } else {
            //--------- compute points for left side of line
            // Simplify the appropriate side of the line before generating
            Coordinate[] simp1 = BufferInputLineSimplifier.simplify(inputPts, distTol);
            // MD - used for testing only (to eliminate simplification)
            //      Coordinate[] simp1 = inputPts;
            int n1 = simp1.length - 1;
            segGen.initSideSegments(simp1[0], simp1[1], Position.LEFT);
            segGen.addFirstSegment();
            for (int i = 2; i <= n1; i++) {
                segGen.addNextSegment(simp1[i], true);
            }
        }
        segGen.addLastSegment();
    }

    private void computeRingBufferCurve(Coordinate[] inputPts, int side, OffsetSegmentGenerator segGen) {
        // simplify input line to improve performance
        double distTol = simplifyTolerance(distance);
        // ensure that correct side is simplified
        if (side == Position.RIGHT)
            distTol = -distTol;
        Coordinate[] simp = BufferInputLineSimplifier.simplify(inputPts, distTol);
        //    Coordinate[] simp = inputPts;
        int n = simp.length - 1;
        segGen.initSideSegments(simp[n - 1], simp[0], side);
        for (int i = 1; i <= n; i++) {
            boolean addStartPoint = i != 1;
            segGen.addNextSegment(simp[i], addStartPoint);
        }
        segGen.closeRing();
    }
}
