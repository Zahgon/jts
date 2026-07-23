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

import java.awt.Cursor;
import java.awt.Point;
import java.awt.Shape;
import java.awt.event.MouseEvent;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.testbuilder.JTSTestBuilder;

/**
 * @version 1.7
 */
public abstract class BoxBandTool extends IndicatorTool {

    private Point zoomBoxStart = null;

    private Point zoomBoxEnd = null;

    private boolean isControlKeyDown = false;

    private boolean isRightButton;

    public BoxBandTool() {
    }

    public BoxBandTool(Cursor cursor) {
        super(cursor);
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

    protected Shape getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int MIN_MOVEMENT = 3;

    private boolean isSignificantMouseMove() {
        if (zoomBoxEnd == null)
            return false;
        if (Math.abs(zoomBoxStart.x - zoomBoxEnd.x) < MIN_MOVEMENT)
            return false;
        if (Math.abs(zoomBoxStart.y - zoomBoxEnd.y) < MIN_MOVEMENT)
            return false;
        return true;
    }

    protected boolean isRightButton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isControlKeyDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Geometry getBox() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List getCoordinatesOfEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void gestureFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
