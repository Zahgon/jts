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

import java.awt.Font;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.locationtech.jts.algorithm.Angle;
import org.locationtech.jts.awt.FontGlyphReader;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.util.AffineTransformation;
import org.locationtech.jts.geom.util.AffineTransformationFactory;
import org.locationtech.jts.geom.util.SineStarFactory;
import org.locationtech.jts.shape.CubicBezierCurve;
import org.locationtech.jts.util.GeometricShapeFactory;
import org.locationtech.jtstest.geomfunction.Metadata;

public class CreateShapeFunctions {

    private static final int DEFAULT_POINTSIZE = 100;

    public static Geometry fontGlyphSerif(Geometry g, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry fontGlyphSerifPointSize(Geometry g, String text, @Metadata(title = "Point size") int pointSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry fontGlyph(Geometry g, String text, @Metadata(title = "Font name") String fontName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry fontGlyphSansSerif(Geometry g, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry fontGlyphMonospaced(Geometry g, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry fontGlyph(Geometry g, String text, Font font) {
        Envelope env = FunctionsUtil.getEnvelopeOrDefault(g);
        GeometryFactory geomFact = FunctionsUtil.getFactoryOrDefault(g);
        Geometry textGeom = FontGlyphReader.read(text, font, geomFact);
        Envelope envText = textGeom.getEnvelopeInternal();
        if (g != null) {
            // transform to baseline
            Coordinate baseText0 = new Coordinate(envText.getMinX(), envText.getMinY());
            Coordinate baseText1 = new Coordinate(envText.getMaxX(), envText.getMinY());
            Coordinate baseGeom0 = new Coordinate(env.getMinX(), env.getMinY());
            Coordinate baseGeom1 = new Coordinate(env.getMaxX(), env.getMinY());
            AffineTransformation trans = AffineTransformationFactory.createFromBaseLines(baseText0, baseText1, baseGeom0, baseGeom1);
            return trans.transform(textGeom);
        }
        return textGeom;
    }

    public static Geometry grid(Geometry g, int nCells) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry gridPoints(Geometry g, int nCells) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry supercircle3(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry squircle(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry supercircle5(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry supercirclePoint5(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry supercircle(Geometry g, @Metadata(title = "Point count") int nPts, @Metadata(title = "Power") double pow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry ellipse(Geometry g, int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry ellipseRotate(Geometry g, int nPts, @Metadata(title = "Angle") double ang) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry sineStar(Geometry g, @Metadata(title = "Arm count") int nArms, @Metadata(title = "Point count") int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry comb(Geometry g, int nArms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry pointFieldCentroidStar(Geometry ptsGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry pointFieldStar(Geometry ptsGeom, Geometry centrePt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrderedPoint implements Comparable {

        Coordinate pt;

        double index;

        public OrderedPoint(Coordinate p, double index) {
            this.pt = p;
            this.index = index;
        }

        @Override
        public int compareTo(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Metadata(description = "Construct a spiral")
    public static Geometry spiral(Geometry geom, @Metadata(title = "Num Cycles") int nCycles, @Metadata(title = "Quadrant Segs") int quadrantSegs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] genSpiralCycle(Coordinate centre, double radiusStart, double radiusEnd, int quadrantSegs) {
        int nPts = quadrantSegs * 4 + 1;
        Coordinate[] pts = new Coordinate[nPts];
        double angInc = 2 * Math.PI / (nPts - 1);
        double radiusInc = (radiusEnd - radiusStart) / (nPts - 1);
        for (int i = 0; i < nPts; i++) {
            double radius = radiusStart + i * radiusInc;
            double x = radius * Math.cos(i * angInc);
            double y = radius * Math.sin(i * angInc);
            Coordinate pt = new Coordinate(centre.getX() + x, centre.getY() + y);
            pts[i] = pt;
        }
        return pts;
    }

    @Metadata(description = "Construct a geometry using cubic Bezier curves")
    public static Geometry bezierCurve(Geometry geom, @Metadata(title = "Alpha (curveness)") double alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Construct a geometry using cubic Bezier curves with a skew")
    public static Geometry bezierCurveSkew(Geometry geom, @Metadata(title = "Alpha (curveness)") double alpha, @Metadata(title = "Skew factor") double skew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Construct a geometry using cubic Bezier curves with control points")
    public static Geometry bezierCurveControl(Geometry geom, Geometry controlPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry nGon(Geometry g, @Metadata(title = "Num sides") int sides) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
