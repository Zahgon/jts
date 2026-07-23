/*
 * Copyright (c) 2020 Martin Davis
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.overlayarea;

import org.locationtech.jts.geom.Coordinate;

/**
 * Functions to compute the partial area term for an edge vector
 * starting at an intersection vertex or a contained vertex.
 * <p>
 * An edge vector implicitly defined two derived vectors:
 * <ul>
 * <li>A <b>unit tangent vector</b> originating at the start point and parallel to the edge vector</li>
 * <li>A <b>unit normal vector</b> originating at the start point and perpendicular to the edge,
 * pointing into the polygon</li>
 * </ul>
 * Note that an edge vector has no notion of its length.
 * The terminating coordinate is only provided to establish the direction of the vector.
 *
 * @author Martin Davis
 */
class EdgeVector {

    public static double area2Term(Coordinate p0, Coordinate p1, boolean isInteriorToRight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double area2Term(double x0, double y0, double x1, double y1, boolean isInteriorToRight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double area2Term(Coordinate v, Coordinate d0, Coordinate d1, boolean isInteriorToRight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double area2Term(double vx, double vy, double x0, double y0, double x1, double y1, boolean isInteriorToRight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
