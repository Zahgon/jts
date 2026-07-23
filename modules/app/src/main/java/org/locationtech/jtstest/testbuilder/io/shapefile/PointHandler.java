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
/*
 * Copyright (c) 2003 Open Source Geospatial Foundation, All rights reserved.
 *
 * This program and the accompanying materials are made available under the terms
 * of the OSGeo BSD License v1.0 available at:
 *
 * https://www.osgeo.org/sites/osgeo.org/files/Page/osgeo-bsd-license.txt
 */
package org.locationtech.jtstest.testbuilder.io.shapefile;

import java.io.IOException;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;

/**
 * Wrapper for a Shapefile point.
 */
public class PointHandler implements ShapeHandler {

    //2 = x,y ;  3= x,y,m ; 4 = x,y,z,m
    int Ncoords = 2;

    int myShapeType = -1;

    public PointHandler(int type) throws InvalidShapefileException {
        if (// 2d, 2d+m, 3d+m
        (type != 1) && (type != 11) && (type != 21))
            throw new InvalidShapefileException("PointHandler constructor: expected a type of 1, 11 or 21");
        myShapeType = type;
    }

    public PointHandler() {
        //2d
        myShapeType = 1;
    }

    public Geometry read(EndianDataInputStream file, GeometryFactory geometryFactory, int contentLength) throws IOException, InvalidShapefileException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getShapeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLength(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
