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
package org.locationtech.jtstest.testbuilder.ui.render;

import java.awt.geom.Point2D;

/**
 * @version 1.7
 */
public class DrawingGrid {

    public static int DEFAULT_GRID_SIZE = 10;

    public static final int GRID_MAJOR_FACTOR = 1;

    private double gridSize = DEFAULT_GRID_SIZE;

    private int numGridUnits;

    public DrawingGrid(int gridSize) {
        setGridSize(gridSize);
    }

    public DrawingGrid() {
        this(DEFAULT_GRID_SIZE);
    }

    public Point2D snapToGrid(Point2D modelPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point2D snapToMajorGrid(Point2D modelPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point2D snapToGrid(Point2D modelPoint, int factor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGridSize(double gridSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFractional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getGridSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResolvable(Point2D p1, Point2D p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
