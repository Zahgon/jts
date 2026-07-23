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
package org.locationtech.jts.precision;

/**
 * Determines the maximum number of common most-significant
 * bits in the mantissa of one or numbers.
 * Can be used to compute the double-precision number which
 * is represented by the common bits.
 * If there are no common bits, the number computed is 0.0.
 *
 * @version 1.7
 */
public class CommonBits {

    public static long signExpBits(long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int numCommonMostSigMantissaBits(long num1, long num2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long zeroLowerBits(long bits, int nBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getBit(long bits, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isFirst = true;

    private int commonMantissaBitsCount = 53;

    private long commonBits = 0;

    private long commonSignExp;

    public CommonBits() {
    }

    public void add(double num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getCommon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(long bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
