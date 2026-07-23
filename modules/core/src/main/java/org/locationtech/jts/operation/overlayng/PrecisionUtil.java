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
package org.locationtech.jts.operation.overlayng;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateFilter;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.OrdinateFormat;
import org.locationtech.jts.math.MathUtil;

/**
 * Functions for computing precision model scale factors
 * that ensure robust geometry operations.
 * In particular, these can be used to
 * automatically determine appropriate scale factors for operations
 * using limited-precision noding (such as {@link OverlayNG}).
 * <p>
 * WARNING: the <code>inherentScale</code> and <code>robustScale</code>
 * functions can be very slow, due to the method used to determine
 * number of decimal places of a number.
 * These are not recommended for production use.
 *
 * @author Martin Davis
 */
public class PrecisionUtil {

    /**
     * A number of digits of precision which leaves some computational "headroom"
     * to ensure robust evaluation of certain double-precision floating point geometric operations.
     *
     * This value should be less than the maximum decimal precision of double-precision values (16).
     */
    public static int MAX_ROBUST_DP_DIGITS = 14;

    public static PrecisionModel robustPM(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double safeScale(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double safeScale(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double safeScale(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines the maximum magnitude (absolute value) of the bounds of an
     * of an envelope.
     * This is equal to the largest ordinate value
     * which must be accommodated by a scale factor.
     *
     * @param env an envelope
     * @return the value of the maximum bound magnitude
     */
    private static double maxBoundMagnitude(Envelope env) {
        return MathUtil.max(Math.abs(env.getMaxX()), Math.abs(env.getMaxY()), Math.abs(env.getMinX()), Math.abs(env.getMinY()));
    }

    // TODO: move to PrecisionModel?
    /**
     * Computes the scale factor which will
     * produce a given number of digits of precision (significant digits)
     * when used to round the given number.
     * <p>
     * For example: to provide 5 decimal digits of precision
     * for the number 123.456 the precision scale factor is 100;
     * for 3 digits of precision the scale factor is 1;
     * for 2 digits of precision the scale factor is 0.1.
     * <p>
     * Rounding to the scale factor can be performed with {@link PrecisionModel#round}
     *
     * @param value a number to be rounded
     * @param precisionDigits the number of digits of precision required
     * @return scale factor which provides the required number of digits of precision
     *
     * @see PrecisionModel.round
     */
    private static double precisionScale(double value, int precisionDigits) {
        // the smallest power of 10 greater than the value
        int magnitude = (int) (Math.log(value) / Math.log(10) + 1.0);
        int precDigits = precisionDigits - magnitude;
        double scaleFactor = Math.pow(10.0, precDigits);
        return scaleFactor;
    }

    public static double inherentScale(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double inherentScale(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double inherentScale(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
  // this doesn't work
  private static int BADnumDecimals(double value) {
    double val = Math.abs(value);
    double frac = val - Math.floor(val);
    int numDec = 0;
    while (frac > 0 && numDec < MAX_PRECISION_DIGITS) {
      double mul10 = 10 * frac;
      frac = mul10 - Math.floor(mul10);
      numDec ++;
    }
    return numDec;
  }
  */
    /**
     * Determines the
     * number of decimal places represented in a double-precision
     * number (as determined by Java).
     * This uses the Java double-precision print routine
     * to determine the number of decimal places,
     * This is likely not optimal for performance,
     * but should be accurate and portable.
     *
     * @param value a numeric value
     * @return the number of decimal places in the value
     */
    private static int numberOfDecimals(double value) {
        /**
         * Ensure that scientific notation is NOT used
         * (it would skew the number of fraction digits)
         */
        String s = OrdinateFormat.DEFAULT.format(value);
        if (s.endsWith(".0"))
            return 0;
        int len = s.length();
        int decIndex = s.indexOf('.');
        if (decIndex <= 0)
            return 0;
        return len - decIndex - 1;
    }

    /**
     * Applies the inherent scale calculation
     * to every ordinate in a geometry.
     * <p>
     * WARNING: this is very slow.
     *
     * @author Martin Davis
     */
    private static class InherentScaleFilter implements CoordinateFilter {

        private double scale = 0;

        public double getScale() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void filter(Coordinate coord) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void updateScaleMax(double value) {
            double scaleVal = PrecisionUtil.inherentScale(value);
            if (scaleVal > scale) {
                //System.out.println("Value " + value + " has scale: " + scaleVal);
                scale = scaleVal;
            }
        }
    }

    public static PrecisionModel robustPM(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double robustScale(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double robustScale(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double robustScale(double inherentScale, double safeScale) {
        /**
         * Use safe scale if lower,
         * since it is important to preserve some precision for robustness
         */
        if (inherentScale <= safeScale) {
            return inherentScale;
        }
        //System.out.println("Scale = " + scale);
        return safeScale;
    }
}
