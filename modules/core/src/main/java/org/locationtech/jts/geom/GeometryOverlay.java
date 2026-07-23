/*
 * Copyright (c) 2020 Martin Davis.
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

import org.locationtech.jts.geom.util.GeometryCollectionMapper;
import org.locationtech.jts.geom.util.GeometryMapper;
import org.locationtech.jts.operation.overlay.OverlayOp;
import org.locationtech.jts.operation.overlay.snap.SnapIfNeededOverlayOp;
import org.locationtech.jts.operation.overlayng.OverlayNGRobust;
import org.locationtech.jts.operation.union.UnaryUnionOp;

/**
 * Internal class which encapsulates the runtime switch to use OverlayNG,
 * and some additional extensions for optimization and GeometryCollection handling.
 * <p>
 * This class allows the {@link Geometry} overlay methods to be
 * switched between the original algorithm and the modern OverlayNG codebase
 * via a system property <code>jts.overlay</code>.
 * <ul>
 * <li><code>jts.overlay=old</code> - (default) use original overlay algorithm
 * <li><code>jts.overlay=ng</code> - use OverlayNG
 * </ul>
 *
 * @author mdavis
 */
class GeometryOverlay {

    public static String OVERLAY_PROPERTY_NAME = "jts.overlay";

    public static String OVERLAY_PROPERTY_VALUE_NG = "ng";

    public static String OVERLAY_PROPERTY_VALUE_OLD = "old";

    /**
     * Currently the original JTS overlay implementation is the default
     */
    public static boolean OVERLAY_NG_DEFAULT = false;

    private static boolean isOverlayNG = OVERLAY_NG_DEFAULT;

    static {
        setOverlayImpl(System.getProperty(OVERLAY_PROPERTY_NAME));
    }

    static void setOverlayImpl(String overlayImplCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry overlay(Geometry a, Geometry b, int opCode) {
        if (isOverlayNG) {
            return OverlayNGRobust.overlay(a, b, opCode);
        } else {
            return SnapIfNeededOverlayOp.overlayOp(a, b, opCode);
        }
    }

    static Geometry difference(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry intersection(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry symDifference(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry union(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry union(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
