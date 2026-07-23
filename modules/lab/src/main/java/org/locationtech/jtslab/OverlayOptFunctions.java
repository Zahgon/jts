/*
 * Copyright (c) 2019 Martin Davis, and others.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jtslab;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.prep.PreparedGeometry;
import org.locationtech.jts.geom.prep.PreparedGeometryFactory;

/**
 * Functions to test using spatial predicates
 * as a filter in front of overlay operations
 * to optimize performance.
 *
 * @author Martin Davis
 */
public class OverlayOptFunctions {

    public static Geometry intersectionOpt(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry intersectionOptPrep(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry cacheKey = null;

    private static PreparedGeometry cache = null;

    private static PreparedGeometry cacheFetch(Geometry g) {
        if (g != cacheKey) {
            cacheKey = g;
            cache = (new PreparedGeometryFactory()).create(g);
        }
        return cache;
    }
}
