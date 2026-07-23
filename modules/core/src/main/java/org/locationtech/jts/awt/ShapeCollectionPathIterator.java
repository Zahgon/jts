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
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.util.Collection;
import java.util.Iterator;

/**
 * A {@link PathIterator} which provides paths for a collection of {@link Shape}s.
 *
 * @author Martin Davis
 */
public class ShapeCollectionPathIterator implements PathIterator {

    private Iterator shapeIterator;

    // initialize with a no-op iterator
    private PathIterator currentPathIterator = new PathIterator() {

        public int getWindingRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int currentSegment(float[] coords) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int currentSegment(double[] coords) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private AffineTransform affineTransform;

    private boolean done = false;

    /**
     * Creates a new path iterator for a collection of {@link Shape}s.
     *
     * @param shapes the Shapes in the collection
     * @param affineTransform a optional transformation to be applied to the coordinates in the path (may be null)
     */
    public ShapeCollectionPathIterator(Collection shapes, AffineTransform affineTransform) {
        shapeIterator = shapes.iterator();
        this.affineTransform = affineTransform;
        next();
    }

    public int getWindingRule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int currentSegment(float[] coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int currentSegment(double[] coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
