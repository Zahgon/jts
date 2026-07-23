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
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.testbuilder.geom.GeometryUtil;
import org.locationtech.jtstest.testbuilder.io.IOUtil;
import org.locationtech.jtstest.testbuilder.model.DisplayParameters;
import org.locationtech.jtstest.testbuilder.model.GeometryEditModel;
import org.locationtech.jtstest.testbuilder.model.GeometryType;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.testbuilder.ui.dnd.FileDrop;
import org.locationtech.jtstest.util.GeometryTextCleaner;
import org.locationtech.jtstest.util.io.MultiFormatReader;

/**
 * @version 1.7
 */
public class WKTPanel extends JPanel {

    TestBuilderModel tbModel;

    GridBagLayout gridBagLayout1 = new GridBagLayout();

    JPanel panelAB = new JPanel();

    JButton loadButton = new JButton();

    JButton inspectButton = new JButton();

    JButton exchangeButton = new JButton();

    TitledBorder titledBorder1;

    JLabel bLabel = new JLabel();

    GridBagLayout gridBagLayout2 = new GridBagLayout();

    JLabel aLabel = new JLabel();

    JPanel aPanel = new JPanel();

    JButton aCopyButton = new JButton();

    JButton aPasteButton = new JButton();

    JButton aCutButton = new JButton();

    //    JPanel aButtonPanel = new JPanel();
    Box aLabelPanel = Box.createVerticalBox();

    Box aButtonPanel = Box.createVerticalBox();

    FlowLayout aButtonPanelLayout = new FlowLayout();

    BorderLayout aPanelLayout = new BorderLayout();

    JRadioButton aRB = new JRadioButton();

    JPanel bPanel = new JPanel();

    JButton bCopyButton = new JButton();

    JButton bPasteButton = new JButton();

    JButton bCutButton = new JButton();

    //    JPanel bButtonPanel = new JPanel();
    Box bLabelPanel = Box.createVerticalBox();

    Box bButtonPanel = Box.createVerticalBox();

    FlowLayout bButtonPanelLayout = new FlowLayout();

    BorderLayout bPanelLayout = new BorderLayout();

    JRadioButton bRB = new JRadioButton();

    JScrollPane aScrollPane = new JScrollPane();

    JTextArea aTextArea = new JTextArea();

    JScrollPane bScrollPane = new JScrollPane();

    JTextArea bTextArea = new JTextArea();

    ButtonGroup editMode = new ButtonGroup();

    protected JTSTestBuilderFrame tbFrame;

    public WKTPanel(JTSTestBuilderFrame tbFrame) {
        this.tbFrame = tbFrame;
        try {
            uiInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        initFileDrop(aTextArea, 0);
        initFileDrop(bTextArea, 1);
    }

    public void setModel(TestBuilderModel tbModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void uiInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setText(Geometry g, int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryTextA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryTextB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryText(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeometryTextClean(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void aTextArea_keyTyped(KeyEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void bTextArea_keyTyped(KeyEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void loadButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void aCopyButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void bCopyButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void copy(ActionEvent e, int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void aPasteButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void bPasteButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void paste(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void aCutButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void bCutButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initFileDrop(Component comp, int index) {
        final int geomIndex = index;
        new FileDrop(comp, new FileDrop.Listener() {

            public void filesDropped(java.io.File[] files) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    Border focusBorder = BorderFactory.createMatteBorder(0, 2, 0, 0, Color.green);

    //Border otherBorder = BorderFactory.createEmptyBorder();
    Border otherBorder = BorderFactory.createMatteBorder(0, 2, 0, 0, Color.white);

    private static Color focusBackgroundColor = AppColors.BACKGROUND_FOCUS;

    private static Color otherBackgroundColor = AppColors.BACKGROUND;

    private void setFocusGeometry(int index) {
        JTSTestBuilder.controller().setFocusGeometry(index);
        JTextArea focusTA = index == 0 ? aTextArea : bTextArea;
        JTextArea otherTA = index == 0 ? bTextArea : aTextArea;
        //focusTA.setBorder(focusBorder);
        //otherTA.setBorder(otherBorder);
        focusTA.setBackground(focusBackgroundColor);
        otherTA.setBackground(otherBackgroundColor);
        repaint();
    }
}
