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
package org.locationtech.jtstest.testbuilder.ui.style;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Stroke;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.testbuilder.ui.ColorUtil;
import org.locationtech.jtstest.testbuilder.ui.Viewport;
import org.locationtech.jtstest.testbuilder.ui.render.GeometryPainter;

public class BasicStyle implements Style {

    private Color lineColor;

    private int lineAlpha = 255;

    private Color fillColor;

    private int fillAlpha = 150;

    private boolean isStroked = true;

    private boolean isFilled = true;

    private float strokeWidth = 1;

    private boolean isDashed = false;

    private float[] dashes = { 5 };

    public BasicStyle(Color lineColor, Color fillColor) {
        this.lineColor = lineColor;
        this.fillColor = fillColor;
    }

    public BasicStyle() {
    }

    public BasicStyle(BasicStyle style) {
        this.lineColor = style.lineColor;
        this.lineAlpha = style.lineAlpha;
        this.fillColor = style.fillColor;
        this.fillAlpha = style.fillAlpha;
        this.isStroked = style.isStroked;
        this.isFilled = style.isFilled;
        this.strokeWidth = style.strokeWidth;
        this.isDashed = style.isDashed;
        this.dashes = style.dashes.clone();
    }

    public BasicStyle copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void paint(Geometry geom, Viewport viewport, Graphics2D g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stroke createStroke() {
        if (strokeWidth <= 0)
            return null;
        if (!isDashed)
            return new BasicStroke(strokeWidth);
        dashes = createDashes(strokeWidth);
        return new BasicStroke(strokeWidth, BasicStroke.CAP_SQUARE, BasicStroke.JOIN_MITER, 10.0f, dashes, 0);
    }

    private float[] createDashes(float width) {
        float dashSize = 5;
        float len = 2 * dashSize * width;
        float dashFrac = 0.5f;
        return new float[] { (1f - dashFrac) * len, dashFrac * len };
    }

    public Color getLineColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLineColor(Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLineAlpha(int alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLineAlpha() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getFillColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFillColor(Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFillAlpha(int alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFillAlpha() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStroked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStroked(boolean isStroked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFilled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFilled(boolean isFilled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getStrokeWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStrokeWidth(float width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDashed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDashed(boolean isDashed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float[] getDashes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDashes(float[] dashArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
