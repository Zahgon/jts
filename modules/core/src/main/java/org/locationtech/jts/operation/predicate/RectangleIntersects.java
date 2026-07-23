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
package org.locationtech.jts.operation.predicate;

import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.RectangleLineIntersector;
import org.locationtech.jts.algorithm.locate.SimplePointInAreaLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.util.LinearComponentExtracter;
import org.locationtech.jts.geom.util.ShortCircuitedGeometryVisitor;

/**
 * Implementation of the <tt>intersects</tt> spatial predicate
 * optimized for the case where one {@link Geometry} is a rectangle.
 * This class works for all
 * input geometries, including {@link GeometryCollection}s.
 * <p>
 * As a further optimization,
 * this class can be used in batch style
 * to test many geometries
 * against a single rectangle.
 *
 * @version 1.7
 */
public class RectangleIntersects {

    public static boolean intersects(Polygon rectangle, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Polygon rectangle;

    private Envelope rectEnv;

    /**
     * Create a new intersects computer for a rectangle.
     *
     * @param rectangle
     *          a rectangular Polygon
     */
    public RectangleIntersects(Polygon rectangle) {
        this.rectangle = rectangle;
        rectEnv = rectangle.getEnvelopeInternal();
    }

    public boolean intersects(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * Tests whether it can be concluded that a rectangle intersects a geometry,
 * based on the relationship of the envelope(s) of the geometry.
 *
 * @author Martin Davis
 * @version 1.7
 */
class EnvelopeIntersectsVisitor extends ShortCircuitedGeometryVisitor {

    private Envelope rectEnv;

    private boolean intersects = false;

    public EnvelopeIntersectsVisitor(Envelope rectEnv) {
        this.rectEnv = rectEnv;
    }

    public boolean intersects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void visit(Geometry element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * A visitor which tests whether it can be
 * concluded that a geometry contains a vertex of
 * a query geometry.
 *
 * @author Martin Davis
 * @version 1.7
 */
class GeometryContainsPointVisitor extends ShortCircuitedGeometryVisitor {

    private CoordinateSequence rectSeq;

    private Envelope rectEnv;

    private boolean containsPoint = false;

    public GeometryContainsPointVisitor(Polygon rectangle) {
        this.rectSeq = rectangle.getExteriorRing().getCoordinateSequence();
        rectEnv = rectangle.getEnvelopeInternal();
    }

    public boolean containsPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void visit(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * A visitor to test for intersection between the query
 * rectangle and the line segments of the geometry.
 *
 * @author Martin Davis
 */
class RectangleIntersectsSegmentVisitor extends ShortCircuitedGeometryVisitor {

    private Envelope rectEnv;

    private RectangleLineIntersector rectIntersector;

    private boolean hasIntersection = false;

    /**
     * Creates a visitor for checking rectangle intersection
     * with segments
     *
     * @param rectangle the query rectangle
     */
    public RectangleIntersectsSegmentVisitor(Polygon rectangle) {
        rectEnv = rectangle.getEnvelopeInternal();
        rectIntersector = new RectangleLineIntersector(rectEnv);
    }

    public boolean intersects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void visit(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkIntersectionWithLineStrings(List lines) {
        for (Iterator i = lines.iterator(); i.hasNext(); ) {
            LineString testLine = (LineString) i.next();
            checkIntersectionWithSegments(testLine);
            if (hasIntersection)
                return;
        }
    }

    private void checkIntersectionWithSegments(LineString testLine) {
        CoordinateSequence seq1 = testLine.getCoordinateSequence();
        Coordinate p0 = seq1.createCoordinate();
        Coordinate p1 = seq1.createCoordinate();
        for (int j = 1; j < seq1.size(); j++) {
            seq1.getCoordinate(j - 1, p0);
            seq1.getCoordinate(j, p1);
            if (rectIntersector.intersects(p0, p1)) {
                hasIntersection = true;
                return;
            }
        }
    }

    protected boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
