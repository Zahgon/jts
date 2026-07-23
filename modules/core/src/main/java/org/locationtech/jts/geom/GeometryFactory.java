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
package org.locationtech.jts.geom;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import org.locationtech.jts.geom.impl.CoordinateArraySequenceFactory;
import org.locationtech.jts.geom.util.GeometryEditor;
import org.locationtech.jts.util.Assert;

/**
 * Supplies a set of utility methods for building Geometry objects from lists
 * of Coordinates.
 * <p>
 * Note that the factory constructor methods do <b>not</b> change the input coordinates in any way.
 * In particular, they are not rounded to the supplied <tt>PrecisionModel</tt>.
 * It is assumed that input Coordinates meet the given precision.
 * <p>
 * Instances of this class are thread-safe.
 *
 * @version 1.7
 */
public class GeometryFactory implements Serializable {

    private static final long serialVersionUID = -6820524753094095635L;

    private PrecisionModel precisionModel;

    private CoordinateSequenceFactory coordinateSequenceFactory;

    public static Point createPointFromInternalCoord(Coordinate coord, Geometry exemplar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs a GeometryFactory that generates Geometries having the given
     * PrecisionModel, spatial-reference ID, and CoordinateSequence implementation.
     */
    public GeometryFactory(PrecisionModel precisionModel, int SRID, CoordinateSequenceFactory coordinateSequenceFactory) {
        this.precisionModel = precisionModel;
        this.coordinateSequenceFactory = coordinateSequenceFactory;
        this.SRID = SRID;
    }

    /**
     * Constructs a GeometryFactory that generates Geometries having the given
     * CoordinateSequence implementation, a double-precision floating PrecisionModel and a
     * spatial-reference ID of 0.
     */
    public GeometryFactory(CoordinateSequenceFactory coordinateSequenceFactory) {
        this(new PrecisionModel(), 0, coordinateSequenceFactory);
    }

    /**
     * Constructs a GeometryFactory that generates Geometries having the given
     * {@link PrecisionModel} and the default CoordinateSequence
     * implementation.
     *
     * @param precisionModel the PrecisionModel to use
     */
    public GeometryFactory(PrecisionModel precisionModel) {
        this(precisionModel, 0, getDefaultCoordinateSequenceFactory());
    }

    /**
     * Constructs a GeometryFactory that generates Geometries having the given
     * {@link PrecisionModel} and spatial-reference ID, and the default CoordinateSequence
     * implementation.
     *
     * @param precisionModel the PrecisionModel to use
     * @param SRID the SRID to use
     */
    public GeometryFactory(PrecisionModel precisionModel, int SRID) {
        this(precisionModel, SRID, getDefaultCoordinateSequenceFactory());
    }

    /**
     * Constructs a GeometryFactory that generates Geometries having a floating
     * PrecisionModel and a spatial-reference ID of 0.
     */
    public GeometryFactory() {
        this(new PrecisionModel(), 0);
    }

    private static CoordinateSequenceFactory getDefaultCoordinateSequenceFactory() {
        return CoordinateArraySequenceFactory.instance();
    }

    public static Point[] toPointArray(Collection points) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry[] toGeometryArray(Collection geometries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinearRing[] toLinearRingArray(Collection linearRings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LineString[] toLineStringArray(Collection lineStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Polygon[] toPolygonArray(Collection polygons) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MultiPolygon[] toMultiPolygonArray(Collection multiPolygons) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MultiLineString[] toMultiLineStringArray(Collection multiLineStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MultiPoint[] toMultiPointArray(Collection multiPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry toGeometry(Envelope envelope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrecisionModel getPrecisionModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point createPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point createPoint(Coordinate coordinate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point createPoint(CoordinateSequence coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiLineString createMultiLineString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiLineString createMultiLineString(LineString[] lineStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryCollection createGeometryCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryCollection createGeometryCollection(Geometry[] geometries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPolygon createMultiPolygon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPolygon createMultiPolygon(Polygon[] polygons) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearRing createLinearRing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearRing createLinearRing(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinearRing createLinearRing(CoordinateSequence coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPoint createMultiPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPoint createMultiPoint(Point[] point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPoint createMultiPoint(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPoint createMultiPointFromCoords(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiPoint createMultiPoint(CoordinateSequence coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createPolygon(LinearRing shell, LinearRing[] holes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createPolygon(CoordinateSequence shell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createPolygon(Coordinate[] shell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createPolygon(LinearRing shell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Polygon createPolygon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry buildGeometry(Collection geomList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString createLineString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString createLineString(Coordinate[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineString createLineString(CoordinateSequence coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry createEmpty(int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry createGeometry(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class CoordSeqCloneOp extends GeometryEditor.CoordinateSequenceOperation {

        CoordinateSequenceFactory coordinateSequenceFactory;

        public CoordSeqCloneOp(CoordinateSequenceFactory coordinateSequenceFactory) {
            this.coordinateSequenceFactory = coordinateSequenceFactory;
        }

        public CoordinateSequence edit(CoordinateSequence coordSeq, Geometry geometry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public int getSRID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int SRID;

    public CoordinateSequenceFactory getCoordinateSequenceFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
