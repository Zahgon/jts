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
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.operation.valid.IsSimpleOp;
import org.locationtech.jts.operation.valid.IsValidOp;
import org.locationtech.jts.operation.valid.TopologyValidationError;
import org.locationtech.jtstest.testbuilder.event.ValidPanelEvent;
import org.locationtech.jtstest.testbuilder.event.ValidPanelListener;
import org.locationtech.jtstest.testbuilder.model.TestCaseEdit;

/**
 * @version 1.7
 */
public class ValidPanel extends JPanel {

    private static final int TEXT_BOX_WIDTH = 240;

    TestCaseEdit testCase;

    private Coordinate markPoint = null;

    //===========================================
    JTextField txtIsValid = new JTextField();

    JTextField txtIsSimple = new JTextField();

    JTextArea taInvalidMsg = new JTextArea();

    JLabel lblValidSimple = new JLabel();

    JPanel panelValidSimple = new JPanel();

    private transient Vector validPanelListeners;

    GridLayout gridLayout1 = new GridLayout();

    JPanel markPanel = new JPanel();

    JPanel markBtnPanel = new JPanel();

    JTextField txtMarkLocation = new JTextField();

    JTextField txtMarkLabel = new JTextField();

    GridBagLayout gridBagLayout1 = new GridBagLayout();

    JLabel lblMark = new JLabel();

    JButton btnClearMark = new JButton();

    JButton btnSetMark = new JButton();

    private JCheckBox cbInvertedRingAllowed;

    JRadioButton rbA = new JRadioButton();

    JRadioButton rbB = new JRadioButton();

    JRadioButton rbResult = new JRadioButton();

    public ValidPanel() {
        try {
            jbInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTestCase(TestCaseEdit testCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getMarkPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clearAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void btnValidate_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TopologyValidationError checkValid(Geometry geom, boolean isAllowInverted) {
        TopologyValidationError err = null;
        if (geom != null) {
            IsValidOp validOp = new IsValidOp(geom);
            if (isAllowInverted) {
                validOp.setSelfTouchingRingFormingHoleValid(true);
            }
            err = validOp.getValidationError();
        }
        return err;
    }

    private Geometry getGeometry() {
        if (rbA.isSelected())
            return testCase.getGeometry(0);
        if (rbB.isSelected())
            return testCase.getGeometry(1);
        return testCase.getResult();
    }

    void btnSimple_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setFlagText(JTextField txt, boolean val) {
        txt.setText(val ? "Y" : "N");
        txt.setBackground(val ? AppColors.BACKGROUND : AppColors.BACKGROUND_ERROR);
    }

    private void clearFlag(JTextField txt) {
        txt.setText("");
        txt.setBackground(AppColors.BACKGROUND);
    }

    private void setMarkPoint(Coordinate coord) {
        markPoint = coord;
        String markText = "";
        if (markPoint != null) {
            markText = " " + coord.x + "  " + coord.y + " ";
        }
        txtMarkLocation.setText(markText);
        fireSetHighlightPerformed(new ValidPanelEvent(this));
    }

    private void clearMark() {
        setMarkPoint(null);
    }

    public synchronized void removeValidPanelListener(ValidPanelListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addValidPanelListener(ValidPanelListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireSetHighlightPerformed(ValidPanelEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void btnSetMark_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Coordinate parseXY(String xyStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double parseNumber(String[] xy, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
