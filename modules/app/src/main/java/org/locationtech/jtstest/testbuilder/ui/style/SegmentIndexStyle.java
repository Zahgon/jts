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

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import org.locationtech.jts.awt.FontGlyphReader;
import org.locationtech.jts.geom.Quadrant;
import org.locationtech.jtstest.testbuilder.ui.Viewport;

public class SegmentIndexStyle extends SegmentStyle {

    private final static double MIN_LEN = 10;

    private final static int CHAR_WIDTH_APPROX = 6;

    private final static int CHAR_HEIGHT_APPROX = 6;

    private final static int VERTEX_OFFSET = 15;

    private final static int BOX_PAD = 1;

    private final static Font FONT = new Font(FontGlyphReader.FONT_SANSSERIF, Font.PLAIN, 10);

    private static final int MIN_LABEL_DIST = 300;

    private Color color = Color.RED;

    private double lastX = 0;

    private double lastY = 0;

    public SegmentIndexStyle(Color color) {
        this.color = color;
    }

    protected void paint(int index, Point2D p0, Point2D p1, int lineType, Viewport vp, Graphics2D gr) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double distToLast(double x, double y) {
        return (x - lastX) * (x - lastX) + (y - lastY) * (y - lastY);
    }
}
