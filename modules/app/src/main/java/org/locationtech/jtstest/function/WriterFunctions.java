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

import java.lang.reflect.InvocationTargetException;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.WKBWriter;
import org.locationtech.jts.io.geojson.GeoJsonWriter;
import org.locationtech.jts.io.gml2.GMLWriter;
import org.locationtech.jts.io.kml.KMLWriter;
import org.locationtech.jtstest.geomfunction.Metadata;
import org.locationtech.jtstest.testbuilder.io.SVGTestWriter;
import org.locationtech.jtstest.util.ClassUtil;
import org.locationtech.jtstest.util.io.WKBDumper;

public class WriterFunctions {

    public static String writeKML(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String writeGML(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String writeOra(Geometry g) throws SecurityException, IllegalArgumentException, ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String writeWKB(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String dumpWKB(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String writeGeoJSON(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String writeGeoJSONFixDecimal(Geometry g, @Metadata(title = "Num Decimals") int numDecimals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String writeSVG(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
