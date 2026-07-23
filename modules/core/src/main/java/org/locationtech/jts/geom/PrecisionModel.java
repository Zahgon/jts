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
package org.locationtech.jts.geom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.locationtech.jts.io.WKTWriter;

/**
 *  Specifies the precision model of the {@link Coordinate}s in a {@link Geometry}.
 *  In other words, specifies the grid of allowable points for a <code>Geometry</code>.
 *  A precision model may be <b>floating</b> ({@link #FLOATING} or {@link #FLOATING_SINGLE}),
 *  in which case normal floating-point value semantics apply.
 *  <p>
 *  For a {@link #FIXED} precision model the {@link #makePrecise(Coordinate)} method allows rounding a coordinate to
 *  a "precise" value; that is, one whose
 *   precision is known exactly.
 * <p>
 *  Coordinates are assumed to be precise in geometries.
 *  That is, the coordinates are assumed to be rounded to the
 *  precision model given for the geometry.
 *  All internal operations
 *  assume that coordinates are rounded to the precision model.
 *  Constructive methods (such as boolean operations) always round computed
 *  coordinates to the appropriate precision model.
 *  <p>
 *  Three types of precision model are supported:
 *  <ul>
 *  <li>FLOATING - represents full double precision floating point.
 *  This is the default precision model used in JTS
 *  <li>FLOATING_SINGLE - represents single precision floating point.
 *  <li>FIXED - represents a model with a fixed number of decimal places.
 *   A Fixed Precision Model is specified by a <b>scale factor</b>.
 *   The scale factor specifies the size of the grid which numbers are rounded to.
 *   Input coordinates are mapped to fixed coordinates according to the following
 *   equations:
 *     <UL>
 *       <LI> jtsPt.x = round( (inputPt.x * scale ) / scale
 *       <LI> jtsPt.y = round( (inputPt.y * scale ) / scale
 *     </UL>
 *  </ul>
 *  For example, to specify 3 decimal places of precision, use a scale factor
 *  of 1000. To specify -3 decimal places of precision (i.e. rounding to
 *  the nearest 1000), use a scale factor of 0.001.
 *  <p>
 *  It is also supported to specify a precise <b>grid size</b>
 *  by providing it as a negative scale factor.
 *  This allows setting a precise grid size rather than using a fractional scale,
 *  which provides more accurate and robust rounding.
 *  For example, to specify rounding to the nearest 1000 use a scale factor of -1000.
 *  <p>
 *  Coordinates are represented internally as Java double-precision values.
 *  Java uses the IEEE-394 floating point standard, which
 *  provides 53 bits of precision. (Thus the maximum precisely representable
 *  <i>integer</i> is 9,007,199,254,740,992 - or almost 16 decimal digits of precision).
 *
 * @version 1.7
 */
public class PrecisionModel implements Serializable, Comparable {

