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

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

public class Shapefile {

    static final int SHAPEFILE_ID = 9994;

    static final int VERSION = 1000;

    public static final int NULL = 0;

    public static final int POINT = 1;

    public static final int POINTZ = 11;

    public static final int POINTM = 21;

    public static final int ARC = 3;

    public static final int ARCM = 23;

    public static final int ARCZ = 13;

    public static final int POLYGON = 5;

    public static final int POLYGONM = 25;

    public static final int POLYGONZ = 15;

    public static final int MULTIPOINT = 8;

    public static final int MULTIPOINTM = 28;

    public static final int MULTIPOINTZ = 18;

    public static final int UNDEFINED = -1;

    //Types 2,4,6,7 and 9 were undefined at time or writeing
    public static final int XY = 2;

    public static final int XYM = 3;

    public static final int XYZM = 4;

    private URL baseURL;

    private InputStream myInputStream;

    private GeometryFactory geomFactory;

    /**
     * Creates and initialises a shapefile from a url
     * @param url The url of the shapefile
     */
    public Shapefile(URL url) {
        baseURL = url;
        myInputStream = null;
        try {
            URLConnection uc = baseURL.openConnection();
            myInputStream = new BufferedInputStream(uc.getInputStream());
        } catch (Exception e) {
        }
    }

    public Shapefile(InputStream IS) {
        myInputStream = IS;
    }

    private EndianDataInputStream getInputStream() throws IOException {
        if (myInputStream == null) {
            throw new IOException("Could not make a connection to the URL: " + baseURL);
        }
        EndianDataInputStream sfile = new EndianDataInputStream(myInputStream);
        return sfile;
    }

    public GeometryCollection read(GeometryFactory geometryFactory) throws IOException, ShapefileException, Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private EndianDataInputStream file;

    private ShapefileHeader mainHeader;

    private ShapeHandler handler;

    private int recordNumber;

    public void readStream(GeometryFactory geometryFactory) throws IOException, ShapefileException, Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry next() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //ShapeFileDimentions =>    2=x,y ; 3=x,y,m ; 4=x,y,z,m
    public static String getShapeTypeDescription(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ShapeHandler getShapeHandler(Geometry geom, int ShapeFileDimentions) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ShapeHandler getShapeHandler(int type) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //ShapeFileDimentions =>    2=x,y ; 3=x,y,m ; 4=x,y,z,m
    public static int getShapeType(Geometry geom, int coordDimension) throws ShapefileException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void readIndex(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
