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
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;

/**
 * @version 1.7
 */
public class InfoPanel extends JPanel {

    TestBuilderModel tbModel = null;

    JScrollPane jScrollPane1 = new JScrollPane();

    JTextArea txtInfo = new JTextArea();

    BorderLayout tabPanelLayout = new BorderLayout();

    StringBuffer text = new StringBuffer();

    public InfoPanel() {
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

    public void OLDsetInfo(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final String LOG_SEP = "-------------------------------------------------";

    public void setInfo(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInfo(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
