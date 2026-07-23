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
package org.locationtech.jts.geom.util;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

/**
 * A framework for processes which transform an input {@link Geometry} into
 * an output {@link Geometry}, possibly changing its structure and type(s).
 * This class is a framework for implementing subclasses
 * which perform transformations on
 * various different Geometry subclasses.
 * It provides an easy way of applying specific transformations
 * to given geometry types, while allowing unhandled types to be simply copied.
 * Also, the framework ensures that if subcomponents change type
 * the parent geometries types change appropriately to maintain valid structure.
 * Subclasses will override whichever <code>transformX</code> methods
 * they need to to handle particular Geometry types.
 * <p>
 * A typically usage would be a transformation class that transforms <tt>Polygons</tt> into
 * <tt>Polygons</tt>, <tt>LineStrings</tt> or <tt>Points</tt>, depending on the geometry of the input
 * (For instance, a simplification operation).
 * This class would likely need to override the {@link #transformMultiPolygon(MultiPolygon, Geometry)}
 * method to ensure that if input Polygons change type the result is a <tt>GeometryCollection</tt>,
 * not a <tt>MultiPolygon</tt>.
 * <p>
 * The default behaviour of this class is simply to recursively transform
 * each Geometry component into an identical object by deep copying down
 * to the level of, but not including, coordinates.
 * <p>
 * All <code>transformX</code> methods may return <code>null</code>,
 * to avoid creating empty or invalid geometry objects. This will be handled correctly
 * by the transformer.   <code>transform<i>XXX</i></code> methods should always return valid
 * geometry - if they cannot do this they should return <code>null</code>
 * (for instance, it may not be possible for a transformLineString implementation
 * to return at least two points - in this case, it should return <code>null</code>).
 * The {@link #transform(Geometry)} method itself will always
 * return a non-null Geometry object (but this may be empty).
 *
 * @version 1.7
 *
 * @see GeometryEditor
 */
public class GeometryTransformer {

    /**
     * Possible extensions:
     * getParent() method to return immediate parent e.g. of LinearRings in Polygons
     */
    private Geometry inputGeom;

    protected GeometryFactory factory = null;

    // these could eventually be exposed to clients
    /**
     * <code>true</code> if empty geometries should not be included in the result
     */
    private boolean pruneEmptyGeometry = true;

    /**
     * <code>true</code> if a homogenous collection result
     * from a {@link GeometryCollection} should still
     * be a general GeometryCollection
     */
    private boolean preserveGeometryCollectionType = true;

    /**
     * <code>true</code> if the output from a collection argument should still be a collection
     */
    private boolean preserveCollections = false;

    /**
     * <code>true</code> if the type of the input should be preserved
     */
    private boolean preserveType = false;

    public GeometryTransformer() {
    }

    public Geometry getInputGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Geometry transform(Geometry inputGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final CoordinateSequence createCoordinateSequence(Coordinate[] coords) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final CoordinateSequence copy(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CoordinateSequence transformCoordinates(CoordinateSequence coords, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformPoint(Point geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformMultiPoint(MultiPoint geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformLinearRing(LinearRing geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformLineString(LineString geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformMultiLineString(MultiLineString geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformPolygon(Polygon geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformMultiPolygon(MultiPolygon geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry transformGeometryCollection(GeometryCollection geom, Geometry parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
