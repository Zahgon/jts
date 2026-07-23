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
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.testbuilder.geom.GeometryUtil;
import org.locationtech.jtstest.testbuilder.model.Layer;
import org.locationtech.jtstest.testbuilder.model.LayerList;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;

/**
 * @version 1.7
 */
public class StatsPanel extends JPanel {

    TestBuilderModel tbModel = null;

    JScrollPane jScrollPane1 = new JScrollPane();

    JTextArea txtStats = new JTextArea();

    BorderLayout tabPanelLayout = new BorderLayout();

    public StatsPanel() {
        try {
            jbInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setModel(TestBuilderModel tbModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void refresh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeGeomStats(LayerList lyrList, StringBuffer buf) {
        for (int i = 0; i < lyrList.size(); i++) {
            Layer lyr = lyrList.getLayer(i);
            writeGeomStats(lyr.getName(), lyr.getGeometry(), buf);
        }
    }

    private void writeGeomStats(String label, Geometry g, StringBuffer buf) {
        if (g == null)
            return;
        buf.append(label + " : ");
        buf.append(GeometryUtil.structureSummary(g));
        buf.append("\n");
        buf.append("    " + GeometryUtil.metricsSummary(g));
        buf.append("\n");
    }

    private void setString(String s) {
        txtStats.setText(s);
    }
}
