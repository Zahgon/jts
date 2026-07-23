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
package org.locationtech.jts.geom.prep;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Lineal;
import org.locationtech.jts.geom.Polygonal;
import org.locationtech.jts.geom.Puntal;

/**
 * A factory for creating {@link PreparedGeometry}s.
 * It chooses an appropriate implementation of PreparedGeometry
 * based on the geometric type of the input geometry.
 * <p>
 * In the future, the factory may accept hints that indicate
 * special optimizations which can be performed.
 * <p>
 * Instances of this class are thread-safe.
 *
 * @author Martin Davis
 */
public class PreparedGeometryFactory {

    public static PreparedGeometry prepare(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PreparedGeometryFactory() {
    }

    public PreparedGeometry create(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
