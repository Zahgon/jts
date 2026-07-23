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

import java.util.Collection;
import java.util.Iterator;

/**
 * Simplifies a collection of TaggedLineStrings, preserving topology
 * (in the sense that no new intersections are introduced).
 * This class is essentially just a container for the common
 * indexes used by {@link TaggedLineStringSimplifier}.
 */
class TaggedLinesSimplifier {

    private LineSegmentIndex inputIndex = new LineSegmentIndex();

    private LineSegmentIndex outputIndex = new LineSegmentIndex();

    private double distanceTolerance = 0.0;

    public TaggedLinesSimplifier() {
    }

    public void setDistanceTolerance(double distanceTolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void simplify(Collection taggedLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
