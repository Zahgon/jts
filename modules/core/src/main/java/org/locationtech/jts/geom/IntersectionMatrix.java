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

/**
 *  Models a <b>Dimensionally Extended Nine-Intersection Model (DE-9IM)</b> matrix.
 *  DE-9IM matrix values (such as "212FF1FF2")
 *  specify the topological relationship between two {@link Geometry}s.
 *  This class can also represent matrix patterns (such as "T*T******")
 *  which are used for matching instances of DE-9IM matrices.
 *  <p>
 *  DE-9IM matrices are 3x3 matrices with integer entries.
 *  The matrix indices {0,1,2} represent the topological locations
 *  that occur in a geometry (Interior, Boundary, Exterior).
 *  These are provided by the constants
 *  {@link Location#INTERIOR}, {@link Location#BOUNDARY}, and {@link Location#EXTERIOR}.
 *  <p>
 *  When used to specify the topological relationship between two geometries,
 *  the matrix entries represent the possible dimensions of each intersection:
 *  {@link Dimension#A} = 2, {@link Dimension#L} = 1, {@link Dimension#P} = 0 and {@link Dimension#FALSE} = -1.
 *  When used to represent a matrix pattern entries can have the additional values
 *  {@link Dimension#TRUE} {"T") and {@link Dimension#DONTCARE} ("*").
 *  <p>
 *  For a description of the DE-9IM and the spatial predicates derived from it,
 *  see the following references:
 *  <ul>
 *  <li><i><a href="http://www.opengis.org/techno/specs.htm">
 *  OGC 99-049 OpenGIS Simple Features Specification for SQL</a></i>
 *  , Section 2.1.13</li>
 *  <li><i><a href="http://portal.opengeospatial.org/files/?artifact_id=25355">
 *  OGC 06-103r4 OpenGIS Implementation Standard for Geographic information - Simple feature access - Part 1: Common architecture</a></i>
 *  , Section 6.1.15 (which provides some further details on certain predicate specifications).
 *  </li>
 *  <li>Wikipedia article on <a href="https://en.wikipedia.org/wiki/DE-9IM">DE-9IM</a></li>
 *  </ul>
 *  <p>
 *  Methods are provided to:
 *   <UL>
 *     <LI>set and query the elements of the matrix in a convenient fashion
 *     <LI>convert to and from the standard string representation (specified in
 *     SFS Section 2.1.13.2).
 *     <LI>test if a matrix matches a given pattern string.
 *     <li>test if a matrix (possibly with geometry dimensions) matches a standard named spatial predicate
 *   </UL>
 *
 * @version 1.7
 */
public class IntersectionMatrix implements Cloneable {

    /**
     *  Internal representation of this <code>IntersectionMatrix</code>.
     */
    private int[][] matrix;

    /**
     *  Creates an <code>IntersectionMatrix</code> with <code>FALSE</code>
     *  dimension values.
     */
    public IntersectionMatrix() {
        matrix = new int[3][3];
        setAll(Dimension.FALSE);
    }

    /**
     *   Creates an <code>IntersectionMatrix</code> with the given dimension
     *   symbols.
     *
     * @param  elements  a String of nine dimension symbols in row major order
     */
    public IntersectionMatrix(String elements) {
        this();
        set(elements);
    }

    /**
     *   Creates an <code>IntersectionMatrix</code> with the same elements as
     *   <code>other</code>.
     *
     * @param  other  an <code>IntersectionMatrix</code> to copy
     */
    public IntersectionMatrix(IntersectionMatrix other) {
        this();
        matrix[Location.INTERIOR][Location.INTERIOR] = other.matrix[Location.INTERIOR][Location.INTERIOR];
        matrix[Location.INTERIOR][Location.BOUNDARY] = other.matrix[Location.INTERIOR][Location.BOUNDARY];
        matrix[Location.INTERIOR][Location.EXTERIOR] = other.matrix[Location.INTERIOR][Location.EXTERIOR];
        matrix[Location.BOUNDARY][Location.INTERIOR] = other.matrix[Location.BOUNDARY][Location.INTERIOR];
        matrix[Location.BOUNDARY][Location.BOUNDARY] = other.matrix[Location.BOUNDARY][Location.BOUNDARY];
        matrix[Location.BOUNDARY][Location.EXTERIOR] = other.matrix[Location.BOUNDARY][Location.EXTERIOR];
        matrix[Location.EXTERIOR][Location.INTERIOR] = other.matrix[Location.EXTERIOR][Location.INTERIOR];
        matrix[Location.EXTERIOR][Location.BOUNDARY] = other.matrix[Location.EXTERIOR][Location.BOUNDARY];
        matrix[Location.EXTERIOR][Location.EXTERIOR] = other.matrix[Location.EXTERIOR][Location.EXTERIOR];
    }

    public void add(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isTrue(int actualDimensionValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean matches(int actualDimensionValue, char requiredDimensionSymbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean matches(String actualDimensionSymbols, String requiredDimensionSymbols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(int row, int column, int dimensionValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(String dimensionSymbols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAtLeast(int row, int column, int minimumDimensionValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAtLeastIfValid(int row, int column, int minimumDimensionValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAtLeast(String minimumDimensionSymbols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAll(int dimensionValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int get(int row, int column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDisjoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIntersects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTouches(int dimensionOfGeometryA, int dimensionOfGeometryB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCrosses(int dimensionOfGeometryA, int dimensionOfGeometryB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isContains() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCovers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCoveredBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEquals(int dimensionOfGeometryA, int dimensionOfGeometryB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOverlaps(int dimensionOfGeometryA, int dimensionOfGeometryB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matches(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntersectionMatrix transpose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
