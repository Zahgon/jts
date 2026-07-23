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

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jtstest.testbuilder.AppConstants;
import org.locationtech.jtstest.testbuilder.GeometryEditPanel;
import org.locationtech.jtstest.testbuilder.JTSTestBuilder;
import org.locationtech.jtstest.testbuilder.JTSTestBuilderFrame;
import org.locationtech.jtstest.testbuilder.ui.render.GeometryPainter;

public class FunctionsUtil {

    public static final Envelope DEFAULT_ENVELOPE = new Envelope(0, 100, 0, 100);

    public static Envelope getEnvelopeOrDefault(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryFactory getFactoryOrDefault(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryFactory getFactoryOrDefault(Geometry g1, Geometry g2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isShowingIndicators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void showIndicator(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void showIndicator(Geometry geom, Color lineClr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry buildGeometry(List geoms, Geometry parentGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry buildGeometry(Geometry[] geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry buildGeometryCollection(Geometry[] geoms, Geometry nullGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static GeometryFactory getFactory(Geometry[] geoms) {
        GeometryFactory gf = JTSTestBuilder.getGeometryFactory();
        if (geoms.length > 0) {
            gf = getFactoryOrDefault(geoms[0]);
        }
        return gf;
    }

    public static Geometry buildGeometry(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry[] toGeometryArray(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Geometry> elements(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
