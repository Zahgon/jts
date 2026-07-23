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
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Iterator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.border.Border;
import javax.swing.event.ListSelectionListener;
import org.locationtech.jtstest.geomfunction.GeometryFunction;
import org.locationtech.jtstest.util.StringUtil;

/**
 * @version 1.7
 */
public class GeometryFunctionListPanel extends JPanel {

    BorderLayout borderLayout1 = new BorderLayout();

    private DefaultListModel listModel = new DefaultListModel();

    JScrollPane jScrollPane1 = new JScrollPane();

    JList list = new JList(listModel) {

        public String getToolTipText(MouseEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    BorderLayout borderLayout2 = new BorderLayout();

    Border border1;

    private class GeometryFunctionCellRenderer extends JLabel implements ListCellRenderer {

        Border spaceBorder = BorderFactory.createEmptyBorder(0, 4, 1, 0);

        private final ImageIcon binaryIcon = new ImageIcon(this.getClass().getResource("BinaryGeomFunction.png"));

        private final ImageIcon unaryIcon = new ImageIcon(this.getClass().getResource("UnaryGeomFunction.png"));

        public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
        /*
    public String getToolTipText(MouseEvent e)
    {
    	return getText();
    }
    */
    }

    public GeometryFunctionListPanel() {
        try {
            jbInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        list.setCellRenderer(new GeometryFunctionCellRenderer());
    }

    private void jbInit() throws Exception {
        setSize(200, 250);
        border1 = BorderFactory.createEmptyBorder(4, 4, 4, 4);
        setLayout(borderLayout2);
        setBorder(border1);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(jScrollPane1, BorderLayout.CENTER);
        jScrollPane1.getViewport().add(list, null);
    }

    /*
  private void registerListSelectionListener() {
    list.getSelectionModel().addListSelectionListener(
        new ListSelectionListener() {

          public void valueChanged(ListSelectionEvent e) {
            if (list.getSelectedValue() == null)
              return;
          }
        });
  }
*/
    public void registerListSelectionListener(ListSelectionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerMouseListener(MouseListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFunction getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void populate(List funcs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
