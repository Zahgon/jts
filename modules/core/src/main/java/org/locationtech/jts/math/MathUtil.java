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
package org.locationtech.jts.math;

import java.util.Random;

/**
 * Various utility functions for mathematical and numerical operations.
 *
 * @author mbdavis
 */
public class MathUtil {

    public static double clamp(double x, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int clamp(int x, int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int clampMax(int x, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int ceil(int num, int denom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final double LOG_10 = Math.log(10);

    public static double log10(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int wrap(int index, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double average(double x1, double x2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double max(double v1, double v2, double v3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double max(double v1, double v2, double v3, double v4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double min(double v1, double v2, double v3, double v4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The inverse of the Golden Ratio phi.
     */
    public static final double PHI_INV = (Math.sqrt(5) - 1.0) / 2.0;

    public static double quasirandom(double curr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double quasirandom(double curr, double alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] shuffle(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
