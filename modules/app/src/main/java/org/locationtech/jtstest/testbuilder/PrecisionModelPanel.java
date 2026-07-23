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

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import org.locationtech.jts.geom.PrecisionModel;

/**
 * @version 1.7
 */
public class PrecisionModelPanel extends JPanel {

    private PrecisionModel precisionModel;

    //============================================
    JLabel jLabel1 = new JLabel();

    JTextField txtScale = new JTextField();

    GridBagLayout gridBagLayout1 = new GridBagLayout();

    JLabel jLabel4 = new JLabel();

    JRadioButton rbFixed = new JRadioButton();

    JRadioButton rbFloating = new JRadioButton();

    ButtonGroup btnGrpmodelType = new ButtonGroup();

    private JRadioButton rbFloatingSingle = new JRadioButton();

    public PrecisionModelPanel() {
        try {
            jbInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrecisionModel(PrecisionModel precisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrecisionModel getPrecisionModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void updateDisplay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isFloatingSelected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbFloating_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbFixed_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbFloatingSingle_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
