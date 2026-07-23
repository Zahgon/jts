/*
 * Copyright (c) 2019 Martin Davis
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

import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class LabelComponentsPanel extends JPanel {

    private double lblWeight = 0.1;

    private Insets cellInsets = new Insets(2, 2, 2, 2);

    private int rowIndex = 0;

    LabelComponentsPanel() {
        setLayout(new GridBagLayout());
        setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    public void setCellInsets(Insets insets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JLabel label(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRowInternal(String title, JComponent comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRow(String title, Object... comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
  public void addRow(String title, JComponent c1, JComponent c2, JComponent c3) {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
    panel.add(c1);
    panel.add(c2);
    panel.add(c3);
    addRow(title, panel);
  }
  */
    private GridBagConstraints gbc(int x, int y, int align, double weightX) {
        // TODO Auto-generated method stub
        return new GridBagConstraints(x, y, 1, 1, //weights
        weightX, //weights
        1, align, GridBagConstraints.NONE, cellInsets, 0, 0);
    }
}
