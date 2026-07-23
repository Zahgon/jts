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
package org.locationtech.jtstest.testbuilder.io;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.test.Testable;
import org.locationtech.jtstest.testbuilder.geom.GeometryUtil;
import org.locationtech.jtstest.util.io.SVGWriter;

/**
 * @version 1.7
 */
public class SVGTestWriter {

    public static String writeTestSVG(Testable test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String writeSVG(Geometry ga, Geometry gb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SVGWriter svgWriter = new SVGWriter();

    public SVGTestWriter() {
    }

    public String write(Testable testable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String write(Geometry ga, Geometry gb, String name, String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Envelope sceneEnv(Geometry ga, Geometry gb) {
        Envelope env = new Envelope();
        if (ga != null)
            env.expandToInclude(GeometryUtil.totalEnvelope(ga));
        if (gb != null)
            env.expandToInclude(GeometryUtil.totalEnvelope(gb));
        double envDiam = env.getDiameter();
        env.expandBy(envDiam * 0.02);
        return env;
    }

    private void writeGeometryElement(Geometry g, String fillClr, String strokeClr, StringBuffer text) {
        if (g == null)
            return;
        writeGeometryStyled(g, fillClr, strokeClr, text);
        text.append("\n");
    }

    private void writeGeometryStyled(Geometry g, String fillClr, String strokeClr, StringBuffer text) {
        String gstyle = "<g style='fill:" + fillClr + "; fill-opacity:0.5; stroke:" + strokeClr + "; stroke-width:1; stroke-opacity:1; stroke-miterlimit:4; stroke-linejoin:miter; stroke-linecap:square' >\n";
        text.append(gstyle);
        text.append(write(g));
        text.append("\n</g>\n");
    }

    private String write(Geometry geometry) {
        if (geometry == null) {
            return "";
        }
        return svgWriter.write(geometry);
    }
}
