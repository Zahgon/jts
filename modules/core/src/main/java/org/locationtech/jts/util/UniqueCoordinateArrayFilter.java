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
package org.locationtech.jts.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateFilter;

/**
 *   A {@link CoordinateFilter} that extracts a unique array of <code>Coordinate</code>s.
 *   The array of coordinates contains no duplicate points.
 *   It preserves the order of the input points.
 *
 * @version 1.7
 */
public class UniqueCoordinateArrayFilter implements CoordinateFilter {

    public static Coordinate[] filterCoordinates(Coordinate[] coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Set<Coordinate> coordSet = new HashSet<Coordinate>();

    // Use an auxiliary list as well in order to preserve coordinate order
    private List<Coordinate> list = new ArrayList<Coordinate>();

    public UniqueCoordinateArrayFilter() {
    }

    public Coordinate[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filter(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
