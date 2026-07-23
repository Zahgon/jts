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

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.testbuilder.ui.Viewport;

/**
 * Contains a list of styles and allows Geometrys
 * to be rendered using those styles.
 *
 * @author mbdavis
 */
public class StyleList implements Style {

    private List styleList = new ArrayList();

    public void paint(Geometry geom, Viewport viewport, Graphics2D g) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Style style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Style style, StyleFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnabled(Style style, boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled(Style style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StyleEntry getEntry(Style style) {
        int index = getEntryIndex(style);
        if (index < 0)
            return null;
        return (StyleEntry) styleList.get(index);
    }

    private int getEntryIndex(Style style) {
        for (int i = 0; i < styleList.size(); i++) {
            StyleEntry entry = (StyleEntry) styleList.get(i);
            if (entry.getStyle() == style)
                return i;
        }
        return -1;
    }

    public interface StyleFilter {

        boolean isFiltered(Style style);
    }
}

class StyleEntry {

    private Style style;

    private boolean isEnabled = true;

    private StyleList.StyleFilter filter = null;

    public StyleEntry(Style style) {
        this.style = style;
    }

    public StyleEntry(Style style, StyleList.StyleFilter filter) {
        this.style = style;
        this.filter = filter;
    }

    public void setEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFiltered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFullyEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Style getStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
