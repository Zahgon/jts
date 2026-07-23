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
package org.locationtech.jts.awt;

import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;

/**
 * Converts a Java2D {@link Shape}
 * or the more general {@link PathIterator} into a {@link Geometry}.
 * <p>
 * The coordinate system for Java2D is typically screen coordinates,
 * which has the Y axis inverted
 * relative to the usual JTS coordinate system.
 * This is rectified during conversion.
 * <p>
 * PathIterators to be converted are expected to be linear or flat.
 * That is, they should contain only <tt>SEG_MOVETO</tt>, <tt>SEG_LINETO</tt>, and <tt>SEG_CLOSE</tt> segment types.
 * Any other segment types will cause an exception.
 *
 * @author Martin Davis
 */
public class ShapeReader {

    private static final AffineTransform INVERT_Y = AffineTransform.getScaleInstance(1, -1);

    public static Geometry read(PathIterator pathIt, GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry read(Shape shp, double flatness, GeometryFactory geomFact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GeometryFactory geometryFactory;

    public ShapeReader(GeometryFactory geometryFactory) {
        this.geometryFactory = geometryFactory;
    }

    public Geometry read(PathIterator pathIt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isHole(Coordinate[] pts) {
        return Orientation.isCCW(pts);
    }

    public static List toCoordinates(PathIterator pathIt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] nextCoordinateArray(PathIterator pathIt) {
        double[] pathPt = new double[6];
        CoordinateList coordList = null;
        boolean isDone = false;
        while (!pathIt.isDone()) {
            int segType = pathIt.currentSegment(pathPt);
            switch(segType) {
                case PathIterator.SEG_MOVETO:
                    if (coordList != null) {
                        // don't advance pathIt, to retain start of next path if any
                        isDone = true;
                    } else {
                        coordList = new CoordinateList();
                        coordList.add(new Coordinate(pathPt[0], pathPt[1]));
                        pathIt.next();
                    }
                    break;
                case PathIterator.SEG_LINETO:
                    coordList.add(new Coordinate(pathPt[0], pathPt[1]));
                    pathIt.next();
                    break;
                case PathIterator.SEG_CLOSE:
                    coordList.closeRing();
                    pathIt.next();
                    isDone = true;
                    break;
                default:
                    throw new IllegalArgumentException("unhandled (non-linear) segment type encountered");
            }
            if (isDone)
                break;
        }
        return coordList.toCoordinateArray();
    }
}
