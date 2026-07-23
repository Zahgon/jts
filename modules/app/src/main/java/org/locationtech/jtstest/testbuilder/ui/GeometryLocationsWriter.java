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
package org.locationtech.jtstest.testbuilder.ui;

import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Point;
import org.locationtech.jtstest.testbuilder.geom.ComponentLocater;
import org.locationtech.jtstest.testbuilder.geom.FacetLocater;
import org.locationtech.jtstest.testbuilder.geom.GeometryLocation;
import org.locationtech.jtstest.testbuilder.geom.VertexLocater;
import org.locationtech.jtstest.testbuilder.model.Layer;
import org.locationtech.jtstest.testbuilder.model.LayerList;

public class GeometryLocationsWriter {

    public static String writeLocation(LayerList layers, Coordinate pt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int MAX_ITEMS_TO_DISPLAY = 10;

    private boolean isHtmlFormatted = true;

    private String eol = null;

    private String highlightStart = null;

    private String highlightEnd = null;

    private String documentStart = null;

    private String documentEnd = null;

    public GeometryLocationsWriter() {
        setHtml(true);
    }

    public void setHtml(boolean isHtmlFormatted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String writeLocationString(LayerList layers, Coordinate pt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String writeSingleLocation(Layer lyr, Coordinate p, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String writeLocation(Layer lyr, Coordinate p, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String writeComponentLocation(Geometry geom, Coordinate p, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String writeFacetLocation(Geometry geom, Coordinate p, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String writeFacetLocations(List locs) {
        if (locs.size() <= 0)
            return null;
        StringBuffer buf = new StringBuffer();
        boolean isFirst = true;
        int count = 0;
        for (Iterator i = locs.iterator(); i.hasNext(); ) {
            GeometryLocation loc = (GeometryLocation) i.next();
            if (!isFirst) {
                buf.append(eol);
            }
            isFirst = false;
            buf.append(componentType(loc));
            buf.append(loc.isVertex() ? "Vert" : "Seg");
            buf.append(loc.toFacetString());
            if (!loc.isVertex()) {
                buf.append(" Len: " + loc.getLength());
            }
            if (count++ > MAX_ITEMS_TO_DISPLAY) {
                buf.append(eol + " & more..." + eol);
                break;
            }
        }
        return buf.toString();
    }

    private String componentType(GeometryLocation loc) {
        String compType = "";
        if (loc.getComponent() instanceof LinearRing) {
            boolean isCCW = Orientation.isCCW(loc.getComponent().getCoordinates());
            compType = "Ring" + (isCCW ? "-CCW" : "-CW ") + " ";
        } else if (loc.getComponent() instanceof LineString) {
            compType = "Line  ";
        } else if (loc.getComponent() instanceof Point) {
            compType = "Point ";
        }
        return compType;
    }

    public String OLDwriteLocation(Geometry geom, Coordinate p, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
