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
import java.lang.reflect.Array;
import java.util.ArrayList;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.algorithm.PointLocation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.PrecisionModel;

/**
 * Wrapper for a Shapefile polygon.
 */
public class PolygonHandler implements ShapeHandler {

    int myShapeType;

    private PrecisionModel precisionModel = new PrecisionModel();

    private GeometryFactory geometryFactory = new GeometryFactory(precisionModel, 0);

    public PolygonHandler() {
        myShapeType = 5;
    }

    public PolygonHandler(int type) throws InvalidShapefileException {
        if ((type != 5) && (type != 15) && (type != 25))
            throw new InvalidShapefileException("PolygonHandler constructor - expected type to be 5, 15, or 25.");
        myShapeType = type;
    }

    //returns true if testPoint is a point in the pointList list.
    boolean pointInList(Coordinate testPoint, Coordinate[] pointList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry read(EndianDataInputStream file, GeometryFactory geometryFactory, int contentLength) throws IOException, InvalidShapefileException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ArrayList<ArrayList<LinearRing>> assignHolesToShells(ArrayList<LinearRing> shells, ArrayList<LinearRing> holes) {
        // now we have a list of all shells and all holes
        ArrayList<ArrayList<LinearRing>> holesForShells = new ArrayList<ArrayList<LinearRing>>(shells.size());
        for (int i = 0; i < shells.size(); i++) {
            holesForShells.add(new ArrayList<LinearRing>());
        }
        // find homes
        for (int i = 0; i < holes.size(); i++) {
            LinearRing testHole = (LinearRing) holes.get(i);
            LinearRing minShell = null;
            Envelope minEnv = null;
            Envelope testHoleEnv = testHole.getEnvelopeInternal();
            Coordinate testHolePt = testHole.getCoordinateN(0);
            LinearRing tryShell;
            int nShells = shells.size();
            for (int j = 0; j < nShells; j++) {
                tryShell = (LinearRing) shells.get(j);
                Envelope tryShellEnv = tryShell.getEnvelopeInternal();
                if (!tryShellEnv.contains(testHoleEnv))
                    continue;
                boolean isContained = false;
                Coordinate[] coordList = tryShell.getCoordinates();
                if (nShells <= 1 || PointLocation.isInRing(testHolePt, coordList) || pointInList(testHolePt, coordList))
                    isContained = true;
                // check if new containing ring is smaller than the current minimum ring
                if (minShell != null)
                    minEnv = minShell.getEnvelopeInternal();
                if (isContained) {
                    if (minShell == null || minEnv.contains(tryShellEnv)) {
                        minShell = tryShell;
                    }
                }
            }
            if (minShell == null) {
                System.err.println("Found polygon with a hole not inside a shell");
            } else {
                // ((ArrayList)holesForShells.get(shells.indexOf(minShell))).add(testRing);
                ((ArrayList<LinearRing>) holesForShells.get(findIndex(shells, minShell))).add(testHole);
            }
        }
        return holesForShells;
    }

    /**
     * Finds a object in a list. Should be much faster than indexof
     *
     * @param list
     * @param o
     * @return
     */
    private static int findIndex(ArrayList list, Object o) {
        int n = list.size();
        for (int i = 0; i < n; i++) {
            if (list.get(i) == o)
                return i;
        }
        return -1;
    }

    public int getShapeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLength(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double[] zMinMax(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
/*
 * $Log: PolygonHandler.java,v $
 * Revision 1.1  2009/10/14 04:21:22  mbdavis
 * added drag-n-drop for reading shp files
 *
 * Revision 1.5  2003/09/23 17:15:26  dblasby
 * *** empty log message ***
 *
 * Revision 1.4  2003/07/25 18:49:15  dblasby
 * Allow "extra" data after the content.  Fixes the ICI shapefile bug.
 *
 * Revision 1.3  2003/02/04 02:10:37  jaquino
 * Feature: EditWMSQuery dialog
 *
 * Revision 1.2  2003/01/22 18:31:05  jaquino
 * Enh: Make About Box configurable
 *
 * Revision 1.2  2002/09/09 20:46:22  dblasby
 * Removed LEDatastream refs and replaced with EndianData[in/out]putstream
 *
 * Revision 1.1  2002/08/27 21:04:58  dblasby
 * original
 *
 * Revision 1.3  2002/03/05 10:51:01  andyt
 * removed use of factory from write method
 *
 * Revision 1.2  2002/03/05 10:23:59  jmacgill
 * made sure geometries were created using the factory methods
 *
 * Revision 1.1  2002/02/28 00:38:50  jmacgill
 * Renamed files to more intuitve names
 *
 * Revision 1.4  2002/02/13 00:23:53  jmacgill
 * First semi working JTS version of Shapefile code
 *
 * Revision 1.3  2002/02/11 18:44:22  jmacgill
 * replaced geometry constructions with calls to geometryFactory.createX methods
 *
 * Revision 1.2  2002/02/11 18:28:41  jmacgill
 * rewrote to have static read and write methods
 *
 * Revision 1.1  2002/02/11 16:54:43  jmacgill
 * added shapefile code and directories
 *
 */
