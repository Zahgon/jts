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
package org.locationtech.jts.operation.overlay.snap;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.operation.overlay.OverlayOp;

/**
 * Performs an overlay operation using snapping and enhanced precision
 * to improve the robustness of the result.
 * This class only uses snapping
 * if an error is detected when running the standard JTS overlay code.
 * Errors detected include thrown exceptions
 * (in particular, {@link TopologyException})
 * and invalid overlay computations.
 *
 * @author Martin Davis
 * @version 1.7
 */
public class SnapIfNeededOverlayOp {

    public static Geometry overlayOp(Geometry g0, Geometry g1, int opCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersection(Geometry g0, Geometry g1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry union(Geometry g0, Geometry g1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry difference(Geometry g0, Geometry g1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry symDifference(Geometry g0, Geometry g1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry[] geom = new Geometry[2];

    public SnapIfNeededOverlayOp(Geometry g1, Geometry g2) {
        geom[0] = g1;
        geom[1] = g2;
    }

    public Geometry getResultGeometry(int opCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
