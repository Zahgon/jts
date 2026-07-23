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

import java.io.Serializable;

/**
 * Implements extended-precision floating-point numbers
 * which maintain 106 bits (approximately 30 decimal digits) of precision.
 * <p>
 * A DoubleDouble uses a representation containing two double-precision values.
 * A number x is represented as a pair of doubles, x.hi and x.lo,
 * such that the number represented by x is x.hi + x.lo, where
 * <pre>
 *    |x.lo| &lt;= 0.5*ulp(x.hi)
 * </pre>
 * and ulp(y) means "unit in the last place of y".
 * The basic arithmetic operations are implemented using
 * convenient properties of IEEE-754 floating-point arithmetic.
 * <p>
 * The range of values which can be represented is the same as in IEEE-754.
 * The precision of the representable numbers
 * is twice as great as IEEE-754 double precision.
 * <p>
 * The correctness of the arithmetic algorithms relies on operations
 * being performed with standard IEEE-754 double precision and rounding.
 * This is the Java standard arithmetic model, but for performance reasons
 * Java implementations are not
 * constrained to using this standard by default.
 * Some processors (notably the Intel Pentium architecture) perform
 * floating point operations in (non-IEEE-754-standard) extended-precision.
 * A JVM implementation may choose to use the non-standard extended-precision
 * as its default arithmetic mode.
 * To prevent this from happening, this code uses the
 * Java <tt>strictfp</tt> modifier,
 * which forces all operations to take place in the standard IEEE-754 rounding model.
 * <p>
 * The API provides both a set of value-oriented operations
 * and a set of mutating operations.
 * Value-oriented operations treat DoubleDouble values as
 * immutable; operations on them return new objects carrying the result
 * of the operation.  This provides a simple and safe semantics for
 * writing DoubleDouble expressions.  However, there is a performance
 * penalty for the object allocations required.
 * The mutable interface updates object values in-place.
 * It provides optimum memory performance, but requires
 * care to ensure that aliasing errors are not created
 * and constant values are not changed.
 * <p>
 * For example, the following code example constructs three DD instances:
 * two to hold the input values and one to hold the result of the addition.
 * <pre>
 *     DD a = new DD(2.0);
 *     DD b = new DD(3.0);
 *     DD c = a.add(b);
 * </pre>
 * In contrast, the following approach uses only one object:
 * <pre>
 *     DD a = new DD(2.0);
 *     a.selfAdd(3.0);
 * </pre>
 * <p>
 * This implementation uses algorithms originally designed variously by
 * Knuth, Kahan, Dekker, and Linnainmaa.
 * Douglas Priest developed the first C implementation of these techniques.
 * Other more recent C++ implementation are due to Keith M. Briggs and David Bailey et al.
 *
 * <h3>References</h3>
 * <ul>
 * <li>Priest, D., <i>Algorithms for Arbitrary Precision Floating Point Arithmetic</i>,
 * in P. Kornerup and D. Matula, Eds., Proc. 10th Symposium on Computer Arithmetic,
 * IEEE Computer Society Press, Los Alamitos, Calif., 1991.
 * <li>Yozo Hida, Xiaoye S. Li and David H. Bailey,
 * <i>Quad-Double Arithmetic: Algorithms, Implementation, and Application</i>,
 * manuscript, Oct 2000; Lawrence Berkeley National Laboratory Report BNL-46996.
 * <li>David Bailey, <i>High Precision Software Directory</i>;
 * <tt>http://crd.lbl.gov/~dhbailey/mpdist/index.html</tt>
 * </ul>
 *
 * @author Martin Davis
 */
