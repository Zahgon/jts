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
package org.locationtech.jts.simplify;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.index.ItemVisitor;
import org.locationtech.jts.index.quadtree.Quadtree;

/**
 * An spatial index on a set of {@link LineSegment}s.
 * Supports adding and removing items.
 *
 * @author Martin Davis
 */
class LineSegmentIndex {

    private Quadtree index = new Quadtree();

    public LineSegmentIndex() {
    }

    public void add(TaggedLineString line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(LineSegment seg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(LineSegment seg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Object> query(LineSegment querySeg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * ItemVisitor subclass to reduce volume of query results.
 */
class LineSegmentVisitor implements ItemVisitor {

    // MD - only seems to make about a 10% difference in overall time.
    private LineSegment querySeg;

    private ArrayList<Object> items = new ArrayList<Object>();

    public LineSegmentVisitor(LineSegment querySeg) {
        this.querySeg = querySeg;
    }

    public void visitItem(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayList<Object> getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
