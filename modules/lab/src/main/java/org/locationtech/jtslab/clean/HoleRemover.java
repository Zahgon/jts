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
import org.locationtech.jts.geom.util.GeometryMapper;
import org.locationtech.jts.geom.util.GeometryMapper.MapOp;

/**
 * Removes holes which match a given predicate.
 *
 * @author Martin Davis
 */
public class HoleRemover {

    public interface Predicate {

        boolean value(Geometry geom);
    }

    private Geometry geom;

    private Predicate isRemoved;

    /**
     * Creates a new hole remover instance.
     *
     * @param geom the geometry to process
     */
    public HoleRemover(Geometry geom, Predicate isRemoved) {
        this.geom = geom;
        this.isRemoved = isRemoved;
    }

    public Geometry getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class HoleRemoverMapOp implements MapOp {

        public Geometry map(Geometry geom) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class PolygonHoleRemover {

        public static Polygon clean(Polygon poly, Predicate isRemoved) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Polygon poly;

        private Predicate isRemoved;

        public PolygonHoleRemover(Polygon poly, Predicate isRemoved) {
            this.poly = poly;
            this.isRemoved = isRemoved;
        }

        public Polygon getResult() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
