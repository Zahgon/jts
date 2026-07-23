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
package org.locationtech.jtstest.testbuilder.ui.render;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
import javax.swing.Timer;
import org.locationtech.jtstest.testbuilder.GeometryEditPanel;
import org.locationtech.jtstest.testbuilder.ui.SwingWorker;

public class RenderManager {

    private GeometryEditPanel panel;

    private RendererSwingWorker worker = null;

    private Image image = null;

    private boolean isDirty = true;

    private Timer repaintTimer = new Timer(100, new ActionListener() {

        public void actionPerformed(ActionEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    });

    public RenderManager(GeometryEditPanel panel) {
        this.panel = panel;
        // start with a short time cycle to give better appearance
        repaintTimer.setInitialDelay(100);
    }

    public void setDirty(boolean isDirty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void componentResized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void render() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initImage() {
        if (image != null) {
            erase(image);
            return;
        }
        image = createPanelImage(panel);
    }

    private Image createPanelImage(JPanel panel) {
        return new BufferedImage(panel.getWidth(), panel.getHeight(), BufferedImage.TYPE_INT_ARGB);
    }

    public void erase(Image image) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyImage(Graphics g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void paintPanel() {
        copyImage(panel.getGraphics());
    }
}

class RendererSwingWorker extends SwingWorker {

    private Image image = null;

    private Renderer renderer;

    private boolean isRendering = true;

    public RendererSwingWorker(Renderer renderable, Image image) {
        this.renderer = renderable;
        this.image = image;
    }

    public Object construct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRendering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
