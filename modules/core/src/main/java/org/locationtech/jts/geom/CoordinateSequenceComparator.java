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
package org.locationtech.jts.geom;

import java.util.Comparator;

/**
 * Compares two {@link CoordinateSequence}s.
 * For sequences of the same dimension, the ordering is lexicographic.
 * Otherwise, lower dimensions are sorted before higher.
 * The dimensions compared can be limited; if this is done
 * ordinate dimensions above the limit will not be compared.
 * <p>
 * If different behaviour is required for comparing size, dimension, or
 * coordinate values, any or all methods can be overridden.
 */
public class CoordinateSequenceComparator implements Comparator {

    public static int compare(double a, double b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The number of dimensions to test
     */
    protected int dimensionLimit;

    /**
     * Creates a comparator which will test all dimensions.
     */
    public CoordinateSequenceComparator() {
        dimensionLimit = Integer.MAX_VALUE;
    }

    /**
     * Creates a comparator which will test only the specified number of dimensions.
     *
     * @param dimensionLimit the number of dimensions to test
     */
    public CoordinateSequenceComparator(int dimensionLimit) {
        this.dimensionLimit = dimensionLimit;
    }

    public int compare(Object o1, Object o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int compareCoordinate(CoordinateSequence s1, CoordinateSequence s2, int i, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
