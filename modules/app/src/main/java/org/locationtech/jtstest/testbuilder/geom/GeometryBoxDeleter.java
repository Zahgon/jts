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
package org.locationtech.jtstest.testbuilder.geom;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.prep.PreparedGeometry;
import org.locationtech.jts.geom.prep.PreparedGeometryFactory;
import org.locationtech.jts.geom.util.GeometryEditor;

/**
 * Deletes vertices or components from a geometry
 * which lie inside a given box.
 * If the box completely contains one or more components
 * (including polygon holes), those components are deleted
 * and the operation stops.
 * Otherwise if the box contains a subset of vertices
 * from a component, those vertices are deleted.
 * When deleting vertices only <i>one</i> component of the geometry
 * is modified (the first one found which has vertices in the box).
 *
 * @author Martin Davis
 */
public class GeometryBoxDeleter {

    public static Geometry deleteComponentsAndVertices(Geometry geom, Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry deleteComponentsAndVertices(Geometry geom, Envelope env, boolean deleteIntersectingComponents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry deleteComponents(Geometry geom, Envelope env, boolean deleteIntersecting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry deleteVertices(Geometry geom, Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class BoxDeleteComponentOperation implements GeometryEditor.GeometryEditorOperation {

        private Envelope env;

        private boolean isEdited = false;

        private boolean deleteIntersecting;

        private PreparedGeometry envPrepGeom;

        public BoxDeleteComponentOperation(Envelope env) {
            this(env, false);
        }

        public BoxDeleteComponentOperation(Envelope env, boolean deleteIntersecting) {
            this.env = env;
            this.deleteIntersecting = deleteIntersecting;
        }

        public boolean isEdited() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Geometry edit(Geometry geometry, GeometryFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private PreparedGeometry getEnvelopeGeometry(GeometryFactory geomFactory) {
            if (envPrepGeom == null) {
                Geometry envGeom = geomFactory.toGeometry(env);
                envPrepGeom = PreparedGeometryFactory.prepare(envGeom);
            }
            return envPrepGeom;
        }
    }

    private static class BoxDeleteVertexOperation extends GeometryEditor.CoordinateOperation {

        private Envelope env;

        private boolean isEdited = false;

        public BoxDeleteVertexOperation(Envelope env) {
            this.env = env;
        }

        public boolean isEdited() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Coordinate[] edit(Coordinate[] coords, Geometry geometry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean hasVertexInBox(Coordinate[] coords) {
            for (int i = 0; i < coords.length; i++) {
                if (env.contains(coords[i])) {
                    return true;
                }
            }
            return false;
        }
    }
}
