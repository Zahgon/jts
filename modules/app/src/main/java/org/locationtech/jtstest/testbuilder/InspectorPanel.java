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
package org.locationtech.jtstest.testbuilder;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.util.Comparator;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.testbuilder.controller.JTSTestBuilderController;
import org.locationtech.jtstest.testbuilder.geom.GeometryComponentDeleter;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;

public class InspectorPanel extends TestBuilderPanel {

    private static final int BOX_SPACER = 5;

    GeometryTreePanel geomTreePanel;

    private JButton btnExpand = new JButton();

    private JButton btnDelete;

    JLabel lblGeom = new JLabel();

    private boolean showExpand = true;

    private int source;

    private Geometry geometry;

    private Comparator<GeometricObjectNode> sorterArea;

    private Comparator<GeometricObjectNode> sorterLen;

    private Comparator<GeometricObjectNode> sorterNumPoints;

    public InspectorPanel() {
        this(true);
    }

    public InspectorPanel(boolean showExpand) {
        super();
        this.showExpand = showExpand;
        uiInit();
    }

    protected void uiInit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void btnExpand_actionPerformed() {
        JTSTestBuilder.controller().inspectGeometryDialogForCurrentCase();
    }

    private void actionZoom(ActionEvent e) {
        Geometry geom = geomTreePanel.getSelectedGeometry();
        JTSTestBuilderFrame.getGeometryEditPanel().zoom(geom);
        //-- would be nice to flash, but zoom is too slow
        //JTSTestBuilder.controller().flash(geom);
    }

    private void actionZoomNext(ActionEvent e, int direction) {
        boolean isZoom = SwingUtil.isCtlKeyPressed(e);
        geomTreePanel.moveToNextNode(direction);
        Geometry geom = geomTreePanel.getSelectedGeometry();
        if (geom == null)
            return;
        if (isZoom) {
            JTSTestBuilderFrame.getGeometryEditPanel().zoom(geom);
            //-- would be nice to flash, but zoom is too slow
        } else {
            JTSTestBuilder.controller().flash(geom);
        }
    }

    private void actionCopy(ActionEvent e) {
        boolean isFormatted = SwingUtil.isCtlKeyPressed(e);
        Geometry geom = geomTreePanel.getSelectedGeometry();
        if (geom == null)
            return;
        SwingUtil.copyToClipboard(geom, isFormatted);
    }

    private void deleteGeom() {
        Geometry geomComp = geomTreePanel.getSelectedGeometry();
        if (geomComp == null)
            return;
        Geometry geomEdit = GeometryComponentDeleter.deleteComponent(geometry, geomComp);
        JTSTestBuilderController.model().getGeometryEditModel().setGeometry(source, geomEdit);
        updateGeometry(geomEdit);
    }

    public void setGeometry(String tag, Geometry geom, int source, boolean isEditable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateGeometry(Geometry geom) {
        this.geometry = geom;
        geomTreePanel.populate(geometry, source);
    }

    public void sortNone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sortByArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sortByLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sortByNumPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
