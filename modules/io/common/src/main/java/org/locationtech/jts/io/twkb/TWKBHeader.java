/*
 * Copyright (c) 2019 Gabriel Roldan, 2022 Aurélien Mino
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.io.twkb;

import java.util.Objects;
import java.util.function.Function;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

/**
 * Represents the metadata header information of a geometry encoded with TWKB
 * @see <a href="https://github.com/TWKB/Specification/blob/master/twkb.md">TWKB specification</a>
 */
class TWKBHeader {

    public TWKBHeader() {
    }

    public TWKBHeader(TWKBHeader other) {
        this.geometryType = other.geometryType;
        this.xyPrecision = other.xyPrecision;
        this.hasBBOX = other.hasBBOX;
        this.hasSize = other.hasSize;
        this.hasIdList = other.hasIdList;
        this.isEmpty = other.isEmpty;
        this.hasZ = other.hasZ;
        this.hasM = other.hasM;
        this.zPrecision = other.zPrecision;
        this.mPrecision = other.mPrecision;
        this.geometryBodySize = other.geometryBodySize;
    }

    public GeometryType geometryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int xyPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasBBOX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasIdList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int zPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int mPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setGeometryType(GeometryType geometryType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setXyPrecision(int xyPrecision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setHasBBOX(boolean hasBBOX) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setHasSize(boolean hasSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setHasIdList(boolean hasIdList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setEmpty(boolean empty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setHasZ(boolean hasZ) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setHasM(boolean hasM) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setZPrecision(int zPrecision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setMPrecision(int mPrecision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TWKBHeader setGeometryBodySize(int geometryBodySize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int geometryBodySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum GeometryType {

        //
        POINT(1, GeometryFactory::createPoint),
        //
        LINESTRING(2, GeometryFactory::createLineString),
        //
        POLYGON(3, GeometryFactory::createPolygon),
        //
        MULTIPOINT(4, GeometryFactory::createMultiPoint),
        //
        MULTILINESTRING(5, GeometryFactory::createMultiLineString),
        //
        MULTIPOLYGON(6, GeometryFactory::createMultiPolygon),
        GEOMETRYCOLLECTION(7, GeometryFactory::createGeometryCollection);

        private final int value;

        private final Function<GeometryFactory, Geometry> emptyBuilder;

        GeometryType(int value, Function<GeometryFactory, Geometry> emptyBuilder) {
            this.value = value;
            this.emptyBuilder = emptyBuilder;
        }

        public int getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // held as a class variable cause calling values() on a tight loop has a non-depreciable
        // performance impact
        private static final GeometryType[] VALUES = GeometryType.values();

        public static GeometryType valueOf(int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GeometryType valueOf(Class<? extends Geometry> gclass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Geometry createEmpty(GeometryFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private GeometryType geometryType;

    private int xyPrecision = 0;

    private boolean hasBBOX = false;

    private boolean hasSize = false;

    private boolean hasIdList = false;

    public boolean hasExtendedPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isEmpty = false;

    private boolean hasZ = false;

    private boolean hasM = false;

    private int zPrecision = 0;

    private int mPrecision = 0;

    /**
     * Size of encoded geometry body, iif size_flag == 1, defaults to {@code -1} if {@link #hasSize}
     * ({@code == false}
     * <p>
     * {@code geometry_body_size := uint32 # size in bytes of <geometry_body>}
     */
    private int geometryBodySize;

    public int getDimensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPrecision(final int dimensionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
