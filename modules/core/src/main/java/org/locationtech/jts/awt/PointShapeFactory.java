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
package org.locationtech.jts.awt;

import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

/**
 * An interface for classes which create {@link Shape}s to represent
 * {@link Point}
 * geometries. Java2D does not provide an actual point shape, so some other
 * shape must be used to render points (e.g. such as a Rectangle or Ellipse).
 *
 * @author Martin Davis
 */
public interface PointShapeFactory {

    /**
     * Creates a shape representing a {@link Point}.
     *
     * @param point
     *          the location of the point
     * @return a shape
     */
    Shape createPoint(Point2D point);

    public static abstract class BasePointShapeFactory implements PointShapeFactory {

        /**
         * The default size of the shape
         */
        public static final double DEFAULT_SIZE = 3.0;

        protected double size = DEFAULT_SIZE;

        /**
         * Creates a new factory for points with default size.
         */
        public BasePointShapeFactory() {
        }

        /**
         * Creates a factory for points of given size.
         *
         * @param size
         *          the size of the points
         */
        public BasePointShapeFactory(double size) {
            this.size = size;
        }

        /**
         * Creates a shape representing a point.
         *
         * @param point
         *          the location of the point
         * @return a shape
         */
        public abstract Shape createPoint(Point2D point);
    }

    public static class Point extends BasePointShapeFactory {

        /**
         * Creates a new factory for points with default size.
         */
        public Point() {
            super();
        }

        /**
         * Creates a factory for points of given size.
         *
         * @param size
         *          the size of the points
         */
        public Point(double size) {
            super(size);
        }

        public Shape createPoint(Point2D point) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Square extends BasePointShapeFactory {

        /**
         * Creates a new factory for squares with default size.
         */
        public Square() {
            super();
        }

        /**
         * Creates a factory for squares of given size.
         *
         * @param size
         *          the size of the points
         */
        public Square(double size) {
            super(size);
        }

        public Shape createPoint(Point2D point) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Star extends BasePointShapeFactory {

        /**
         * Creates a new factory for points with default size.
         */
        public Star() {
            super();
        }

        /**
         * Creates a factory for points of given size.
         *
         * @param size
         *          the size of the points
         */
        public Star(double size) {
            super(size);
        }

        public Shape createPoint(Point2D point) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Triangle extends BasePointShapeFactory {

        /**
         * Creates a new factory for points with default size.
         */
        public Triangle() {
            super();
        }

        /**
         * Creates a factory for points of given size.
         *
         * @param size
         *          the size of the points
         */
        public Triangle(double size) {
            super(size);
        }

        public Shape createPoint(Point2D point) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Circle extends BasePointShapeFactory {

        /**
         * Creates a new factory for points with default size.
         */
        public Circle() {
            super();
        }

        /**
         * Creates a factory for points of given size.
         *
         * @param size
         *          the size of the points
         */
        public Circle(double size) {
            super(size);
        }

        public Shape createPoint(Point2D point) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Cross extends BasePointShapeFactory {

        /**
         * Creates a new factory for points with default size.
         */
        public Cross() {
            super();
        }

        /**
         * Creates a factory for points of given size.
         *
         * @param size
         *          the size of the points
         */
        public Cross(double size) {
            super(size);
        }

        public Shape createPoint(Point2D point) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class X extends BasePointShapeFactory {

        /**
         * Creates a new factory for points with default size.
         */
        public X() {
            super();
        }

        /**
         * Creates a factory for points of given size.
         *
         * @param size
         *          the size of the points
         */
        public X(double size) {
            super(size);
        }

        public Shape createPoint(Point2D point) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
