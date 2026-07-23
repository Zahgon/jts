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

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.util.GeometryMapper;
import org.locationtech.jts.geom.util.GeometryMapper.MapOp;
import org.locationtech.jts.geom.util.LinearComponentExtracter;
import org.locationtech.jts.noding.SegmentString;
import org.locationtech.jts.operation.buffer.BufferCurveSetBuilder;
import org.locationtech.jts.operation.buffer.BufferInputLineSimplifier;
import org.locationtech.jts.operation.buffer.BufferOp;
import org.locationtech.jts.operation.buffer.BufferParameters;
import org.locationtech.jts.operation.buffer.OffsetCurveBuilder;
import org.locationtech.jts.operation.buffer.VariableBuffer;
import org.locationtech.jts.operation.buffer.validate.BufferResultValidator;
import org.locationtech.jtstest.geomfunction.Metadata;

public class BufferFunctions {

    public static String bufferDescription = "Buffers a geometry by a distance";

    @Metadata(description = "Buffer a geometry by a distance")
    public static Geometry buffer(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferWithParams(Geometry g, Double distance, @Metadata(title = "Quadrant Segs") Integer quadrantSegments, @Metadata(title = "Cap style") Integer capStyle, @Metadata(title = "Join style") Integer joinStyle, @Metadata(title = "Mitre limit") Double mitreLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferWithSimplify(Geometry g, Double distance, @Metadata(title = "Simplify factor") Double simplifyFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferCurve(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferCurveWithParams(Geometry g, Double distance, @Metadata(title = "Quadrant Segs") Integer quadrantSegments, @Metadata(title = "Cap style") Integer capStyle, @Metadata(title = "Join style") Integer joinStyle, @Metadata(title = "Mitre limit") Double mitreLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry buildCurveSet(Geometry g, double dist, BufferParameters bufParams) {
        // --- now construct curve
        BufferCurveSetBuilder ocsb = new BufferCurveSetBuilder(g, dist, g.getFactory().getPrecisionModel(), bufParams);
        List curves = ocsb.getCurves();
        List lines = new ArrayList();
        for (Iterator i = curves.iterator(); i.hasNext(); ) {
            SegmentString ss = (SegmentString) i.next();
            Coordinate[] pts = ss.getCoordinates();
            lines.add(g.getFactory().createLineString(pts));
        }
        Geometry curve = g.getFactory().buildGeometry(lines);
        return curve;
    }

    public static Geometry bufferLineSimplifier(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry buildBufferLineSimplifiedSet(Geometry g, double distance) {
        List simpLines = new ArrayList();
        List lines = new ArrayList();
        LinearComponentExtracter.getLines(g, lines);
        for (Iterator i = lines.iterator(); i.hasNext(); ) {
            LineString line = (LineString) i.next();
            Coordinate[] pts = line.getCoordinates();
            simpLines.add(g.getFactory().createLineString(BufferInputLineSimplifier.simplify(pts, distance)));
        }
        Geometry simpGeom = g.getFactory().buildGeometry(simpLines);
        return simpGeom;
    }

    public static Geometry bufferValidated(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferValidatedGeom(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry singleSidedBufferCurve(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry singleSidedBuffer(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferEach(Geometry g, final double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferAndInverse(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Buffer a line by a distance varying along the line")
    public static Geometry variableBuffer(Geometry line, @Metadata(title = "Start distance") double startDist, @Metadata(title = "End distance") double endDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Buffer a line by a distance varying along the line, with distances for start/end and the middle")
    public static Geometry variableBufferMid(Geometry line, @Metadata(title = "Start distance") double startDist, @Metadata(title = "Middle distance") double midDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferRadius(Geometry radiusLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
