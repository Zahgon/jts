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
package org.locationtech.jts.simplify;

import java.util.HashMap;
import java.util.Map;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryComponentFilter;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.util.GeometryTransformer;

/**
 * Simplifies a geometry and ensures that
 * the result is a valid geometry having the
 * same dimension and number of components as the input,
 * and with the components having the same topological relationship.
 * <p>
 * If the input is a polygonal geometry
 * ( {@link Polygon} or {@link MultiPolygon} ):
 * <ul>
 * <li>The result has the same number of shells and holes as the input,
 * with the same topological structure
 * <li>The result rings touch at <b>no more</b> than the number of touching points in the input
 * (although they may touch at fewer points).
 * The key implication of this statement is that if the
 * input is topologically valid, so is the simplified output.
 * </ul>
 * For linear geometries, if the input does not contain
 * any intersecting line segments, this property
 * will be preserved in the output.
 * <p>
 * For polygonal geometries and LinearRings the ring endpoint will be simplified.
 * For LineStrings the endpoints will be unchanged.
 * <p>
 * For all geometry types, the result will contain
 * enough vertices to ensure validity.  For polygons
 * and closed linear geometries, the result will have at
 * least 4 vertices; for open linestrings the result
 * will have at least 2 vertices.
 * <p>
 * All geometry types are handled.
 * Empty and point geometries are returned unchanged.
 * Empty geometry components are deleted.
 * <p>
 * The simplification uses a maximum-distance difference algorithm
 * similar to the Douglas-Peucker algorithm.
 *
 * @author Martin Davis
 * @see DouglasPeuckerSimplifier
 */
public class TopologyPreservingSimplifier {

    public static Geometry simplify(Geometry geom, double distanceTolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry inputGeom;

    private TaggedLinesSimplifier lineSimplifier = new TaggedLinesSimplifier();

    private Map<LineString, TaggedLineString> linestringMap;

    public TopologyPreservingSimplifier(Geometry inputGeom) {
        this.inputGeom = inputGeom;
    }

    public void setDistanceTolerance(double distanceTolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getResultGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class LineStringTransformer extends GeometryTransformer {

        private Map<LineString, TaggedLineString> linestringMap;

        public LineStringTransformer(Map<LineString, TaggedLineString> linestringMap) {
            this.linestringMap = linestringMap;
        }

        protected CoordinateSequence transformCoordinates(CoordinateSequence coords, Geometry parent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A filter to add linear geometries to the linestring map
     * with the appropriate minimum size constraint.
     * Closed {@link LineString}s (including {@link LinearRing}s
     * have a minimum output size constraint of 4,
     * to ensure the output is valid.
     * For all other linestrings, the minimum size is 2 points.
     *
     * @author Martin Davis
     */
    static class LineStringMapBuilderFilter implements GeometryComponentFilter {

        TopologyPreservingSimplifier tps;

        LineStringMapBuilderFilter(TopologyPreservingSimplifier tps) {
            this.tps = tps;
        }

        public void filter(Geometry geom) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
