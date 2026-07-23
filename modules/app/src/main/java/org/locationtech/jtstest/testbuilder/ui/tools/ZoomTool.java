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

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import javax.swing.SwingUtilities;
import org.locationtech.jtstest.testbuilder.AppConstants;
import org.locationtech.jtstest.testbuilder.AppCursors;

/**
 * @version 1.7
 */
public class ZoomTool extends BasicTool {

    private static ZoomTool singleton = null;

    public static ZoomTool getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double zoomFactor = 2;

    private Point mouseStart = null;

    private Point mouseEnd = null;

    private Point2D panStart;

    public ZoomTool(double zoomFactor, Cursor cursor) {
        super(cursor);
        this.zoomFactor = zoomFactor;
    }

    public void mouseClicked(MouseEvent mouseEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isPanGesture(MouseEvent e) {
        return e.isControlDown() || SwingUtilities.isRightMouseButton(e);
    }

    private boolean isPanning() {
        return panStart != null;
    }

    public void mouseDragged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Graphics getBandGraphics() {
        Graphics g = panel().getGraphics();
        g.setColor(AppConstants.BAND_CLR);
        g.setXORMode(Color.white);
        return g;
    }

    private void drawBand(Graphics g) {
        if (isPanning()) {
            drawLine(g, mouseStart, mouseEnd);
        } else {
            drawRect(g, mouseStart, mouseEnd);
        }
    }

    public void mouseWheelMoved(MouseWheelEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int MIN_MOVEMENT = 5;

    private boolean isSignificantMouseMove(Point p) {
        int delta = Math.abs(mouseStart.x - p.x) + Math.abs(mouseStart.y - p.y);
        if (delta < MIN_MOVEMENT)
            return false;
        return true;
    }

    public static void drawRect(Graphics g, Point p0, Point p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void drawLine(Graphics g, Point p0, Point p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
