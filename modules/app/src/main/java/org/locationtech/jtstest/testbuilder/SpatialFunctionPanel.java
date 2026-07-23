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
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import org.locationtech.jts.operation.buffer.BufferParameters;
import org.locationtech.jts.util.Stopwatch;
import org.locationtech.jtstest.geomfunction.BaseGeometryFunction;
import org.locationtech.jtstest.geomfunction.GeometryFunction;
import org.locationtech.jtstest.geomfunction.GeometryFunctionRegistry;
import org.locationtech.jtstest.geomfunction.RepeaterGeometryFunction;
import org.locationtech.jtstest.geomfunction.SpreaderGeometryFunction;
import org.locationtech.jtstest.testbuilder.controller.JTSTestBuilderController;
import org.locationtech.jtstest.testbuilder.event.GeometryFunctionEvent;
import org.locationtech.jtstest.testbuilder.event.GeometryFunctionListener;
import org.locationtech.jtstest.testbuilder.event.SpatialFunctionPanelEvent;
import org.locationtech.jtstest.testbuilder.event.SpatialFunctionPanelListener;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.util.ClassUtil;

/**
 * @version 1.7
 */
public class SpatialFunctionPanel extends JPanel implements FunctionPanel {

    private static final EmptyBorder LABEL_BORDER = new EmptyBorder(3, 5, 3, 5);

    private static final String[] PARAM_DEFAULT = { "10", "0", "0", "0", "0" };

    private static String[] capStyleItems = new String[] { "Round", "Flat", "Square" };

    private static Object[] capStyleValues = new Object[] { BufferParameters.CAP_ROUND, BufferParameters.CAP_FLAT, BufferParameters.CAP_SQUARE };

    private static String[] joinStyleItems = new String[] { "Round", "Mitre", "Bevel" };

    private static Object[] joinStyleValues = new Object[] { BufferParameters.JOIN_ROUND, BufferParameters.JOIN_MITRE, BufferParameters.JOIN_BEVEL };

    //  GeometryFunctionListPanel geomFuncPanel = new GeometryFunctionListPanel();
    GeometryFunctionTreePanel geomFuncPanel = new GeometryFunctionTreePanel();

    GridLayout gridLayout1 = new GridLayout();

    GridLayout gridLayout2 = new GridLayout();

    BorderLayout borderLayout1 = new BorderLayout();

    BorderLayout borderLayout2 = new BorderLayout();

    JPanel panelFunction = new JPanel();

    JPanel panelParam = new JPanel();

    JPanel panelExec = new JPanel();

    JPanel panelExecMeta = new JPanel();

    JPanel panelExecParam = new JPanel();

    private JButton execButton = new JButton();

    private JButton execToNewButton = new JButton();

    private final ImageIcon clearIcon = new ImageIcon(this.getClass().getResource("clear.gif"));

    private final ImageIcon expandDownIcon = new ImageIcon(this.getClass().getResource("Expand-Down.png"));

    private transient Vector spatialFunctionPanelListeners;

    private JCheckBox cbExecEachA = new JCheckBox();

    private JCheckBox cbExecEachB = new JCheckBox();

    private JCheckBox cbExecRepeat = new JCheckBox();

    private final JTextField txtRepeatCount = new JTextField();

    private JButton btnClearResult = new JButton();

    private JButton btnExecEach;

    private JCheckBox cbExecAuto = new JCheckBox();

    private JLabel lblFunctionName = new JLabel();

    private JLabel lblFunction = new JLabel();

    private JLabel lblDistance = new JLabel();

    private JTextField txtDistance = new JTextField();

    private JLabel lblQuadSegs = new JLabel();

    private JTextField txtQuadrantSegs = new JTextField();

    private JLabel lblCapStyle = new JLabel();

    private JComboBox cbCapStyle = new JComboBox();

    private JLabel lblJoinStyle = new JLabel();

    private JComboBox cbJoinStyle = new JComboBox();

    private JLabel lblMitreLimit = new JLabel();

    private JTextField txtMitreLimit = new JTextField();

    private JComponent[] paramComp = { txtDistance, txtQuadrantSegs, cbCapStyle, cbJoinStyle, txtMitreLimit };

