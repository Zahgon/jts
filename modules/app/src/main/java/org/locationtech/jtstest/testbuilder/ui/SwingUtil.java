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
package org.locationtech.jtstest.testbuilder.ui;

import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileFilter;
import javax.swing.text.JTextComponent;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.util.StringUtil;

public class SwingUtil {

    public static FileFilter XML_FILE_FILTER = createFileFilter("JTS Test XML File (*.xml)", ".xml");

    public static FileFilter HTML_FILE_FILTER = createFileFilter("HTML File (*.html)", ".html");

    public static FileFilter JAVA_FILE_FILTER = createFileFilter("Java File (*.java)", ".java");

    public static FileFilter PNG_FILE_FILTER = createFileFilter("PNG File (*.png)", ".png");

    public static FileFilter createFileFilter(final String description, String extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String chooseFilenameWithConfirm(Component comp, JFileChooser fileChooser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean confirmOverwrite(Component comp, File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setEnabledWithBackground(Component comp, boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object coerce(Object val, Class clz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer convertInteger(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double convertDouble(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer getInteger(JTextField txt, Integer defaultVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double getDouble(JTextField txt, Double defaultVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String value(JTextComponent txt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object value(JComboBox cb, Object[] val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyToClipboard(Object o, boolean isFormatted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object getFromClipboard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Transferable getContents(Clipboard clipboard) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reportException(Component c, Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JButton createButton(ImageIcon icon, String tip, ActionListener action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JButton createButton(String title, String tip, ActionListener action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JButton createButton(String title, ImageIcon icon, String tip, ActionListener action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JButton createButton(String title, ImageIcon icon, String tip, ActionListener action, boolean isFocusable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCtlKeyPressed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isShiftKeyPressed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void showTab(JTabbedPane tabPane, String tabName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setAntiAlias(Graphics2D g, boolean isOn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
