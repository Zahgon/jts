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
 * Provides constants representing the dimensions of a point, a curve and a surface.
 * Also provides constants representing the dimensions of the empty geometry and
 * non-empty geometries, and the wildcard constant {@link #DONTCARE} meaning "any dimension".
 * These constants are used as the entries in {@link IntersectionMatrix}s.
 *
 * @version 1.7
 */
public class Dimension {

    /**
     *  Dimension value of a point (0).
     */
    public final static int P = 0;

    /**
     *  Dimension value of a curve (1).
     */
    public final static int L = 1;

    /**
     *  Dimension value of a surface (2).
     */
    public final static int A = 2;

    /**
     *  Dimension value of the empty geometry (-1).
     */
    public final static int FALSE = -1;

    /**
     *  Dimension value of non-empty geometries (= {P, L, A}).
     */
    public final static int TRUE = -2;

    /**
     *  Dimension value for any dimension (= {FALSE, TRUE}).
     */
    public final static int DONTCARE = -3;

    /**
     * Symbol for the FALSE pattern matrix entry
     */
    public final static char SYM_FALSE = 'F';

    /**
     * Symbol for the TRUE pattern matrix entry
     */
    public final static char SYM_TRUE = 'T';

    /**
     * Symbol for the DONTCARE pattern matrix entry
     */
    public final static char SYM_DONTCARE = '*';

    /**
     * Symbol for the P (dimension 0) pattern matrix entry
     */
    public final static char SYM_P = '0';

    /**
     * Symbol for the L (dimension 1) pattern matrix entry
     */
    public final static char SYM_L = '1';

    /**
     * Symbol for the A (dimension 2) pattern matrix entry
     */
    public final static char SYM_A = '2';

    public static char toDimensionSymbol(int dimensionValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int toDimensionValue(char dimensionSymbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