    private JLabel[] paramLabel = { lblDistance, lblQuadSegs, lblCapStyle, lblJoinStyle, lblMitreLimit };

    private GeometryFunction currentFunc = null;

    private Stopwatch timer;

    private Map<GeometryFunction, String> funcParamMap = new HashMap<GeometryFunction, String>();

    public SpatialFunctionPanel() {
        try {
            uiInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void uiInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void initLabels(JLabel[] paramLabel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void enableExecuteControl(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clearResultButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    GeometryFunction getMetaFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isMetaFunctionEnabled() {
        return panelExecMeta.isVisible();
    }

    private boolean isFunctionRepeated() {
        return cbExecRepeat.isSelected();
    }

    private boolean isFunctionEach() {
        return cbExecEachA.isSelected() || cbExecEachB.isSelected();
    }

    private boolean isEachA() {
        return cbExecEachA.isSelected();
    }

    private boolean isEachB() {
        return cbExecEachB.isSelected();
    }

    void clearExtended() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setCurrentFunction(GeometryFunction func) {
        currentFunc = func;
        // fire execution event even if null, to set UI appropriately
        fireFunctionExecuted(new SpatialFunctionPanelEvent(this));
    }

    public void execFunction(boolean createNew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void execFunction(GeometryFunction func, boolean createNew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void functionChanged(GeometryFunction func) {
        saveParameter(currentFunc);
        currentFunc = func;
        lblFunctionName.setText(func.getName());
        lblFunctionName.setToolTipText(GeometryFunctionRegistry.functionDescriptionHTML(func));
        updateParameters(func, paramComp, paramLabel);
        recallParameter(func);
        execButton.setEnabled(true);
        execToNewButton.setEnabled(true);
        cbExecAuto.setSelected(false);
    }

    private void recallParameter(GeometryFunction func) {
        if (!funcParamMap.containsKey(func))
            return;
        String val = funcParamMap.get(func);
        txtDistance.setText(val);
    }

    private void saveParameter(GeometryFunction func) {
        String val = SwingUtil.value(txtDistance);
        funcParamMap.put(func, val);
    }

    static void updateParameters(GeometryFunction func, JComponent[] paramComp, JLabel[] paramLabel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void hideAllParams(JComponent[] paramComp, JLabel[] paramLabel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void setToolTipText(JComponent control, GeometryFunction func, int i) {
        String txt = null;
        if (func.getParameterTypes().length > i) {
            txt = "Enter a " + func.getParameterTypes()[i].getSimpleName();
        }
        control.setToolTipText(txt);
    }

    private static int numNonGeomParams(GeometryFunction func) {
        int count = 0;
        Class[] paramTypes = func.getParameterTypes();
        for (int i = 0; i < paramTypes.length; i++) {
            if (!ClassUtil.isGeometry(paramTypes[i]))
                count++;
        }
        return count;
    }

    public static int attributeParamOffset(GeometryFunction func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getFunctionParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object getParamValue(int index) {
        if (currentFunc.isBinary() && index == 0)
            return JTSTestBuilder.controller().getGeometryB();
        int attrIndex = index - attributeParamOffset(currentFunc);
        switch(attrIndex) {
            case 0:
                return valOrDefault(SwingUtil.value(txtDistance), PARAM_DEFAULT[0]);
            case 1:
                return valOrDefault(SwingUtil.value(txtQuadrantSegs), PARAM_DEFAULT[1]);
            case 2:
                return SwingUtil.value(cbCapStyle, capStyleValues);
            case 3:
                return SwingUtil.value(cbJoinStyle, joinStyleValues);
            case 4:
                return valOrDefault(SwingUtil.value(txtMitreLimit), PARAM_DEFAULT[4]);
        }
        return null;
    }

    public static String valOrDefault(String s, String defaultVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFunctionSelected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoExecute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFunction getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //=================================================
    // Events
    //=================================================
    public synchronized void removeSpatialFunctionPanelListener(SpatialFunctionPanelListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addSpatialFunctionPanelListener(SpatialFunctionPanelListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireFunctionExecuted(SpatialFunctionPanelEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
