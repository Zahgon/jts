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
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.util.GeometryEditor;

public class GeometryVertexDeleter {

    public static Geometry delete(Geometry geom, LineString line, int vertexIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class DeleteVertexOperation extends GeometryEditor.CoordinateOperation {

        private LineString line;

        private int vertexIndex;

        private Coordinate newVertex;

        public DeleteVertexOperation(LineString line, int vertexIndex) {
            this.line = line;
            this.vertexIndex = vertexIndex;
        }

        public Coordinate[] edit(Coordinate[] coords, Geometry geometry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
