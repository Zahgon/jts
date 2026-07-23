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
package org.locationtech.jts.util;

import org.locationtech.jts.algorithm.Angle;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.util.AffineTransformation;

/**
 * Computes various kinds of common geometric shapes.
 * Provides various ways of specifying the location and extent
 * and rotations of the generated shapes,
 * as well as number of line segments used to form them.
 * <p>
 * <b>Example of usage:</b>
 * <pre>
 *  GeometricShapeFactory gsf = new GeometricShapeFactory();
 *  gsf.setSize(100);
 *  gsf.setNumPoints(100);
 *  gsf.setBase(new Coordinate(100, 100));
 *  gsf.setRotation(0.5);
 *  Polygon rect = gsf.createRectangle();
 * </pre>
 *
 * @version 1.7
 */
public class GeometricShapeFactory {

    protected GeometryFactory geomFact;

    protected PrecisionModel precModel = null;

    protected Dimensions dim = new Dimensions();

    protected int nPts = 100;

    /**
     * Default is no rotation.
     */
    protected double rotationAngle = 0.0;

    /**
     * Create a shape factory which will create shapes using the default
     * {@link GeometryFactory}.
     */
    public GeometricShapeFactory() {
        this(new GeometryFactory());
    }

    /**
     * Create a shape factory which will create shapes using the given
     * {@link GeometryFactory}.
     *
     * @param geomFact the factory to use
     */
    public GeometricShapeFactory(GeometryFactory geomFact) {
        this.geomFact = geomFact;
        precModel = geomFact.getPrecisionModel();
    }

    public void setEnvelope(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBase(Coordinate base) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCentre(Coordinate centre) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumPoints(int nPts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSize(double size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWidth(double width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeight(double height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRotation(double radians) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry rotate(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createRectangle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //* @deprecated use {@link createEllipse} instead
    public Polygon createCircle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createEllipse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createSquircle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createSupercircle(double power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString createArc(double startAng, double angExtent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createArcPolygon(double startAng, double angExtent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate coord(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate coordTrans(double x, double y, Coordinate trans) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static protected class Dimensions {

        public Coordinate base;

        public Coordinate centre;

        public double width;

        public double height;

        public void setBase(Coordinate base) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate getBase() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCentre(Coordinate centre) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate getCentre() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSize(double size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getMinSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setWidth(double width) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getWidth() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getHeight() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setHeight(double height) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEnvelope(Envelope env) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Envelope getEnvelope() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
