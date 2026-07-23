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
package org.locationtech.jts.geom.util;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.util.Assert;

/**
 * Represents an affine transformation on the 2D Cartesian plane.
 * It can be used to transform a {@link Coordinate} or {@link Geometry}.
 * An affine transformation is a mapping of the 2D plane into itself
 * via a series of transformations of the following basic types:
 * <ul>
 * <li>reflection (through a line)
 * <li>rotation (around the origin)
 * <li>scaling (relative to the origin)
 * <li>shearing (in both the X and Y directions)
 * <li>translation
 * </ul>
 * In general, affine transformations preserve straightness and parallel lines,
 * but do not preserve distance or shape.
 * <p>
 * An affine transformation can be represented by a 3x3
 * matrix in the following form:
 * <blockquote><pre>
 * T = | m00 m01 m02 |
 *     | m10 m11 m12 |
 *     |  0   0   1  |
 * </pre></blockquote>
 * A coordinate P = (x, y) can be transformed to a new coordinate P' = (x', y')
 * by representing it as a 3x1 matrix and using matrix multiplication to compute:
 * <blockquote><pre>
 * | x' |  = T x | x |
 * | y' |        | y |
 * | 1  |        | 1 |
 * </pre></blockquote>
 * <h3>Transformation Composition</h3>
 * Affine transformations can be composed using the {@link #compose} method.
 * Composition is computed via multiplication of the
 * transformation matrices, and is defined as:
 * <blockquote><code>
 * A.compose(B) = T<sub>B</sub> x T<sub>A</sub>
 * </code></blockquote>
 * This produces a transformation whose effect is that of A followed by B.
 * The methods {@link #reflect}, {@link #rotate},
 * {@link #scale}, {@link #shear}, and {@link #translate}
 * have the effect of composing a transformation of that type with
 * the transformation they are invoked on.
 * <p>
 * The composition of transformations is in general <i>not</i> commutative.
 *
 * <h3>Transformation Inversion</h3>
 * Affine transformations may be invertible or non-invertible.
 * If a transformation is invertible, then there exists
 * an inverse transformation which when composed produces
 * the identity transformation.
 * The {@link #getInverse} method
 * computes the inverse of a transformation, if one exists.
 *
 * @author Martin Davis
 */
public class AffineTransformation implements Cloneable, CoordinateSequenceFilter {

    public static AffineTransformation reflectionInstance(double x0, double y0, double x1, double y1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation reflectionInstance(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation rotationInstance(double theta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation rotationInstance(double sinTheta, double cosTheta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation rotationInstance(double theta, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation rotationInstance(double sinTheta, double cosTheta, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation scaleInstance(double xScale, double yScale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation scaleInstance(double xScale, double yScale, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation shearInstance(double xShear, double yShear) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AffineTransformation translationInstance(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // affine matrix entries
    // (bottom row is always [ 0 0 1 ])
    private double m00;

    private double m01;

    private double m02;

    private double m10;

    private double m11;

    private double m12;

    /**
     * Constructs a new identity transformation
     */
    public AffineTransformation() {
        setToIdentity();
    }

    /**
     * Constructs a new transformation whose
     * matrix has the specified values.
     *
     * @param matrix an array containing the 6 values { m00, m01, m02, m10, m11, m12 }
     * @throws NullPointerException if matrix is null
     * @throws ArrayIndexOutOfBoundsException if matrix is too small
     */
    public AffineTransformation(double[] matrix) {
        m00 = matrix[0];
        m01 = matrix[1];
        m02 = matrix[2];
        m10 = matrix[3];
        m11 = matrix[4];
        m12 = matrix[5];
    }

    /**
     * Constructs a new transformation whose
     * matrix has the specified values.
     *
     * @param m00 the entry for the [0, 0] element in the transformation matrix
     * @param m01 the entry for the [0, 1] element in the transformation matrix
     * @param m02 the entry for the [0, 2] element in the transformation matrix
     * @param m10 the entry for the [1, 0] element in the transformation matrix
     * @param m11 the entry for the [1, 1] element in the transformation matrix
     * @param m12 the entry for the [1, 2] element in the transformation matrix
     */
    public AffineTransformation(double m00, double m01, double m02, double m10, double m11, double m12) {
        setTransformation(m00, m01, m02, m10, m11, m12);
    }

    /**
     * Constructs a transformation which is
     * a copy of the given one.
     *
     * @param trans the transformation to copy
     */
    public AffineTransformation(AffineTransformation trans) {
        setTransformation(trans);
    }

    /**
     * Constructs a transformation
     * which maps the given source
     * points into the given destination points.
     *
     * @param src0 source point 0
     * @param src1 source point 1
     * @param src2 source point 2
     * @param dest0 the mapped point for source point 0
     * @param dest1 the mapped point for source point 1
     * @param dest2 the mapped point for source point 2
     *
     * @deprecated use AffineTransformationFactory
     */
    public AffineTransformation(Coordinate src0, Coordinate src1, Coordinate src2, Coordinate dest0, Coordinate dest1, Coordinate dest2) {
        throw new UnsupportedOperationException("Use AffineTransformationFactory instead");
    }

    public AffineTransformation setToIdentity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setTransformation(double m00, double m01, double m02, double m10, double m11, double m12) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setTransformation(AffineTransformation trans) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] getMatrixEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDeterminant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation getInverse() throws NoninvertibleTransformationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToReflectionBasic(double x0, double y0, double x1, double y1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToReflection(double x0, double y0, double x1, double y1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToReflection(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToRotation(double theta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToRotation(double sinTheta, double cosTheta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToRotation(double theta, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToRotation(double sinTheta, double cosTheta, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToScale(double xScale, double yScale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToShear(double xShear, double yShear) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation setToTranslation(double dx, double dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation reflect(double x0, double y0, double x1, double y1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation reflect(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation rotate(double theta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation rotate(double sinTheta, double cosTheta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation rotate(double theta, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation rotate(double sinTheta, double cosTheta, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation scale(double xScale, double yScale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation shear(double xShear, double yShear) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation translate(double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation compose(AffineTransformation trans) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AffineTransformation composeBefore(AffineTransformation trans) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate transform(Coordinate src, Coordinate dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry transform(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void transform(CoordinateSequence seq, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filter(CoordinateSequence seq, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGeometryChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIdentity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* (non-Javadoc)
   * @see java.lang.Object#hashCode()
   */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
