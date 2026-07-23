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
package org.locationtech.jtstest.testbuilder.ui.tools;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.event.MouseEvent;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.util.List;
import org.locationtech.jts.awt.GeometryCollectionShape;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.AffineTransformation;
import org.locationtech.jtstest.testbuilder.AppCursors;
import org.locationtech.jtstest.testbuilder.geom.GeometryComponentTransformer;
import org.locationtech.jtstest.testbuilder.geom.GeometryLocation;

/**
 * @version 1.7
 */
public class MoveTool extends IndicatorTool {

    private static MoveTool instance = null;

    private Point2D startIndicatorLoc = null;

    private Coordinate currentVertexLoc = null;

    private Geometry targetComp;

    public static MoveTool getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MoveTool() {
        super(AppCursors.EDIT_VERTEX);
    }

    private Geometry getComponent(Coordinate pt, double tolerance) {
        List<GeometryLocation> geoms = geomModel().getComponents(pt, tolerance);
        if (geoms.size() <= 0)
            return null;
        return geoms.get(0).getComponent();
    }

    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void execute(Coordinate fromLoc, Coordinate toLoc, boolean isComponentMoved) {
        double dx = toLoc.getX() - fromLoc.getX();
        double dy = toLoc.getY() - fromLoc.getY();
        AffineTransformation trans = AffineTransformation.translationInstance(dx, dy);
        Geometry geomTrans = null;
        if (isComponentMoved) {
            geomTrans = GeometryComponentTransformer.transform(geomModel().getGeometry(), targetComp, trans);
        } else {
            geomTrans = GeometryComponentTransformer.transform(geomModel().getGeometry(), trans);
        }
        geomModel().setGeometry(geomTrans);
    }

    public void mouseDragged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Shape getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Rectangle boxTarget(int dx, int dy) {
        Envelope env = null;
        if (targetComp != null) {
            env = targetComp.getEnvelopeInternal();
        } else if (geomModel().getGeometry() != null) {
            env = geomModel().getGeometry().getEnvelopeInternal();
        }
        if (env == null)
            return null;
        return box(env, dx, dy);
    }

    private Rectangle box(Envelope env, int dx, int dy) {
        Coordinate envLL = new Coordinate(env.getMinX(), env.getMinY());
        Point2D boxLL = toView(envLL);
        Coordinate envUR = new Coordinate(env.getMaxX(), env.getMaxY());
        Point2D boxUR = toView(envUR);
        int width = (int) Math.abs(boxUR.getX() - boxLL.getX());
        int height = (int) Math.abs(boxUR.getY() - boxLL.getY());
        return new Rectangle((int) boxLL.getX() + dx, (int) boxUR.getY() + dy, width, height);
    }
}
