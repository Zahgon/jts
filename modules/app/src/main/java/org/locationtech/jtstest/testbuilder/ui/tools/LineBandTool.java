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
import java.awt.Shape;
import java.awt.event.MouseEvent;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;

public abstract class LineBandTool extends IndicatorTool {

    // in model space
    private List coordinates = new ArrayList();

    protected Coordinate tentativeCoordinate;

    // set this to true if band should be closed
    private boolean closeRing = false;

    private int clickCountToFinish = 2;

    private boolean drawBandLines = true;

    public LineBandTool() {
        super();
    }

    public LineBandTool(Cursor cursor) {
        super(cursor);
    }

    protected void setCloseRing(boolean closeRing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setClickCountToFinishGesture(int clickCountToFinish) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setDrawBandLines(boolean drawBandLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate lastCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void mouseLocationChanged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseMoved(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseDragged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void add(Coordinate c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Shape getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void drawVertices(GeneralPath path) {
        for (int i = 0; i < coordinates.size(); i++) {
            Coordinate coord = (Coordinate) coordinates.get(i);
            Point2D p = toView(coord);
            path.moveTo((int) p.getX() - 2, (int) p.getY() - 2);
            path.lineTo((int) p.getX() + 2, (int) p.getY() - 2);
            path.lineTo((int) p.getX() + 2, (int) p.getY() + 2);
            path.lineTo((int) p.getX() - 2, (int) p.getY() + 2);
            path.lineTo((int) p.getX() - 2, (int) p.getY() - 2);
        }
    }

    protected boolean isFinishingRelease(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Coordinate[] toArray(List coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void finishGesture() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void bandFinished() throws Exception;
}
