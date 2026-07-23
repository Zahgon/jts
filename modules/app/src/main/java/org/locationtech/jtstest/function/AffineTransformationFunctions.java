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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.AffineTransformation;
import org.locationtech.jts.geom.util.AffineTransformationFactory;
import org.locationtech.jtstest.geomfunction.Metadata;

public class AffineTransformationFunctions {

    @Metadata(description = "Transforms a geometry using 1, 2 or 3 control vectors")
    public static Geometry transformByVectors(Geometry g, Geometry control) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Transforms a geometry by mapping envelope baseline to target vector")
    public static Geometry transformByBaseline(Geometry g, Geometry destBaseline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate envelopeCentre(Geometry g) {
        return g.getEnvelopeInternal().centre();
    }

    private static Coordinate envelopeLowerLeft(Geometry g) {
        Envelope env = g.getEnvelopeInternal();
        return new Coordinate(env.getMinX(), env.getMinY());
    }

    public static Geometry transformToViewport(Geometry g, Geometry gViewport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static AffineTransformation viewportTrans(Envelope srcEnv, Envelope viewEnv, boolean isIsotropic) {
        // works even if W or H are zero, thanks to Java infinity value.
        double scaleW = viewEnv.getWidth() / srcEnv.getWidth();
        double scaleH = viewEnv.getHeight() / srcEnv.getHeight();
        double scaleX = scaleW;
        double scaleY = scaleH;
        if (isIsotropic) {
            // choose minimum scale to ensure source fits viewport
            double scale = Math.min(scaleW, scaleH);
            scaleX = scale;
            scaleY = scale;
        }
        Coordinate centre = srcEnv.centre();
        Coordinate viewCentre = viewEnv.centre();
        AffineTransformation trans = AffineTransformation.scaleInstance(scaleX, scaleY, centre.x, centre.y);
        // translate using envelope centres
        trans.translate(viewCentre.x - centre.x, viewCentre.y - centre.y);
        return trans;
    }

    public static Geometry stretchToViewport(Geometry g, Geometry gViewport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry scale(Geometry g, @Metadata(title = "Scale factor") double scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry reflectInX(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry reflectInY(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Rotate a geometry by an multiple of Pi radians")
    public static Geometry rotateByPiMultiple(Geometry g, @Metadata(title = "Angle (multiple of Pi)") double multipleOfPi) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Rotate a geometry around a point by an multiple of Pi radians")
    public static Geometry rotateByPiMultipleAroundPoint(Geometry g, Geometry pt, @Metadata(title = "Angle (multiple of Pi)") double multipleOfPi) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Rotate a geometry by an angle in radians")
    public static Geometry rotate(Geometry g, @Metadata(title = "Angle (radians)") double angle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Rotate a geometry around a point by an angle in radians")
    public static Geometry rotateAroundPoint(Geometry g, Geometry pt, @Metadata(title = "Angle (radians)") double angle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry translateCentreToOrigin(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry translateToOrigin(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Translates a geometry by an offset (dx,dy)")
    public static Geometry translate(Geometry g, @Metadata(title = "dX") double dx, @Metadata(title = "dY") double dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
