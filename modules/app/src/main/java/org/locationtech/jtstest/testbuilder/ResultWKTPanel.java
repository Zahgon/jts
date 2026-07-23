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
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.util.Memory;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.util.ExceptionFormatter;

/**
 * @version 1.7
 */
public class ResultWKTPanel extends JPanel {

    TestBuilderModel tbModel = null;

    String opName;

    JScrollPane jScrollPane1 = new JScrollPane();

    JTextArea txtResult = new JTextArea();

    JPanel labelPanel = new JPanel();

    JLabel functionLabel = new JLabel();

    JLabel timeLabel = new JLabel();

    JLabel memoryLabel = new JLabel();

    GridLayout labelPanelLayout = new GridLayout(1, 3);

    JPanel panelLHBtns = new JPanel();

    JButton copyButton = new JButton();

    JButton copyToTestButton = new JButton();

    JPanel rButtonPanel = new JPanel();

    //  FlowLayout rButtonPanelLayout = new FlowLayout();
    GridLayout rButtonPanelLayout = new GridLayout();

    BorderLayout rPanelLayout = new BorderLayout();

    BorderLayout tabPanelLayout = new BorderLayout();

    public ResultWKTPanel() {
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

    public void setOpName(String opName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRunningTime(String time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutedTime(String time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResult(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setGeometry(Geometry g) {
        String str = tbModel.getResultDisplayString(g);
        txtResult.setText(str);
        txtResult.setBackground(AppColors.BACKGROUND);
    }

    private void setString(String s) {
        txtResult.setText(s);
        txtResult.setBackground(AppColors.BACKGROUND);
    }

    private void setError(Throwable ex) {
        String exStr = ExceptionFormatter.getFullString(ex);
        txtResult.setText(exStr);
        txtResult.setBackground(Color.pink);
    }

    void rCopyButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void copyToTestButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
