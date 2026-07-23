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
package org.locationtech.jts.index.bintree;

/**
 * Represents an (1-dimensional) closed interval on the Real number line.
 *
 * @version 1.7
 */
public class Interval {

    public double min, max;

    public Interval() {
        min = 0.0;
        max = 0.0;
    }

    public Interval(double min, double max) {
        init(min, max);
    }

    public Interval(Interval interval) {
        init(interval.min, interval.max);
    }

    public void init(double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expandToInclude(Interval interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlaps(Interval interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlaps(double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Interval interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(double p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
