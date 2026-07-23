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
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.math.MathUtil;

/**
 * Functions to compute distance between basic geometric structures.
 *
 * @author Martin Davis
 */
public class Distance {

    public static double segmentToSegment(Coordinate A, Coordinate B, Coordinate C, Coordinate D) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double pointToSegmentString(Coordinate p, Coordinate[] line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double pointToSegment(Coordinate p, Coordinate A, Coordinate B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double pointToLinePerpendicular(Coordinate p, Coordinate A, Coordinate B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double pointToLinePerpendicularSigned(Coordinate p, Coordinate A, Coordinate B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
