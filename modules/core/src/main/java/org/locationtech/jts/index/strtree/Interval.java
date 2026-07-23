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
package org.locationtech.jts.index.strtree;

import org.locationtech.jts.util.Assert;

/**
 * A contiguous portion of 1D-space. Used internally by SIRtree.
 * @see SIRtree
 *
 * @version 1.7
 */
public class Interval {

    public Interval(Interval other) {
        this(other.min, other.max);
    }

    public Interval(double min, double max) {
        Assert.isTrue(min <= max);
        this.min = min;
        this.max = max;
    }

    private double min;

    private double max;

    public double getCentre() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Interval expandToInclude(Interval other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Interval other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* (non-Javadoc)
   * @see java.lang.Object#hashCode()
   */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
