/*
 * Copyright (c) 2020 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jtstest.testbuilder.ui.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.Stroke;
import org.locationtech.jts.awt.FontGlyphReader;
import org.locationtech.jtstest.testbuilder.ui.Viewport;

public class TitleElement {

    private static final int BOX_MARGIN = 10;

    private static final int DEFAULT_FONT_SIZE = 14;

    private Viewport viewport;

    private String title = "";

    private Font font = new Font(FontGlyphReader.FONT_SANSERIF, Font.BOLD, DEFAULT_FONT_SIZE);

    private int borderSize = 1;

    private boolean isBorderEnabled = true;

    private Color fillClr = Color.WHITE;

    private Paint borderColor;

    public TitleElement(Viewport viewport) {
        this.viewport = viewport;
    }

    public void setBorderEnabled(boolean isBorderEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBorder(int borderSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBorderColor(Color clr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFill(Color clr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void paint(Graphics2D g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void drawBox(Rectangle box, Graphics2D g) {
        g.setPaint(fillClr);
        g.fill(box);
        if (isBorderEnabled && borderSize > 0) {
            Stroke strokeBox = new // Width of stroke
            BasicStroke(// Width of stroke
            borderSize, // End cap style
            BasicStroke.CAP_BUTT, // Join style
            BasicStroke.JOIN_MITER, // Miter limit
            10, // Dash pattern
            null, // Dash phase
            0);
            g.setStroke(strokeBox);
            g.setPaint(borderColor);
            g.draw(box);
        }
    }
}
