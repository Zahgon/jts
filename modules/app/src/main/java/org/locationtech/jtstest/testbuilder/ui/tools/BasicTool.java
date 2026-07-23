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
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jtstest.testbuilder.AppConstants;
import org.locationtech.jtstest.testbuilder.GeometryEditPanel;
import org.locationtech.jtstest.testbuilder.JTSTestBuilder;
import org.locationtech.jtstest.testbuilder.model.GeometryEditModel;
import org.locationtech.jtstest.testbuilder.ui.Viewport;

public abstract class BasicTool implements Tool {

    protected Cursor cursor = Cursor.getDefaultCursor();

    private PrecisionModel gridPM;

    private GeometryEditPanel panel;

    public BasicTool() {
        super();
    }

    public BasicTool(Cursor cursor) {
        super();
        this.cursor = cursor;
    }

    protected Graphics2D getGraphics2D() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseClicked(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseEntered(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseExited(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseDragged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void keyPressed(KeyEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void keyReleased(KeyEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void keyTyped(KeyEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseMoved(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseWheelMoved(MouseWheelEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Cursor getCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void activate(GeometryEditPanel panel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deactivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GeometryEditPanel panel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GeometryEditModel geomModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Viewport getViewport() {
        return panel().getViewport();
    }

    Point2D toView(Coordinate modePt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double toView(double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Point2D toModel(java.awt.Point viewPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Coordinate toModelCoordinate(java.awt.Point viewPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double toModel(double viewDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double getModelSnapTolerance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate toModelSnapped(Point2D p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate toModelSnappedToViewGrid(Point2D p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate toModelSnappedIfCloseToViewGrid(Point2D p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double gridSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    /*
  protected Coordinate toModelSnappedToDrawingGrid(Point2D p)
  {
    Point2D pt = panel().snapToGrid(getViewport().toModel(p));
    return new Coordinate(pt.getX(), pt.getY());
  }
  */
}
