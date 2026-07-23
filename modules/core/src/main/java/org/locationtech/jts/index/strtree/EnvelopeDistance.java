/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.index.strtree;

import org.locationtech.jts.geom.Envelope;

/**
 * Functions for computing distances between {@link Envelope}s.
 *
 * @author mdavis
 */
public class EnvelopeDistance {

    public static double maximumDistance(Envelope env1, Envelope env2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double distance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.hypot(dx, dy);
    }

    public static double minMaxDistance(Envelope a, Envelope b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the maximum distance between two line segments.
     *
     * @param ax1 x ordinate of first endpoint of segment 1
     * @param ay1 y ordinate of first endpoint of segment 1
     * @param ax2 x ordinate of second endpoint of segment 1
     * @param ay2 y ordinate of second endpoint of segment 1
     * @param bx1 x ordinate of first endpoint of segment 2
     * @param by1 y ordinate of first endpoint of segment 2
     * @param bx2 x ordinate of second endpoint of segment 2
     * @param by2 y ordinate of second endpoint of segment 2
     * @return maximum distance between the segments
     */
    private static double maxDistance(double ax1, double ay1, double ax2, double ay2, double bx1, double by1, double bx2, double by2) {
        double dist = distance(ax1, ay1, bx1, by1);
        dist = Math.max(dist, distance(ax1, ay1, bx2, by2));
        dist = Math.max(dist, distance(ax2, ay2, bx1, by1));
        dist = Math.max(dist, distance(ax2, ay2, bx2, by2));
        return dist;
    }
}
