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
package org.locationtech.jtstest.function;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.shape.fractal.HilbertCode;
import org.locationtech.jts.shape.fractal.MortonCode;

public class SortingFunctions {

    public static Geometry sortByLength(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry sortByArea(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry sortByMinX(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry sortByMinY(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<Geometry> components(Geometry g) {
        List<Geometry> comp = new ArrayList<Geometry>();
        for (int i = 0; i < g.getNumGeometries(); i++) {
            comp.add(g.getGeometryN(i));
        }
        return comp;
    }

    public static Geometry sortByHilbertCode(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry sortByMortonCode(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class UserDataIntComparator implements Comparator<Geometry> {

        @Override
        public int compare(Geometry g1, Geometry g2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class UserDataDoubleComparator implements Comparator<Geometry> {

        @Override
        public int compare(Geometry g1, Geometry g2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
