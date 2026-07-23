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

import java.awt.Shape;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import javax.swing.SwingUtilities;
import org.locationtech.jts.awt.GeometryCollectionShape;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jtstest.testbuilder.AppCursors;
import org.locationtech.jtstest.testbuilder.geom.GeometryLocation;

/**
 * @version 1.7
 */
public class EditVertexTool extends IndicatorTool {

    private static EditVertexTool instance = null;

    //Point2D currentIndicatorLoc = null;
    Coordinate currentVertexLoc = null;

    private Coordinate selectedVertexLocation = null;

    private Coordinate[] adjVertices = null;

    public static EditVertexTool getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private EditVertexTool() {
        super(AppCursors.EDIT_VERTEX);
    }

    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseDragged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseClicked(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Shape getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final double IND_CIRCLE_RADIUS = 10.0;

    protected Shape getIndicatorCircle(Point2D p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
