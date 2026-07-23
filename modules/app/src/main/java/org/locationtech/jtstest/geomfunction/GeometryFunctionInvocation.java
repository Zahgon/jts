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
package org.locationtech.jtstest.geomfunction;

import org.locationtech.jts.geom.Geometry;

public class GeometryFunctionInvocation {

    private GeometryFunction function;

    private Object[] args;

    private Geometry target;

    public GeometryFunctionInvocation(GeometryFunction function, Geometry target, Object[] args) {
        this.function = function;
        this.target = target;
        this.args = args;
    }

    public String getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFunction getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(Object[] param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
