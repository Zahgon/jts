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
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import org.locationtech.jtstest.testbuilder.controller.CommandController;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;

/**
 * @version 1.7
 */
public class CommandPanel extends JPanel {

    private JTextArea txtCmd;

    private JTextArea txtOutput;

    private List<String> commandLog = new ArrayList<String>();

    private int historyIndex = 1;

    protected String commandSave;

    private boolean isCommandSavedOnUpdate;

    private JLabel lblCommand;

    private JCheckBox cbSupplyStdin;

    private JRadioButton rbWKT;

    private JRadioButton rbWKB;

    public CommandPanel() {
        try {
            jbInit();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void insertCmdText(String text) {
        int pos = txtCmd.getCaretPosition();
        Document doc = txtCmd.getDocument();
        try {
            doc.insertString(pos, text, null);
        } catch (BadLocationException e) {
            // TODO - ok to ignore this exception?
            e.printStackTrace();
        }
        // help user by switching focus to inserted text
        boolean gotFocus = txtCmd.requestFocusInWindow();
    }

    private void update() {
        lblCommand.setText(getCommandName());
    }

    public String getCommandName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void doRun() {
        txtOutput.setText("");
        txtOutput.setBackground(AppColors.BACKGROUND);
        txtOutput.repaint();
        String cmd = txtCmd.getText();
        boolean isSupplyStdin = cbSupplyStdin.isSelected();
        boolean isStdInWKT = rbWKT.isSelected();
        // do not save on every run, only on success
        //log(cmd);
        CommandController.execCommand(getCommandName(), cmd, isSupplyStdin, isStdInWKT);
    }

    private String getPaste() {
        Object obj = SwingUtil.getFromClipboard();
        if (obj instanceof String) {
            return (String) obj;
        }
        return "";
    }

    public void setError(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutput(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getCommandText() {
        return txtCmd.getText();
    }

    private void setCommandText(String cmd) {
        isCommandSavedOnUpdate = true;
        commandSave = cmd;
        txtCmd.setText(cmd);
    }

    private void setCommandTextNoSave(String cmd) {
        isCommandSavedOnUpdate = false;
        txtCmd.setText(cmd);
    }

    public void saveCommand(String cmd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
