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
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Location;

/**
 * Creates predicate instances for evaluating OGC-standard named topological relationships.
 * Predicates can be evaluated for geometries using {@link RelateNG}.
 *
 * @author Martin Davis
 */
public interface RelatePredicate {

    public static TopologyPredicate intersects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate disjoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate contains() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate within() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate covers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate coveredBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate crosses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate equalsTopo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate overlaps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate touches() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TopologyPredicate matches(String imPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
