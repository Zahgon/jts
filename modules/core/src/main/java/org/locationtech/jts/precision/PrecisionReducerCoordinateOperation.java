/*
 * Copyright (c) 2016 Martin Davis.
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
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.util.GeometryEditor;

public class PrecisionReducerCoordinateOperation extends GeometryEditor.CoordinateOperation {

    private PrecisionModel targetPM;

    private boolean removeCollapsed = true;

    public PrecisionReducerCoordinateOperation(PrecisionModel targetPM, boolean removeCollapsed) {
        this.targetPM = targetPM;
        this.removeCollapsed = removeCollapsed;
    }

    public Coordinate[] edit(Coordinate[] coordinates, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
