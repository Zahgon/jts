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
package org.locationtech.jtsexample.geom;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTReader;

/**
 * An example showing the results of using different precision models
 * in computations involving geometric constructions.
 * A simple intersection computation is carried out in three different
 * precision models (Floating, FloatingSingle and Fixed with 0 decimal places).
 * The input is the same in all cases (since it is precise in all three models),
 * The output shows the effects of rounding in the single-precision and fixed-precision
 * models.
 *
 * @version 1.7
 */
public class PrecisionModelExample {

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrecisionModelExample() {
    }

    public void run() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void example1() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void example2() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void intersection(String wktA, String wktB, PrecisionModel pm) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void difference(String wktA, String wktB, PrecisionModel pm) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
