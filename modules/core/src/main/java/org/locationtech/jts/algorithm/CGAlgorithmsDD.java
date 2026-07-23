/*
 * Copyright (c) 2016 Martin Davis.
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
import org.locationtech.jts.math.DD;

/**
 * Implements basic computational geometry algorithms using {@link DD} arithmetic.
 *
 * @author Martin Davis
 */
public class CGAlgorithmsDD {

    private CGAlgorithmsDD() {
    }

    public static int orientationIndex(Coordinate p1, Coordinate p2, Coordinate q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int orientationIndex(double p1x, double p1y, double p2x, double p2y, double qx, double qy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int signOfDet2x2(DD x1, DD y1, DD x2, DD y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int signOfDet2x2(double dx1, double dy1, double dx2, double dy2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A value which is safely greater than the
     * relative round-off error in double-precision numbers
     */
    private static final double DP_SAFE_EPSILON = 1e-15;

    /**
     * A filter for computing the orientation index of three coordinates.
     * <p>
     * If the orientation can be computed safely using standard DP
     * arithmetic, this routine returns the orientation index.
     * Otherwise, a value i > 1 is returned.
     * In this case the orientation index must
     * be computed using some other more robust method.
     * The filter is fast to compute, so can be used to
     * avoid the use of slower robust methods except when they are really needed,
     * thus providing better average performance.
     * <p>
     * Uses an approach due to Jonathan Shewchuk, which is in the public domain.
     *
     * @param pax A coordinate
     * @param pay A coordinate
     * @param pbx B coordinate
     * @param pby B coordinate
     * @param pcx C coordinate
     * @param pcy C coordinate
     * @return the orientation index if it can be computed safely
     * @return i > 1 if the orientation index cannot be computed safely
     */
    private static int orientationIndexFilter(double pax, double pay, double pbx, double pby, double pcx, double pcy) {
        double detsum;
        double detleft = (pax - pcx) * (pby - pcy);
        double detright = (pay - pcy) * (pbx - pcx);
        double det = detleft - detright;
        if (detleft > 0.0) {
            if (detright <= 0.0) {
                return signum(det);
            } else {
                detsum = detleft + detright;
            }
        } else if (detleft < 0.0) {
            if (detright >= 0.0) {
                return signum(det);
            } else {
                detsum = -detleft - detright;
            }
        } else {
            return signum(det);
        }
        double errbound = DP_SAFE_EPSILON * detsum;
        if ((det >= errbound) || (-det >= errbound)) {
            return signum(det);
        }
        return 2;
    }

    private static int signum(double x) {
        if (x > 0)
            return 1;
        if (x < 0)
            return -1;
        return 0;
    }

    public static Coordinate intersection(Coordinate p1, Coordinate p2, Coordinate q1, Coordinate q2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
