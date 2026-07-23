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
package org.locationtech.jtslab.clean;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.prep.PreparedGeometry;
import org.locationtech.jts.geom.prep.PreparedGeometryFactory;
import org.locationtech.jts.geom.util.GeometryMapper;
import org.locationtech.jts.geom.util.GeometryMapper.MapOp;

/**
 * Removes holes which are invalid due to not being wholly covered by the parent shell.
 * <p>
 * Notes:
 * <ul>
 * <li>Does not remove holes which are invalid due to touching other rings at more than one point
 * <li>Does not remove holes which are nested inside another hole
 * </ul>
 *
 * @author Martin Davis
 */
public class InvalidHoleRemover {

    public static Geometry clean(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry geom;

    /**
     * Creates a new invalid hole remover instance.
     *
     * @param geom the geometry to process
     */
    public InvalidHoleRemover(Geometry geom) {
        this.geom = geom;
    }

    public Geometry getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class InvalidHoleRemoverMapOp implements MapOp {

        public Geometry map(Geometry geom) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class PolygonInvalidHoleRemover {

        public static Polygon clean(Polygon poly) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Polygon poly;

        public PolygonInvalidHoleRemover(Polygon poly) {
            this.poly = poly;
        }

        public Polygon getResult() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
