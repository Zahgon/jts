/*
 * Copyright (c) 2016 Martin Davis.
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
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import org.locationtech.jtstest.testbuilder.model.Layer;
import org.locationtech.jtstest.testbuilder.ui.ColorUtil;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.testbuilder.ui.style.BasicStyle;
import org.locationtech.jtstest.testbuilder.ui.style.LayerStyle;
import org.locationtech.jtstest.testbuilder.ui.style.Palette;
import org.locationtech.jtstest.testbuilder.ui.style.VertexStyle;

public class LayerStylePanel extends JPanel {

    private Layer layer;

    private JLabel title;

    private JCheckBox cbShift;

    private JPanel stylePanel;

    private int rowIndex;

    private JCheckBox cbDashed;

    private JSpinner spinnerLineWidth;

    private SpinnerNumberModel lineWidthModel;

    private JCheckBox cbFilled;

    private JSlider sliderFillAlpha;

    private JPanel btnFillColor;

    private JPanel btnLineColor;

    private JSlider sliderLineAlpha;

    private JCheckBox cbVertex;

    private JPanel btnVertexColor;

    private JSpinner spinVertexSize;

    private SpinnerNumberModel vertexSizeModel;

    private JCheckBox cbLabel;

    private JPanel btnLabelColor;

    private JSpinner spinLabelSize;

    private SpinnerNumberModel labelSizeModel;

    private JCheckBox cbStroked;

    private JTextField txtName;

    private JCheckBox cbOrient;

    private JCheckBox cbStructure;

    private JCheckBox cbVertexLabel;

    private JCheckBox cbOffset;

    private JSpinner spinOffsetSize;

    private SpinnerNumberModel offsetSizeModel;

    private JCheckBox cbEndpoint;

    private JComboBox comboPalette;

    private JCheckBox cbSegIndex;

    private JComboBox comboVertexSymbol;

    public LayerStylePanel() {
        try {
            uiInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private BasicStyle geomStyle() {
        return layer.getLayerStyle().getGeomStyle();
    }

    public void setLayer(Layer layer, boolean isModifiable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void updateStyleControls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void uiInit() throws Exception {
        setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        setLayout(new BorderLayout());
        //title = new JLabel("Styling");
        //title.setAlignmentX(Component.LEFT_ALIGNMENT);
        //add(title, BorderLayout.NORTH);
        add(stylePanel(), BorderLayout.CENTER);
        JButton btnReset = SwingUtil.createButton(AppIcons.CLEAR, "Reset style to default", new ActionListener() {

            public void actionPerformed(ActionEvent arg0) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new BoxLayout(btnPanel, BoxLayout.Y_AXIS));
        btnPanel.add(btnReset);
        add(btnPanel, BorderLayout.EAST);
    }

    private JPanel stylePanel() {
        JPanel containerPanel = new JPanel();
        containerPanel.setLayout(new BoxLayout(containerPanel, BoxLayout.Y_AXIS));
        stylePanel = new JPanel();
        stylePanel.setLayout(new GridBagLayout());
        stylePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        containerPanel.add(Box.createVerticalGlue());
        containerPanel.add(stylePanel);
        Dimension minSize = new Dimension(5, 100);
        Dimension prefSize = new Dimension(5, 100);
        Dimension maxSize = new Dimension(Short.MAX_VALUE, Short.MAX_VALUE);
        containerPanel.add(new Box.Filler(minSize, prefSize, maxSize));
        //=============================================
        txtName = new JTextField();
        txtName.setMaximumSize(new Dimension(100, 20));
        txtName.setPreferredSize(new Dimension(100, 20));
        txtName.setMinimumSize(new Dimension(100, 20));
        cbShift = new JCheckBox();
        cbShift.setToolTipText(AppStrings.TIP_STYLE_SHIFT);
        cbShift.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbShift.setText("Shift");
        cbShift.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addRow("Name", txtName, cbShift);
        txtName.getDocument().addDocumentListener(new DocumentListener() {

            public void changedUpdate(DocumentEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void removeUpdate(DocumentEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void insertUpdate(DocumentEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void update() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        //=============================================
        cbVertex = new JCheckBox();
        cbVertex.setToolTipText(AppStrings.TIP_STYLE_VERTEX_ENABLE);
        cbVertex.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbVertex.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        btnVertexColor = ColorControl.create(this, "Vertex", AppColors.GEOM_VIEW_BACKGROUND, new ColorControl.ColorListener() {

            public void colorChanged(Color clr) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        vertexSizeModel = new SpinnerNumberModel(4, 0, 100, 1);
        spinVertexSize = new JSpinner(vertexSizeModel);
        spinVertexSize.setMaximumSize(new Dimension(40, 16));
        spinVertexSize.setAlignmentX(Component.LEFT_ALIGNMENT);
        spinVertexSize.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        cbVertexLabel = new JCheckBox();
        cbVertexLabel.setToolTipText(AppStrings.TIP_STYLE_VERTEX_LABEL_ENABLE);
        cbVertexLabel.setText("Label");
        cbVertexLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbVertexLabel.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        comboVertexSymbol = new JComboBox(vertexSymbolNames);
        comboVertexSymbol.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        comboVertexSymbol.setToolTipText(AppStrings.TIP_STYLE_SYMBOL);
        addRow("Vertices", cbVertex, btnVertexColor, spinVertexSize, comboVertexSymbol, cbVertexLabel);
        //=============================================
        cbStroked = new JCheckBox();
        cbStroked.setToolTipText(AppStrings.TIP_STYLE_LINE_ENABLE);
        cbStroked.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbStroked.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        btnLineColor = ColorControl.create(this, "Line", AppColors.GEOM_VIEW_BACKGROUND, new ColorControl.ColorListener() {

            public void colorChanged(Color clr) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        JButton btnVertexSynch = createSynchButton("^", "Synch Vertex Color", new ActionListener() {

            public void actionPerformed(ActionEvent arg0) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        lineWidthModel = new SpinnerNumberModel(1.0, 0, 100, 0.2);
        spinnerLineWidth = new JSpinner(lineWidthModel);
        //widthSpinner.setMinimumSize(new Dimension(50,12));
        //widthSpinner.setPreferredSize(new Dimension(50,12));
        spinnerLineWidth.setMaximumSize(new Dimension(40, 16));
        spinnerLineWidth.setAlignmentX(Component.LEFT_ALIGNMENT);
        spinnerLineWidth.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        sliderLineAlpha = createOpacitySlider(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        cbDashed = new JCheckBox();
        cbDashed.setText("Dashed");
        //cbDashed.setToolTipText(AppStrings.STYLE_VERTEX_ENABLE);
        cbDashed.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbDashed.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        cbOffset = new JCheckBox();
        cbOffset.setText("Offset");
        //cbDashed.setToolTipText(AppStrings.STYLE_VERTEX_ENABLE);
        cbOffset.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbOffset.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        offsetSizeModel = new SpinnerNumberModel(LayerStyle.INIT_OFFSET_SIZE, -100, 100, 1);
        spinOffsetSize = new JSpinner(offsetSizeModel);
        spinOffsetSize.setMaximumSize(new Dimension(40, 16));
        spinOffsetSize.setAlignmentX(Component.LEFT_ALIGNMENT);
        spinOffsetSize.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addRow("Line", cbStroked, btnLineColor, btnVertexSynch, sliderLineAlpha, spinnerLineWidth, cbDashed, cbOffset, spinOffsetSize);
        //=============================================
        cbEndpoint = new JCheckBox();
        cbEndpoint.setText("Endpoints");
        cbEndpoint.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbEndpoint.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        cbOrient = new JCheckBox();
        cbOrient.setText("Orientation");
        cbOrient.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbOrient.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        cbStructure = new JCheckBox();
        cbStructure.setText("Structure");
        cbStructure.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbStructure.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        cbSegIndex = new JCheckBox();
        cbSegIndex.setText("Index");
        cbSegIndex.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbSegIndex.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // Leave on separate line to allow room for dash style
        addRow("", cbEndpoint, cbOrient, cbStructure, cbSegIndex);
        //=============================================
        cbFilled = new JCheckBox();
        cbFilled.setToolTipText(AppStrings.TIP_STYLE_FILL_ENABLE);
        cbFilled.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbFilled.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        sliderFillAlpha = createOpacitySlider(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        btnFillColor = ColorControl.create(this, "Fill", AppColors.GEOM_VIEW_BACKGROUND, new ColorControl.ColorListener() {

            public void colorChanged(Color clr) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        JButton btnLineSynch = createSynchButton("^", "Synch Line Color", new ActionListener() {

            public void actionPerformed(ActionEvent arg0) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addRow("Fill", cbFilled, btnFillColor, btnLineSynch, sliderFillAlpha);
        //=============================================
        comboPalette = new JComboBox(paletteNames);
        comboPalette.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        comboPalette.setToolTipText(AppStrings.TIP_STYLE_PALETTE);
        addRow("Palette", comboPalette);
        //=============================================
        cbLabel = new JCheckBox();
        //cbLabel.setToolTipText(AppStrings.TIP_STYLE_VERTEX_ENABLE);
        cbLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbLabel.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        btnLabelColor = ColorControl.create(this, "Label", AppColors.GEOM_VIEW_BACKGROUND, new ColorControl.ColorListener() {

            public void colorChanged(Color clr) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        labelSizeModel = new SpinnerNumberModel(4, 0, 100, 1);
        spinLabelSize = new JSpinner(labelSizeModel);
        spinLabelSize.setMaximumSize(new Dimension(40, 16));
        spinLabelSize.setAlignmentX(Component.LEFT_ALIGNMENT);
        spinLabelSize.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addRow("Label", cbLabel, btnLabelColor, spinLabelSize);
        //=============================================
        return containerPanel;
    }

    //-----------------------------------------
    static String[] paletteNames = { "Basic", "Varying", "Spectrum", "Spectrum Random" };

    private static int getPaletteType(JComboBox comboPal) {
        String palName = (String) comboPal.getSelectedItem();
        int paletteType = Palette.TYPE_BASIC;
        if (palName.equalsIgnoreCase(paletteNames[1]))
            paletteType = Palette.TYPE_VARY;
        if (palName.equalsIgnoreCase(paletteNames[2]))
            paletteType = Palette.TYPE_SPECTRUM;
        if (palName.equalsIgnoreCase(paletteNames[3]))
            paletteType = Palette.TYPE_SPECTRUM_RANDOM;
        return paletteType;
    }

    private static void setPaletteType(JComboBox comboPal, int paletteType) {
        int index = 0;
        if (paletteType == Palette.TYPE_VARY)
            index = 1;
        if (paletteType == Palette.TYPE_SPECTRUM)
            index = 2;
        if (paletteType == Palette.TYPE_SPECTRUM_RANDOM)
            index = 3;
        comboPal.setSelectedIndex(index);
    }

    //-----------------------------------------
    static String[] vertexSymbolNames = { "Square", "Square Hollow", "Circle", "Circle Hollow" };

    private static int getVertexSymbol(JComboBox combo) {
        String name = (String) combo.getSelectedItem();
        for (int i = 0; i < vertexSymbolNames.length; i++) {
            if (name.equalsIgnoreCase(vertexSymbolNames[i]))
                return i;
        }
        return VertexStyle.SYM_SQUARE_SOLID;
    }

    private static void setVertexSymbol(JComboBox combo, int symbolType) {
        combo.setSelectedIndex(symbolType);
    }

    protected static Color lineColorFromFill(Color clr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JButton createSynchButton(String lbl, String tip, ActionListener actionListener) {
        JButton btn = SwingUtil.createButton(lbl, tip, actionListener);
        btn.setMargin(new Insets(0, 0, 0, 0));
        Dimension dim = new Dimension(16, 20);
        btn.setMinimumSize(dim);
        btn.setPreferredSize(dim);
        btn.setMaximumSize(dim);
        return btn;
    }

    private JSlider createOpacitySlider(ChangeListener changeListener) {
        JSlider slide = new JSlider(JSlider.HORIZONTAL, 0, 255, 150);
        Dimension dim = new Dimension(80, 20);
        slide.setMinimumSize(dim);
        slide.setPreferredSize(dim);
        slide.setMaximumSize(dim);
        slide.addChangeListener(changeListener);
        slide.setMajorTickSpacing(32);
        slide.setPaintTicks(true);
        return slide;
    }

    private void addRow(String title, JComponent comp) {
        JLabel lbl = new JLabel(title);
        stylePanel.add(lbl, gbc(0, rowIndex, GridBagConstraints.EAST, 0.1));
        stylePanel.add(comp, gbc(1, rowIndex, GridBagConstraints.WEST, 1));
        rowIndex++;
    }

    /*
  private void xaddRow(String title, JComponent c1, JComponent c2) {
    addRow(title, c1, c2, null, null);
  }
  private void xaddRow(String title, JComponent c1, JComponent c2, JComponent c3) {
    addRow(title, c1, c2, c3, null, null);
  }
  private void xaddRow(String title, JComponent c1, JComponent c2, JComponent c3, JComponent c4) {
    addRow(title, c1, c2, c3, c4, null);
  }
*/
    private void addRow(String title, JComponent... comp) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        for (JComponent c : comp) {
            panel.add(Box.createRigidArea(new Dimension(2, 0)));
            panel.add(c);
        }
        addRow(title, panel);
    }

    private GridBagConstraints gbc(int x, int y, int align, double weightX) {
        return new GridBagConstraints(x, y, 1, 1, //weights
        weightX, //weights
        1, align, GridBagConstraints.NONE, new Insets(2, 2, 2, 2), 2, 0);
    }
}
