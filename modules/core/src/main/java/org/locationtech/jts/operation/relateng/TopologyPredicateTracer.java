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
 * Traces the evaluation of a {@link TopologyPredicate}.
 *
 * @author mdavis
 */
public class TopologyPredicateTracer {

    public static TopologyPredicate trace(TopologyPredicate pred) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TopologyPredicateTracer() {
    }

    private static class PredicateTracer implements TopologyPredicate {

        private TopologyPredicate pred;

        private PredicateTracer(TopologyPredicate pred) {
            this.pred = pred;
        }

        public String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean requireSelfNoding() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean requireInteraction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean requireCovers(boolean isSourceA) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean requireExteriorCheck(boolean isSourceA) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void init(int dimA, int dimB) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void init(Envelope envA, Envelope envB) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void updateDimension(int locA, int locB, int dimension) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean isDimChanged(int locA, int locB, int dimension) {
            if (pred instanceof IMPredicate) {
                return ((IMPredicate) pred).isDimChanged(locA, locB, dimension);
            }
            return false;
        }

        private void checkValue(String source) {
            if (pred.isKnown()) {
                System.out.println(name() + " = " + pred.value() + " based on " + source);
            }
        }

        @Override
        public void finish() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isKnown() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
