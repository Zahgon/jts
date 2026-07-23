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
package org.locationtech.jts.operation.union;

import java.util.Set;
import java.util.TreeSet;
import org.locationtech.jts.algorithm.PointLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Puntal;
import org.locationtech.jts.geom.util.GeometryCombiner;

/**
 * Computes the union of a {@link Puntal} geometry with
 * another arbitrary {@link Geometry}.
 * Does not copy any component geometries.
 *
 * @author mbdavis
 */
public class PointGeometryUnion {

    public static Geometry union(Puntal pointGeom, Geometry otherGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry pointGeom;

    private Geometry otherGeom;

    private GeometryFactory geomFact;

    public PointGeometryUnion(Puntal pointGeom, Geometry otherGeom) {
        this.pointGeom = (Geometry) pointGeom;
        this.otherGeom = otherGeom;
        geomFact = otherGeom.getFactory();
    }

    public Geometry union() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
