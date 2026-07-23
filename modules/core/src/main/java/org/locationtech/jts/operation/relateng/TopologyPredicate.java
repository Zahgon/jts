/*
 * Copyright (c) 2022 Martin Davis.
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

import org.locationtech.jts.geom.Envelope;

/**
 * The API for strategy classes implementing
 * spatial predicates based on the DE-9IM topology model.
 * Predicate values for specific geometry pairs can be evaluated by {@link RelateNG}.
 *
 * @author Martin Davis
 */
public interface TopologyPredicate {

    /**
     * Gets the name of the predicate.
     *
     * @return the predicate name
     */
    String name();

    default boolean requireSelfNoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean requireInteraction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean requireCovers(boolean isSourceA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean requireExteriorCheck(boolean isSourceA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void init(int dimA, int dimB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void init(Envelope envA, Envelope envB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates the entry in the DE-9IM intersection matrix
     * for given {@link Location}s in the input geometries.
     * <p>
     * If this method is called with a {@link Dimension} value
     * which is less than the current value for the matrix entry,
     * the implementing class should avoid changing the entry
     * if this would cause information loss.
     *
     * @param locA the location on the A axis of the matrix
     * @param locB the location on the B axis of the matrix
     * @param dimension the dimension value for the entry
     *
     * @see Dimension
     * @see Location
     */
    void updateDimension(int locA, int locB, int dimension);

    /**
     * Indicates that the value of the predicate can be finalized
     * based on its current state.
     */
    void finish();

    /**
     * Tests if the predicate value is known.
     *
     * @return true if the result is known
     */
    boolean isKnown();

    /**
     * Gets the current value of the predicate result.
     * The value is only valid if {@link #isKnown()} is true.
     *
     * @return the predicate result value
     */
    boolean value();
}
