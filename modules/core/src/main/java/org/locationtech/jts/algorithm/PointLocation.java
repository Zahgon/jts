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
package org.locationtech.jts.algorithm;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Location;

/**
 * Functions for locating points within basic geometric
 * structures such as line segments, lines and rings.
 *
 * @author Martin Davis
 */
public class PointLocation {

    public static boolean isOnSegment(Coordinate p, Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOnLine(Coordinate p, Coordinate[] line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOnLine(Coordinate p, CoordinateSequence line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInRing(Coordinate p, Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int locateInRing(Coordinate p, Coordinate[] ring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
