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
package org.locationtech.jtstest.testbuilder.topostretch;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.GeometryEditor;

public class GeometryVerticesMover {

    public static Geometry move(Geometry geom, Map moves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry geom;

    private Map moves;

    private List modifiedCoords = new ArrayList();

    public GeometryVerticesMover(Geometry geom, Map moves) {
        this.geom = geom;
        this.moves = moves;
    }

    public Geometry move() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getModifiedCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class MoveVerticesOperation extends GeometryEditor.CoordinateOperation {

        private Map moves;

        public MoveVerticesOperation(Map moves) {
            this.moves = moves;
        }

        public Coordinate[] edit(Coordinate[] coords, Geometry geometry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Coordinate movedPt(Coordinate orig) {
            Coordinate newLoc = (Coordinate) moves.get(orig);
            if (newLoc == null)
                return orig;
            Coordinate mod = (Coordinate) newLoc.clone();
            modifiedCoords.add(mod);
            return mod;
        }
    }
}
