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
import org.locationtech.jts.geom.util.GeometryEditor;

public class GeometryVertexMover {

    public static Geometry move(Geometry geom, Coordinate fromLoc, Coordinate toLoc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class MoveVertexOperation extends GeometryEditor.CoordinateOperation {

        private Coordinate fromLoc;

        private Coordinate toLoc;

        public MoveVertexOperation(Coordinate fromLoc, Coordinate toLoc) {
            this.fromLoc = fromLoc;
            this.toLoc = toLoc;
        }

        public Coordinate[] edit(Coordinate[] coords, Geometry geometry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
