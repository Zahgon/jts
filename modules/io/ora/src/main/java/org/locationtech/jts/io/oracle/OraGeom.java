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
package org.locationtech.jts.io.oracle;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

/**
 * Represents the contents of an Oracle SDO_GEOMETRY structure.
 * Also provides code values and convenience methods for working
 * with SDO_GEOMETRY values.
 *
 * @author Martin Davis
 */
class OraGeom {

    public static final int NULL_DIMENSION = -1;

    private static NumberFormat fmt = new DecimalFormat("0.################");

    public static final String SQL_NULL = "NULL";

    int gType;

    int srid;

    double[] point = null;

    int[] elemInfo = null;

    double[] ordinates = null;

    private int geomType;

    private int ordDim;

    private int lrsDim;

    public OraGeom(int gType, int srid, double[] ptType, int[] elemInfo, double[] ordinates) {
        this.gType = gType;
        this.srid = srid;
        this.point = ptType;
        this.elemInfo = elemInfo;
        this.ordinates = ordinates;
        geomType = gTypeGeomType(gType);
        ordDim = gTypeDim(gType);
        lrsDim = gTypeMeasureDim(gType);
    }

    public OraGeom(int gType, int srid, int[] elemInfo, double[] ordinates) {
        this(gType, srid, null, elemInfo, ordinates);
    }

    public OraGeom(int gType, int srid, double[] ptType) {
        this(gType, srid, ptType, null, null);
    }

    public int geomType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int ordDim() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int lrsDim() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCompactPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEqual(OraGeom og) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isEqual(double[] a1, double[] a2) {
        if (a2 == null || a1 == null) {
            return a2 == a1;
        }
        if (a1.length != a2.length)
            return false;
        for (int i = 0; i < a1.length; i++) {
            // check NaN == NaN
            if (Double.isNaN(a1[i]) && Double.isNaN(a2[i]))
                continue;
            if (a1[i] != a2[i])
                return false;
        }
        return true;
    }

    private boolean isEqual(int[] a1, int[] a2) {
        if (a2 == null || a1 == null) {
            return a2 == a1;
        }
        if (a1.length != a2.length)
            return false;
        for (int i = 0; i < a1.length; i++) {
            if (a1[i] != a2[i])
                return false;
        }
        return true;
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toSQLString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String toString(double[] ordinates) {
        if (ordinates == null)
            return SQL_NULL;
        StringBuffer buf = new StringBuffer();
        for (int i = 0; i < ordinates.length; i++) {
            if (i > 0) {
                buf.append(",");
                // spacer between triplets
                if (i % ordDim == 0)
                    buf.append("  ");
            }
            buf.append(number(ordinates[i]));
        }
        return buf.toString();
    }

    private static String number(double d) {
        if (Double.isNaN(d))
            return SQL_NULL;
        return fmt.format(d);
    }

    public static String toStringElemInfo(int[] elemInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object toStringOrdinates() {
        if (ordinates == null) {
            return SQL_NULL;
        }
        return "SDO_ORDINATE_ARRAY(" + toString(ordinates) + ")";
    }

    private Object toStringElemInfo() {
        if (elemInfo == null) {
            return SQL_NULL;
        }
        return "SDO_ELEM_INFO_ARRAY(" + toStringElemInfo(elemInfo) + ")";
    }

    private Object toStringPointType() {
        if (point == null) {
            return SQL_NULL;
        }
        return "SDO_POINT_TYPE(" + number(point[0]) + "," + number(point[1]) + "," + number(point[2]) + ")";
    }

    public int startingOffset(int elemIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int eType(int elemIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int interpretation(int elemIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int ordinateLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int gType(int dim, int lrsDim, int geomType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int geomType(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int gTypeMeasureDim(int gType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int gTypeDim(int gType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int gTypeGeomType(int gType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int startingOffset(int[] elemInfo, int tripletIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int interpretation(int[] elemInfo, int tripletIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int eType(int[] elemInfo, int tripletIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Codes used in SDO_INTERPRETATION attribute.
     *
     * @author Martin Davis
     */
    static final class INTERP {

        public static final int POINT = 1;

        public static final int LINESTRING = 1;

        public static final int POLYGON = 1;

        public static final int RECTANGLE = 3;
    }

    /**
     * Codes used to specify geometry type
     * These are used in the last two digits in a GTYPE value.
     */
    static final class GEOM_TYPE {

        /**
         * <code>TT</code> code representing Unknown type
         */
        public static final int UNKNOWN_GEOMETRY = 00;

        /**
         * <code>TT</code> code representing Point
         */
        public static final int POINT = 01;

        /**
         * <code>TT</code> code representing Line (or Curve)
         */
        public static final int LINE = 02;

        /**
         * <code>TT</code> code representing Polygon
         */
        public static final int POLYGON = 03;

        /**
         * <code>TT</code> code representing Collection
         */
        public static final int COLLECTION = 04;

        /**
         * <code>TT</code> code representing MultiPoint
         */
        public static final int MULTIPOINT = 05;

        /**
         * <code>TT</code> code representing MultiLine (or MultiCurve)
         */
        public static final int MULTILINE = 06;

        /**
         * <code>TT</code> code representing MULTIPOLYGON
         */
        public static final int MULTIPOLYGON = 07;
    }

    /**
     * Codes used in the SDO_ETYPE attribute.
     * The code indicates the type of element denoted by an SDO_ELEM_INFO triplet.
     */
    static final class ETYPE {

        /**
         * <code>ETYPE</code> code representing Point
         */
        public static final int POINT = 1;

        /**
         * <code>ETYPE</code> code representing Line
         */
        public static final int LINE = 2;

        /**
         * <code>ETYPE</code> code representing Polygon ring
         *  Shell or hole is determined by orientation (CCW or CW).
         *  Now deprecated.
         */
        public static final int POLYGON = 3;

        /**
         * <code>ETYPE</code> code representing exterior counterclockwise polygon ring
         */
        public static final int POLYGON_EXTERIOR = 1003;

        /**
         * <code>ETYPE</code> code representing interior clockwise polygon ring
         */
        public static final int POLYGON_INTERIOR = 2003;
    }

    /**
     * Oracle types used by SDO_GEOMETRY
     */
    public static final String TYPE_GEOMETRY = "MDSYS.SDO_GEOMETRY";

    public static final String TYPE_ELEM_INFO_ARRAY = "MDSYS.SDO_ELEM_INFO_ARRAY";

    public static final String TYPE_ORDINATE_ARRAY = "MDSYS.SDO_ORDINATE_ARRAY";

    public static final String TYPE_POINT_TYPE = "MDSYS.SDO_POINT_TYPE";

    /**
     * Value indicating a Null SRID.
     */
    public static final int SRID_NULL = -1;
}