    public static PrecisionModel mostPrecise(PrecisionModel pm1, PrecisionModel pm2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long serialVersionUID = 7777263578777803835L;

    /**
     * The types of Precision Model which JTS supports.
     */
    public static class Type implements Serializable {

        private static final long serialVersionUID = -5528602631731589822L;

        private static Map nameToTypeMap = new HashMap();

        public Type(String name) {
            this.name = name;
            nameToTypeMap.put(name, this);
        }

        private String name;

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /*
     * Ssee http://www.javaworld.com/javaworld/javatips/jw-javatip122.html
     */
        private Object readResolve() {
            return nameToTypeMap.get(name);
        }
    }

    /**
     * Fixed Precision indicates that coordinates have a fixed number of decimal places.
     * The number of decimal places is determined by the log10 of the scale factor.
     */
    public static final Type FIXED = new Type("FIXED");

    /**
     * Floating precision corresponds to the standard Java
     * double-precision floating-point representation, which is
     * based on the IEEE-754 standard
     */
    public static final Type FLOATING = new Type("FLOATING");

    /**
     * Floating single precision corresponds to the standard Java
     * single-precision floating-point representation, which is
     * based on the IEEE-754 standard
     */
    public static final Type FLOATING_SINGLE = new Type("FLOATING SINGLE");

    /**
     *  The maximum precise value representable in a double. Since IEE754
     *  double-precision numbers allow 53 bits of mantissa, the value is equal to
     *  2^53 - 1.  This provides <i>almost</i> 16 decimal digits of precision.
     */
    public final static double maximumPreciseValue = 9007199254740992.0;

    /**
     * The type of PrecisionModel this represents.
     */
    private Type modelType;

    /**
     * The scale factor which determines the number of decimal places in fixed precision.
     */
    private double scale;

    /**
     * If non-zero, the precise grid size specified.
     * In this case, the scale is also valid and is computed from the grid size.
     * If zero, the scale is used to compute the grid size where needed.
     */
    private double gridSize;

    /**
     * Creates a <code>PrecisionModel</code> with a default precision
     * of FLOATING.
     */
    public PrecisionModel() {
        // default is floating precision
        modelType = FLOATING;
    }

    /**
     * Creates a <code>PrecisionModel</code> that specifies
     * an explicit precision model type.
     * If the model type is FIXED the scale factor will default to 1.
     *
     * @param modelType the type of the precision model
     */
    public PrecisionModel(Type modelType) {
        this.modelType = modelType;
        if (modelType == FIXED) {
            setScale(1.0);
        }
    }

    /**
     *   Creates a <code>PrecisionModel</code> that specifies Fixed precision.
     *   Fixed-precision coordinates are represented as precise internal coordinates,
     *   which are rounded to the grid defined by the scale factor.
     *
     * @param  scale    amount by which to multiply a coordinate after subtracting
     *       the offset, to obtain a precise coordinate
     * @param  offsetX  not used.
     * @param  offsetY  not used.
     *
     *  @deprecated offsets are no longer supported, since internal representation is rounded floating point
     */
    public PrecisionModel(double scale, double offsetX, double offsetY) {
        modelType = FIXED;
        setScale(scale);
    }

    /**
     *   Creates a <code>PrecisionModel</code> that specifies Fixed precision.
     *   Fixed-precision coordinates are represented as precise internal coordinates,
     *   which are rounded to the grid defined by the scale factor.
     *   The provided scale may be negative, to specify an exact grid size.
     *   The scale is then computed as the reciprocal.
     *
     * @param  scale amount by which to multiply a coordinate after subtracting
     *       the offset, to obtain a precise coordinate.  Must be non-zero.
     */
    public PrecisionModel(double scale) {
        modelType = FIXED;
        setScale(scale);
    }

    /**
     *  Copy constructor to create a new <code>PrecisionModel</code>
     *  from an existing one.
     */
    public PrecisionModel(PrecisionModel pm) {
        modelType = pm.modelType;
        scale = pm.scale;
        gridSize = pm.gridSize;
    }

    public boolean isFloating() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaximumSignificantDigits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double gridSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Sets the multiplying factor used to obtain a precise coordinate.
     * This method is private because PrecisionModel is an immutable (value) type.
     */
    private void setScale(double scale) {
        /**
         * A negative scale indicates the grid size is being set.
         * The scale is set as well, as the reciprocal.
         */
        if (scale < 0) {
            gridSize = Math.abs(scale);
            this.scale = 1.0 / gridSize;
        } else {
            this.scale = Math.abs(scale);
            /**
             * Leave gridSize as 0, to ensure it is computed using scale
             */
            gridSize = 0.0;
        }
    }

    public double getOffsetX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getOffsetY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void toInternal(Coordinate external, Coordinate internal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate toInternal(Coordinate external) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate toExternal(Coordinate internal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void toExternal(Coordinate internal, Coordinate external) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double makePrecise(double val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void makePrecise(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* (non-Javadoc)
   * @see java.lang.Object#hashCode()
   */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
