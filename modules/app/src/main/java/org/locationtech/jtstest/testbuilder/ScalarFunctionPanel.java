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
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.util.Stopwatch;
import org.locationtech.jtstest.geomfunction.GeometryFunction;
import org.locationtech.jtstest.geomfunction.GeometryFunctionRegistry;
import org.locationtech.jtstest.testbuilder.controller.JTSTestBuilderController;
import org.locationtech.jtstest.testbuilder.event.GeometryFunctionEvent;
import org.locationtech.jtstest.testbuilder.event.GeometryFunctionListener;
import org.locationtech.jtstest.testbuilder.event.SpatialFunctionPanelEvent;
import org.locationtech.jtstest.testbuilder.event.SpatialFunctionPanelListener;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;

/**
 * @version 1.7
 */
public class ScalarFunctionPanel extends JPanel implements FunctionPanel {

    private static final String[] PARAM_DEFAULT = { "10" };

    JPanel panelRB = new JPanel();

    GeometryFunctionTreePanel funcListPanel = new GeometryFunctionTreePanel();

    GridLayout gridLayout1 = new GridLayout();

    GridLayout gridLayout2 = new GridLayout();

    BorderLayout borderLayout1 = new BorderLayout();

    BorderLayout borderLayout2 = new BorderLayout();

    JPanel panelParam = new JPanel();

    JPanel panelExec = new JPanel();

    JPanel panelExecParam = new JPanel();

    FlowLayout flowLayout = new FlowLayout();

    FlowLayout flowLayout1 = new FlowLayout();

    JButton execButton = new JButton();

    private transient Vector spatialFunctionPanelListeners;

    private JLabel lblDistance = new JLabel();

    private JTextField txtDistance = new JTextField();

    private JComponent[] paramComp = { txtDistance };

    private JLabel[] paramLabel = { lblDistance };

    private GeometryFunction currentFunc = null;

    private Stopwatch timer;

    public ScalarFunctionPanel() {
        try {
            jbInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void execButton_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void execFunction(GeometryFunction func, boolean createNew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void functionChanged(GeometryFunction func) {
        currentFunc = func;
        SpatialFunctionPanel.updateParameters(func, paramComp, paramLabel);
        execButton.setToolTipText(GeometryFunctionRegistry.functionDescriptionHTML(func));
    }

    public Object getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object[] OLDgetFunctionParams() {
        // TODO: this is somewhat cheesy
        Class[] paramTypes = currentFunc.getParameterTypes();
        if (paramTypes.length == 1 && paramTypes[0] == Geometry.class)
            return new Object[] { JTSTestBuilder.controller().getGeometryB() };
        if (paramTypes.length == 1 && (paramTypes[0] == Double.class || paramTypes[0] == double.class))
            return new Object[] { SwingUtil.getDouble(txtDistance, null) };
        if (paramTypes.length == 2 && paramTypes[0] == Geometry.class && (paramTypes[1] == Double.class || paramTypes[1] == double.class))
            return new Object[] { JTSTestBuilder.controller().getGeometryB(), SwingUtil.getDouble(txtDistance, null) };
        if (paramTypes.length >= 2)
            return new Object[] { SwingUtil.getDouble(txtDistance, null) };
        return null;
    }

    public Object[] getFunctionParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object getParamValue(int index) {
        if (currentFunc.isBinary() && index == 0)
            return JTSTestBuilder.controller().getGeometryB();
        int attrIndex = index - SpatialFunctionPanel.attributeParamOffset(currentFunc);
        switch(attrIndex) {
            case 0:
                return SpatialFunctionPanel.valOrDefault(SwingUtil.value(txtDistance), PARAM_DEFAULT[0]);
        }
        return null;
    }

    public String getOpName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFunction getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stopwatch getTimer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
