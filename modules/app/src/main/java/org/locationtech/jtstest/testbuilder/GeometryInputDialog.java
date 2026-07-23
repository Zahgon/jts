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
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.Border;
import javax.swing.text.JTextComponent;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.io.WKTReader;

/**
 * Title:
 * Description:
 * Copyright:    Copyright (c) 2001
 * Company:
 * @author
 * @version 1.7
 */
public class GeometryInputDialog extends JDialog {

    Geometry[] geom = new Geometry[2];

    boolean parseError;

    //=================================================
    JPanel panel1 = new JPanel();

    JLabel jLabel1 = new JLabel();

    JPanel jPanel1 = new JPanel();

    GridBagLayout gridBagLayout2 = new GridBagLayout();

    BorderLayout borderLayout1 = new BorderLayout();

    JPanel jPanel2 = new JPanel();

    JButton btnLoad = new JButton();

    JButton btnCancel = new JButton();

    JLabel jLabel2 = new JLabel();

    JLabel lblError = new JLabel();

    JTextArea txtError = new JTextArea();

    Border border1;

    JScrollPane jScrollPane1 = new JScrollPane();

    JTextArea txtA = new JTextArea();

    JScrollPane jScrollPane2 = new JScrollPane();

    JTextArea txtB = new JTextArea();

    public GeometryInputDialog(Frame frame, String title, boolean modal) {
        super(frame, title, modal);
        try {
            jbInit();
            pack();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public GeometryInputDialog() {
        this(null, "", false);
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void btnCancel_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void btnLoad_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Geometry parseGeometry(JTextComponent txt, Color clr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Geometry getGeometry(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
