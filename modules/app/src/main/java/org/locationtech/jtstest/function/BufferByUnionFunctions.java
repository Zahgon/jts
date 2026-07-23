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
package org.locationtech.jtstest.function;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryCollectionIterator;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.operation.overlayng.OverlayNG;
import org.locationtech.jts.operation.overlayng.OverlayNGRobust;
import org.locationtech.jtstest.geomfunction.Metadata;

public class BufferByUnionFunctions {

    public static Geometry componentBuffers(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferByComponents(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferBySegments(Geometry g, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry bufferBySections(Geometry g, double distance, @Metadata(title = "Section Size") int maxChainSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry sectionBuffers(Geometry g, double distance, @Metadata(title = "Section Size") int maxChainSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
