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

import java.awt.Color;
import org.locationtech.jtstest.testbuilder.AppColors;

/**
 * Settings to configure the appearance of the Geometry View.
 *
 * @author Martin Davis
 */
public class ViewStyle {

    // the default values here are the ones shown in UI on app startup
    private boolean isGridEnabled = true;

    private boolean isLegendEnabled = false;

    private boolean isLegendBorderEnabled = true;

    private boolean isLegendStatsEnabled;

    private boolean isLegendMetricsEnabled;

    private Color legendFillClr = Color.WHITE;

    private boolean isTitleEnabled = false;

    private boolean isTitleBorderEnabled = true;

    private Color titleFillClr = Color.WHITE;

    private String title = "";

    private Color clrBackground = AppColors.GEOM_VIEW_BACKGROUND;

    private boolean isBorderEnabled;

    private Color borderClr = Color.GRAY;

    public ViewStyle() {
    }

    public void setGridEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGridEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLegendEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLegendEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitleEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTitleEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBackground(Color clrBackground) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getBackground() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLegendBorderEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLegendBorderEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitleBorderEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getLegendFill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLegendFill(Color fillClr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTitleBorderEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitleFill(Color fillClr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getTitleFill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBorderEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBorderEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBorderColor(Color clr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getBorderColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLegendStatsEnabled(boolean isEabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLegendStatsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLegendMetricsEnabled(boolean isEabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLegendMetricsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
