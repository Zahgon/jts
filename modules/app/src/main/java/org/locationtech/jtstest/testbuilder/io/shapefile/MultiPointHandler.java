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
/*
 * MultiPointHandler.java
 *
 * Created on July 17, 2002, 4:13 PM
 */
package org.locationtech.jtstest.testbuilder.io.shapefile;

import java.io.IOException;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.PrecisionModel;

/**
 * @author  dblasby
 */
public class MultiPointHandler implements ShapeHandler {

    int myShapeType = -1;

    private PrecisionModel precisionModel = new PrecisionModel();

    private GeometryFactory geometryFactory = new GeometryFactory(precisionModel, 0);

    /**
     * Creates new MultiPointHandler
     */
    public MultiPointHandler() {
        myShapeType = 8;
    }

    public MultiPointHandler(int type) throws InvalidShapefileException {
        if ((type != 8) && (type != 18) && (type != 28))
            throw new InvalidShapefileException("Multipointhandler constructor - expected type to be 8, 18, or 28");
        myShapeType = type;
    }

    public Geometry read(EndianDataInputStream file, GeometryFactory geometryFactory, int contentLength) throws IOException, InvalidShapefileException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double[] zMinMax(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getShapeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLength(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
