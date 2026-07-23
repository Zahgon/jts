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
import org.locationtech.jts.geom.util.GeometryEditor;

public class GeometryVertexInserter {

    public static Geometry insert(Geometry geom, LineString line, int segIndex, Coordinate newVertex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class InsertVertexOperation extends GeometryEditor.CoordinateOperation {

        private LineString line;

        private int segIndex;

        private Coordinate newVertex;

        public InsertVertexOperation(LineString line, int segIndex, Coordinate newVertex) {
            this.line = line;
            this.segIndex = segIndex;
            this.newVertex = newVertex;
        }

        public Coordinate[] edit(Coordinate[] coords, Geometry geometry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
