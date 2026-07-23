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

import org.locationtech.jts.geom.IntersectionMatrix;

/**
 * Evaluates the full relate {@link IntersectionMatrix}.
 * @author mdavis
 */
class RelateMatrixPredicate extends IMPredicate {

    public RelateMatrixPredicate() {
    }

    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean requireInteraction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDetermined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean valueIM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntersectionMatrix getIM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
