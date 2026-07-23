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
package org.locationtech.jts.algorithm;

import org.locationtech.jts.geom.Coordinate;

/**
 * @version 1.7
 */
/**
 *  Implements an algorithm to compute the
 *  sign of a 2x2 determinant for double precision values robustly.
 *  It is a direct translation of code developed by Olivier Devillers.
 *  <p>
 *  The original code carries the following copyright notice:
 *
 *  <pre>
 * ************************************************************************
 *  Author : Olivier Devillers
 *  Olivier.Devillers@sophia.inria.fr
 *  http:/www.inria.fr:/prisme/personnel/devillers/anglais/determinant.html
 *
 *  Relicensed under EDL and EPL with Permission from Olivier Devillers
 *
 * *************************************************************************
 *
 * *************************************************************************
 *               Copyright (c) 1995  by  INRIA Prisme Project
 *                   BP 93 06902 Sophia Antipolis Cedex, France.
 *                            All rights reserved
 * *************************************************************************
 *  </pre>
 *
 *  @version 1.7
 */
public class RobustDeterminant {

    //public static int callCount = 0; // debugging only
    /*
  // test point to allow injecting test code
  public static int signOfDet2x2(double x1, double y1, double x2, double y2) 
  {
    int d1 = originalSignOfDet2x2(x1, y1, x2, y2); 
    int d2 = -originalSignOfDet2x2(y1, x1, x2, y2); 
    assert d1 == -d2;
    return d1;
  }
   */
    /*
   * Test code to force a standard ordering of input ordinates.
   * A possible fix for a rare problem where evaluation is order-dependent.
   */
    /*
  public static int signOfDet2x2(double x1, double y1, double x2, double y2) 
  {
    if (x1 > x2) {
      return -signOfDet2x2ordX(x2, y2, x1, y1);
    }
    return signOfDet2x2ordX(x1, y1, x2, y2);
  }
    
  private static int signOfDet2x2ordX(double x1, double y1, double x2, double y2) 
  {
    if (y1 > y2) {
      return -originalSignOfDet2x2(y1, x1, y2, x2);
    }
    return originalSignOfDet2x2(x1, y1, x2, y2);
  }
  //  */
    /**
     * Computes the sign of the determinant of the 2x2 matrix
     * with the given entries, in a robust way.
     *
     * @return -1 if the determinant is negative,
     * @return  1 if the determinant is positive,
     * @return  0 if the determinant is 0.
     */
    //private static int originalSignOfDet2x2(double x1, double y1, double x2, double y2) {
    public static int signOfDet2x2(double x1, double y1, double x2, double y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int orientationIndex(Coordinate p1, Coordinate p2, Coordinate q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
