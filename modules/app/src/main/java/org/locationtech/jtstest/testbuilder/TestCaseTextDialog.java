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
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import org.locationtech.jtstest.testbuilder.io.IOUtil;
import org.locationtech.jtstest.testbuilder.io.JavaTestWriter;
import org.locationtech.jtstest.testbuilder.io.SVGTestWriter;
import org.locationtech.jtstest.testbuilder.io.XMLTestWriter;
import org.locationtech.jtstest.testbuilder.model.TestCaseEdit;

/**
 * @version 1.7
 */
public class TestCaseTextDialog extends JDialog {

    private TestCaseEdit test;

    //----------------------------------
    JPanel dialogPanel = new JPanel();

    BorderLayout borderLayout1 = new BorderLayout();

    JScrollPane jScrollPane1 = new JScrollPane();

    JTextArea txtGeomView = new JTextArea();

    JPanel jPanel1 = new JPanel();

    JPanel cmdButtonPanel = new JPanel();

    BorderLayout borderLayout2 = new BorderLayout();

    BorderLayout borderLayout3 = new BorderLayout();

    JButton btnCopy = new JButton();

    JButton btnOk = new JButton();

    JPanel textFormatPanel = new JPanel();

    JPanel allOptionsPanel = new JPanel();

    JPanel functionsPanel = new JPanel();

    BoxLayout boxLayout1 = new BoxLayout(functionsPanel, BoxLayout.Y_AXIS);

    ButtonGroup textFormatGroup = new ButtonGroup();

    JRadioButton rbSVG = new JRadioButton();

    JRadioButton rbXML = new JRadioButton();

    JRadioButton rbXMLWKB = new JRadioButton();

    JRadioButton rbTestCaseJava = new JRadioButton();

    JRadioButton rbJTSJava = new JRadioButton();

    JRadioButton rbWKB = new JRadioButton();

    JRadioButton rbWKT = new JRadioButton();

    JRadioButton rbWKTFormatted = new JRadioButton();

    JRadioButton rbGML = new JRadioButton();

    JCheckBox intersectsCB = new JCheckBox();

    public TestCaseTextDialog(Frame frame, String title, boolean modal) {
        super(frame, title, modal);
        try {
            jbInit();
            pack();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public TestCaseTextDialog() {
        this(null, "", false);
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTestCase(TestCaseEdit test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void btnOk_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void btnSelect_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbTestCaseJava_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbXML_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbXMLWKB_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbSVG_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbWKB_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbWKT_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbWKTFormatted_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rbGML_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeView(String a, String b, String result) {
        txtGeomView.setText("");
        writeViewGeometry(AppStrings.GEOM_LABEL_A, a);
        writeViewGeometry(AppStrings.GEOM_LABEL_B, b);
        writeViewGeometry(AppStrings.GEOM_LABEL_RESULT, result);
    }

    private void writeViewGeometry(String tag, String str) {
        if (str == null || str.length() <= 0)
            return;
        txtGeomView.append(tag + ":\n\n");
        txtGeomView.append(str);
        txtGeomView.append("\n\n");
    }
}
