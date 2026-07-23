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

import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Location;

/**
 * The base class for relate topological predicates
 * with a boolean value.
 * Implements tri-state logic for the predicate value,
 * to detect when the final value has been determined.
 *
 * @author Martin Davis
 */
abstract class BasicPredicate implements TopologyPredicate {

    private static final int UNKNOWN = -1;

    private static final int FALSE = 0;

    private static final int TRUE = 1;

    private static boolean isKnown(int value) {
        return value > UNKNOWN;
    }

    private static boolean toBoolean(int value) {
        return value == TRUE;
    }

    private static int toValue(boolean val) {
        return val ? TRUE : FALSE;
    }

    public static boolean isIntersection(int locA, int locB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int value = UNKNOWN;

    /*
  public boolean isSelfNodingRequired() {
    return false;
  }
  */
    @Override
    public boolean isKnown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setValue(boolean val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setValue(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setValueIf(boolean value, boolean cond) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void require(boolean cond) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void requireCovers(Envelope a, Envelope b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
