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
package org.locationtech.jts.index.quadtree;

/**
 * DoubleBits manipulates Double numbers
 * by using bit manipulation and bit-field extraction.
 * For some operations (such as determining the exponent)
 * this is more accurate than using mathematical operations
 * (which suffer from round-off error).
 * <p>
 * The algorithms and constants in this class
 * apply only to IEEE-754 double-precision floating point format.
 *
 * @version 1.7
 */
public class DoubleBits {

    public static final int EXPONENT_BIAS = 1023;

    public static double powerOf2(int exp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int exponent(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double truncateToPowerOfTwo(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toBinaryString(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double maximumCommonMantissa(double d1, double d2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double x;

    private long xBits;

    public DoubleBits(double x) {
        this.x = x;
        xBits = Double.doubleToLongBits(x);
    }

    public double getDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int biasedExponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getExponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zeroLowerBits(int nBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBit(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numCommonMantissaBits(DoubleBits db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
