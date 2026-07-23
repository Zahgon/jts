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
package org.locationtech.jts.precision;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygonal;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.util.GeometryEditor;

/**
 * Reduces the precision of the coordinates of a {@link Geometry}
 * according to the supplied {@link PrecisionModel}, without
 * attempting to preserve valid topology.
 * <p>
 * In the case of {@link Polygonal} geometries,
 * the topology of the resulting geometry may be invalid if
 * topological collapse occurs due to coordinates being shifted.
 * It is up to the client to check this and handle it if necessary.
 * Collapses may not matter for some uses.  An example
 * is simplifying the input to the buffer algorithm.
 * The buffer algorithm does not depend on the validity of the input geometry.
 *
 * @version 1.7
 *
 * @deprecated use GeometryPrecisionReducer
 */
public class SimpleGeometryPrecisionReducer {

    public static Geometry reduce(Geometry g, PrecisionModel precModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PrecisionModel newPrecisionModel;

    private boolean removeCollapsed = true;

    private boolean changePrecisionModel = false;

    public SimpleGeometryPrecisionReducer(PrecisionModel pm) {
        newPrecisionModel = pm;
    }

    public void setRemoveCollapsedComponents(boolean removeCollapsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChangePrecisionModel(boolean changePrecisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry reduce(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class PrecisionReducerCoordinateOperation extends GeometryEditor.CoordinateOperation {

        public Coordinate[] edit(Coordinate[] coordinates, Geometry geom) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
