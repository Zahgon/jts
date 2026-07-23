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
package org.locationtech.jts.operation.buffer;

import org.locationtech.jts.algorithm.Angle;

/**
 * A value class containing the parameters which
 * specify how a buffer should be constructed.
 * <p>
 * The parameters allow control over:
 * <ul>
 * <li>Quadrant segments (accuracy of approximation for circular arcs)
 * <li>End Cap style
 * <li>Join style
 * <li>Mitre limit
 * <li>whether the buffer is single-sided
 * </ul>
 *
 * @author Martin Davis
 */
public class BufferParameters {

    /**
     * Specifies a round line buffer end cap style.
     */
    public static final int CAP_ROUND = 1;

    /**
     * Specifies a flat line buffer end cap style.
     */
    public static final int CAP_FLAT = 2;

    /**
     * Specifies a square line buffer end cap style.
     */
    public static final int CAP_SQUARE = 3;

    /**
     * Specifies a round join style.
     */
    public static final int JOIN_ROUND = 1;

    /**
     * Specifies a mitre join style.
     */
    public static final int JOIN_MITRE = 2;

    /**
     * Specifies a bevel join style.
     */
    public static final int JOIN_BEVEL = 3;

    /**
     * The default number of facets into which to divide a fillet of 90 degrees.
     * A value of 8 gives less than 2% max error in the buffer distance.
     * For a max error of &lt; 1%, use QS = 12.
     * For a max error of &lt; 0.1%, use QS = 18.
     */
    public static final int DEFAULT_QUADRANT_SEGMENTS = 8;

    /**
     * The default mitre limit
     * Allows fairly pointy mitres.
     */
    public static final double DEFAULT_MITRE_LIMIT = 5.0;

    /**
     * The default simplify factor
     * Provides an accuracy of about 1%, which matches the accuracy of the default Quadrant Segments parameter.
     */
    public static final double DEFAULT_SIMPLIFY_FACTOR = 0.01;

    private int quadrantSegments = DEFAULT_QUADRANT_SEGMENTS;

    private int endCapStyle = CAP_ROUND;

    private int joinStyle = JOIN_ROUND;

    private double mitreLimit = DEFAULT_MITRE_LIMIT;

    private boolean isSingleSided = false;

    private double simplifyFactor = DEFAULT_SIMPLIFY_FACTOR;

    /**
     * Creates a default set of parameters
     */
    public BufferParameters() {
    }

    /**
     * Creates a set of parameters with the
     * given quadrantSegments value.
     *
     * @param quadrantSegments the number of quadrant segments to use
     */
    public BufferParameters(int quadrantSegments) {
        setQuadrantSegments(quadrantSegments);
    }

    /**
     * Creates a set of parameters with the
     * given quadrantSegments and endCapStyle values.
     *
     * @param quadrantSegments the number of quadrant segments to use
     * @param endCapStyle the end cap style to use
     */
    public BufferParameters(int quadrantSegments, int endCapStyle) {
        setQuadrantSegments(quadrantSegments);
        setEndCapStyle(endCapStyle);
    }

    /**
     * Creates a set of parameters with the
     * given parameter values.
     *
     * @param quadrantSegments the number of quadrant segments to use
     * @param endCapStyle the end cap style to use
     * @param joinStyle the join style to use
     * @param mitreLimit the mitre limit to use
     */
    public BufferParameters(int quadrantSegments, int endCapStyle, int joinStyle, double mitreLimit) {
        setQuadrantSegments(quadrantSegments);
        setEndCapStyle(endCapStyle);
        setJoinStyle(joinStyle);
        setMitreLimit(mitreLimit);
    }

    public int getQuadrantSegments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQuadrantSegments(int quadSegs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double bufferDistanceError(int quadSegs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEndCapStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndCapStyle(int endCapStyle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJoinStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJoinStyle(int joinStyle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMitreLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMitreLimit(double mitreLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSingleSided(boolean isSingleSided) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSingleSided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getSimplifyFactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSimplifyFactor(double simplifyFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BufferParameters copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
