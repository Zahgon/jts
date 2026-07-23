/*
 * Copyright (c) 2023 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.relateng;

import org.locationtech.jts.geom.Dimension;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.Location;

/**
 * A base class for predicates which are
 * determined using entries in a {@link IntersectionMatrix}.
 *
 * @author Martin Davis
 */
abstract class IMPredicate extends BasicPredicate {

    public static boolean isDimsCompatibleWithCovers(int dim0, int dim1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final int DIM_UNKNOWN = Dimension.DONTCARE;

    protected int dimA;

    protected int dimB;

    protected IntersectionMatrix intMatrix;

    public IMPredicate() {
        intMatrix = new IntersectionMatrix();
        //-- E/E is always dim = 2
        intMatrix.set(Location.EXTERIOR, Location.EXTERIOR, Dimension.A);
    }

    @Override
    public void init(int dimA, int dimB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateDimension(int locA, int locB, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDimChanged(int locA, int locB, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests whether predicate evaluation can be short-circuited
     * due to the current state of the matrix providing
     * enough information to determine the predicate value.
     * <p>
     * If this value is true then {@link valueIM()}
     * must provide the correct result of the predicate.
     *
     * @return true if the predicate value is determined
     */
    protected abstract boolean isDetermined();

    protected boolean intersectsExteriorOf(boolean isA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isIntersects(int locA, int locB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isKnown(int locA, int locB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDimension(int locA, int locB, int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDimension(int locA, int locB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the value of the predicate according to the current
     * intersection matrix state.
     *
     * @return the current predicate value
     */
    protected abstract boolean valueIM();

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
