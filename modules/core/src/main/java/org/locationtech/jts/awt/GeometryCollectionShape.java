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

import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Iterator;
import org.locationtech.jts.geom.Geometry;

/**
 * A {@link Shape} which contains a heterogeneous collection of other shapes
 * representing JTS {@link Geometry}s.
 *
 * @author Martin Davis
 */
public class GeometryCollectionShape implements Shape {

    private ArrayList shapes = new ArrayList();

    public GeometryCollectionShape() {
    }

    public void add(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Rectangle getBounds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Rectangle2D getBounds2D() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Point2D p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(double x, double y, double w, double h) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Rectangle2D r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(double x, double y, double w, double h) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Rectangle2D r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PathIterator getPathIterator(AffineTransform at) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PathIterator getPathIterator(AffineTransform at, double flatness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
