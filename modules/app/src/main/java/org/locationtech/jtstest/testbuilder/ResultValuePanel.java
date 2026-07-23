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
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.util.ExceptionFormatter;

/**
 * @version 1.7
 */
public class ResultValuePanel extends JPanel {

    TestBuilderModel tbModel = null;

    Object currResult = null;

    JPanel labelPanel = new JPanel();

    JLabel resultLabel = new JLabel();

    BorderLayout labelPanelLayout = new BorderLayout();

    JScrollPane jScrollPane1 = new JScrollPane();

    JTextArea txtResult = new JTextArea();

    BorderLayout tabPanelLayout = new BorderLayout();

    public ResultValuePanel() {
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

    public void setResult(String opName, String execTime, Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setString(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setError(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