public strictfp final class DD implements Serializable, Comparable, Cloneable {

    /**
     * The value nearest to the constant Pi.
     */
    public static final DD PI = new DD(3.141592653589793116e+00, 1.224646799147353207e-16);

    /**
     * The value nearest to the constant 2 * Pi.
     */
    public static final DD TWO_PI = new DD(6.283185307179586232e+00, 2.449293598294706414e-16);

    /**
     * The value nearest to the constant Pi / 2.
     */
    public static final DD PI_2 = new DD(1.570796326794896558e+00, 6.123233995736766036e-17);

    /**
     * The value nearest to the constant e (the natural logarithm base).
     */
    public static final DD E = new DD(2.718281828459045091e+00, 1.445646891729250158e-16);

    /**
     * A value representing the result of an operation which does not return a valid number.
     */
    public static final DD NaN = new DD(Double.NaN, Double.NaN);

    /**
     * The smallest representable relative difference between two {link @ DoubleDouble} values
     */
    public static final double EPS = 1.23259516440783e-32;

    /* = 2^-106 */
    private static DD createNaN() {
        return new DD(Double.NaN, Double.NaN);
    }

    public static DD valueOf(String str) throws NumberFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DD valueOf(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The value to split a double-precision value on during multiplication
     */
    // 2^27+1, for IEEE double
    private static final double SPLIT = 134217729.0D;

    /**
     * The high-order component of the double-double precision value.
     */
    private double hi = 0.0;

    /**
     * The low-order component of the double-double precision value.
     */
    private double lo = 0.0;

    /**
     * Creates a new DoubleDouble with value 0.0.
     */
    public DD() {
        init(0.0);
    }

    /**
     * Creates a new DoubleDouble with value x.
     *
     * @param x the value to initialize
     */
    public DD(double x) {
        init(x);
    }

    /**
     * Creates a new DoubleDouble with value (hi, lo).
     *
     * @param hi the high-order component
     * @param lo the high-order component
     */
    public DD(double hi, double lo) {
        init(hi, lo);
    }

    /**
     * Creates a new DoubleDouble with value equal to the argument.
     *
     * @param dd the value to initialize
     */
    public DD(DD dd) {
        init(dd);
    }

    /**
     * Creates a new DoubleDouble with value equal to the argument.
     *
     * @param str the value to initialize by
     * @throws NumberFormatException if <tt>str</tt> is not a valid representation of a number
     */
    public DD(String str) throws NumberFormatException {
        this(parse(str));
    }

    public static DD copy(DD dd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final void init(double x) {
        this.hi = x;
        this.lo = 0.0;
    }

    private final void init(double hi, double lo) {
        this.hi = hi;
        this.lo = lo;
    }

    private final void init(DD dd) {
        hi = dd.hi;
        lo = dd.lo;
    }

    /*
  double getHighComponent() { return hi; }
  
  double getLowComponent() { return lo; }
  */
    // Testing only - should not be public
    /*
  public void RENORM()
  {
    double s = hi + lo;
    double err = lo - (s - hi);
    hi = s;
    lo = err;
  }
  */
    public DD setValue(DD value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD setValue(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD add(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD add(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfAdd(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfAdd(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final DD selfAdd(double yhi, double ylo) {
        double H, h, T, t, S, s, e, f;
        S = hi + yhi;
        T = lo + ylo;
        e = S - hi;
        f = T - lo;
        s = S - e;
        t = T - f;
        s = (yhi - e) + (hi - s);
        t = (ylo - f) + (lo - t);
        e = s + T;
        H = S + e;
        h = e + (S - H);
        e = t + h;
        double zhi = H + e;
        double zlo = e + (H - zhi);
        hi = zhi;
        lo = zlo;
        return this;
    }

    public final DD subtract(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD subtract(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfSubtract(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfSubtract(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD negate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD multiply(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD multiply(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfMultiply(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfMultiply(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final DD selfMultiply(double yhi, double ylo) {
        double hx, tx, hy, ty, C, c;
        C = SPLIT * hi;
        hx = C - hi;
        c = SPLIT * yhi;
        hx = C - hx;
        tx = hi - hx;
        hy = c - yhi;
        C = hi * yhi;
        hy = c - hy;
        ty = yhi - hy;
        c = ((((hx * hy - C) + hx * ty) + tx * hy) + tx * ty) + (hi * ylo + lo * yhi);
        double zhi = C + c;
        hx = C - zhi;
        double zlo = c + hx;
        hi = zhi;
        lo = zlo;
        return this;
    }

    public final DD divide(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD divide(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfDivide(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final DD selfDivide(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final DD selfDivide(double yhi, double ylo) {
        double hc, tc, hy, ty, C, c, U, u;
        C = hi / yhi;
        c = SPLIT * C;
        hc = c - C;
        u = SPLIT * yhi;
        hc = c - hc;
        tc = C - hc;
        hy = u - yhi;
        U = C * yhi;
        hy = u - hy;
        ty = yhi - hy;
        u = (((hc * hy - U) + hc * ty) + tc * hy) + tc * ty;
        c = ((((hi - U) - u) + lo) - C * ylo) / yhi;
        u = C + c;
        hi = u;
        lo = (C - u) + c;
        return this;
    }

    public final DD reciprocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD floor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD ceil() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int signum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD rint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD trunc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD sqr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD selfSqr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DD sqr(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DD sqrt(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD pow(int exp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DD determinant(double x1, double y1, double x2, double y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DD determinant(DD x1, DD y1, DD x2, DD y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*------------------------------------------------------------
   *   Ordering Functions
   *------------------------------------------------------------
   */
    public DD min(DD x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DD max(DD x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*------------------------------------------------------------
   *   Conversion Functions
   *------------------------------------------------------------
   */
    public double doubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*------------------------------------------------------------
   *   Predicates
   *------------------------------------------------------------
   */
    public boolean isZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNegative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPositive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean gt(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean ge(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean lt(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean le(DD y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*------------------------------------------------------------
   *   Output
   *------------------------------------------------------------
   */
    private static final int MAX_PRINT_DIGITS = 32;

    private static final DD TEN = DD.valueOf(10.0);

    private static final DD ONE = DD.valueOf(1.0);

    private static final String SCI_NOT_EXPONENT_CHAR = "E";

    private static final String SCI_NOT_ZERO = "0.0E0";

    public String dump() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toStandardNotation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toSciNotation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts the significant digits in the decimal representation of the argument.
     * A decimal point may be optionally inserted in the string of digits
     * (as long as its position lies within the extracted digits
     * - if not, the caller must prepend or append the appropriate zeroes and decimal point).
     *
     * @param y the number to extract ( >= 0)
     * @param decimalPointPos the position in which to insert a decimal point
     * @return the string containing the significant digits and possibly a decimal point
     */
    private String extractSignificantDigits(boolean insertDecimalPoint, int[] magnitude) {
        DD y = this.abs();
        // compute *correct* magnitude of y
        int mag = magnitude(y.hi);
        DD scale = TEN.pow(mag);
        y = y.divide(scale);
        // fix magnitude if off by one
        if (y.gt(TEN)) {
            y = y.divide(TEN);
            mag += 1;
        } else if (y.lt(ONE)) {
            y = y.multiply(TEN);
            mag -= 1;
        }
        int decimalPointPos = mag + 1;
        StringBuffer buf = new StringBuffer();
        int numDigits = MAX_PRINT_DIGITS - 1;
        for (int i = 0; i <= numDigits; i++) {
            if (insertDecimalPoint && i == decimalPointPos) {
                buf.append('.');
            }
            int digit = (int) y.hi;
            //      System.out.println("printDump: [" + i + "] digit: " + digit + "  y: " + y.dump() + "  buf: " + buf);
            /**
             * This should never happen, due to heuristic checks on remainder below
             */
            if (digit < 0 || digit > 9) {
                //        System.out.println("digit > 10 : " + digit);
                //        throw new IllegalStateException("Internal errror: found digit = " + digit);
            }
            /**
             * If a negative remainder is encountered, simply terminate the extraction.
             * This is robust, but maybe slightly inaccurate.
             * My current hypothesis is that negative remainders only occur for very small lo components,
             * so the inaccuracy is tolerable
             */
            if (digit < 0) {
                break;
                // throw new IllegalStateException("Internal errror: found digit = " + digit);
            }
            boolean rebiasBy10 = false;
            char digitChar = 0;
            if (digit > 9) {
                // set flag to re-bias after next 10-shift
                rebiasBy10 = true;
                // output digit will end up being '9'
                digitChar = '9';
            } else {
                digitChar = (char) ('0' + digit);
            }
            buf.append(digitChar);
            y = (y.subtract(DD.valueOf(digit)).multiply(TEN));
            if (rebiasBy10)
                y.selfAdd(TEN);
            boolean continueExtractingDigits = true;
            /**
             * Heuristic check: if the remaining portion of
             * y is non-positive, assume that output is complete
             */
            //      if (y.hi <= 0.0)
            //        if (y.hi < 0.0)
            //        continueExtractingDigits = false;
            /**
             * Check if remaining digits will be 0, and if so don't output them.
             * Do this by comparing the magnitude of the remainder with the expected precision.
             */
            int remMag = magnitude(y.hi);
            if (remMag < 0 && Math.abs(remMag) >= (numDigits - i))
                continueExtractingDigits = false;
            if (!continueExtractingDigits)
                break;
        }
        magnitude[0] = mag;
        return buf.toString();
    }

    /**
     * Creates a string of a given length containing the given character
     *
     * @param ch the character to be repeated
     * @param len the len of the desired string
     * @return the string
     */
    private static String stringOfChar(char ch, int len) {
        StringBuffer buf = new StringBuffer();
        for (int i = 0; i < len; i++) {
            buf.append(ch);
        }
        return buf.toString();
    }

    /**
     * Returns the string for this value if it has a known representation.
     * (E.g. NaN or 0.0)
     *
     * @return the string for this special number
     * or null if the number is not a special number
     */
    private String getSpecialNumberString() {
        if (isZero())
            return "0.0";
        if (isNaN())
            return "NaN ";
        return null;
    }

    /**
     * Determines the decimal magnitude of a number.
     * The magnitude is the exponent of the greatest power of 10 which is less than
     * or equal to the number.
     *
     * @param x the number to find the magnitude of
     * @return the decimal magnitude of x
     */
    private static int magnitude(double x) {
        double xAbs = Math.abs(x);
        double xLog10 = Math.log(xAbs) / Math.log(10);
        int xMag = (int) Math.floor(xLog10);
        /**
         * Since log computation is inexact, there may be an off-by-one error
         * in the computed magnitude.
         * Following tests that magnitude is correct, and adjusts it if not
         */
        double xApprox = Math.pow(10, xMag);
        if (xApprox * 10 <= xAbs)
            xMag += 1;
        return xMag;
    }

    /*------------------------------------------------------------
   *   Input
   *------------------------------------------------------------
   */
    public static DD parse(String str) throws NumberFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
