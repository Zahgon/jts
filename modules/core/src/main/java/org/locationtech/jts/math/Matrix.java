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

/**
 * Implements some 2D matrix operations
 * (in particular, solving systems of linear equations).
 *
 * @author Martin Davis
 */
public class Matrix {

    private static void swapRows(double[][] m, int i, int j) {
        if (i == j)
            return;
        for (int col = 0; col < m[0].length; col++) {
            double temp = m[i][col];
            m[i][col] = m[j][col];
            m[j][col] = temp;
        }
    }

    private static void swapRows(double[] m, int i, int j) {
        if (i == j)
            return;
        double temp = m[i];
        m[i] = m[j];
        m[j] = temp;
    }

    public static double[] solve(double[][] a, double[] b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
