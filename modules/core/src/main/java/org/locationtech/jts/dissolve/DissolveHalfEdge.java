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
package org.locationtech.jts.dissolve;

import org.locationtech.jts.edgegraph.MarkHalfEdge;
import org.locationtech.jts.geom.Coordinate;

/**
 * A HalfEdge which carries information
 * required to support {@link LineDissolver}.
 *
 * @author Martin Davis
 */
class DissolveHalfEdge extends MarkHalfEdge {

    private boolean isStart = false;

    public DissolveHalfEdge(Coordinate orig) {
        super(orig);
    }

    public boolean isStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
