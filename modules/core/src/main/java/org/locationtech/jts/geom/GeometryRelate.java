/*
 * Copyright (c) 2020 Martin Davis.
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

import org.locationtech.jts.operation.relate.RelateOp;
import org.locationtech.jts.operation.relateng.RelateNG;
import org.locationtech.jts.operation.relateng.RelatePredicate;

/**
 * Internal class which encapsulates the runtime switch to use RelateNG.
 * <p>
 * This class allows the {@link Geometry} predicate methods to be
 * switched between the original {@link RelateOp} algorithm
 * and the modern {@link RelateNG} codebase
 * via a system property <code>jts.relate</code>.
 * <ul>
 * <li><code>jts.relate=old</code> - (default) use original RelateOp algorithm
 * <li><code>jts.relate=ng</code> - use RelateNG
 * </ul>
 *
 * @author mdavis
 */
class GeometryRelate {

    public static String RELATE_PROPERTY_NAME = "jts.relate";

    public static String RELATE_PROPERTY_VALUE_NG = "ng";

    public static String RELATE_PROPERTY_VALUE_OLD = "old";

    /**
     * Currently the old relate implementation is the default
     */
    public static boolean RELATE_NG_DEFAULT = false;

    private static boolean isRelateNG = RELATE_NG_DEFAULT;

    static {
        setRelateImpl(System.getProperty(RELATE_PROPERTY_NAME));
    }

    static void setRelateImpl(String relateImplCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean intersects(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean covers(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean coveredBy(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean crosses(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean disjoint(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean equalsTopo(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean overlaps(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean touches(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean within(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IntersectionMatrix relate(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean relate(Geometry a, Geometry b, String intersectionPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
