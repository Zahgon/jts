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

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JRadioButtonMenuItem;

public class JTSTestBuilderMenuBar {

    JMenuBar jMenuBar1 = new JMenuBar();

    JMenu jMenuFile = new JMenu();

    JMenu jMenuHelp = new JMenu();

    JMenuItem jMenuAbout = new JMenuItem();

    JMenu jMenuView = new JMenu();

    JMenuItem jMenuFileExit = new JMenuItem();

    JMenu jMenuEdit = new JMenu();

    //JMenu jMenuTools = new JMenu();
    //JMenu jMenuOptions = new JMenu();
    JMenuItem menuViewText = new JMenuItem();

    JMenuItem menuViewGeometry = new JMenuItem();

    JMenuItem menuLoadXmlTestFile = new JMenuItem();

    JMenuItem saveAsXmlMenuItem = new JMenuItem();

    JMenuItem saveAsHtmlMenuItem = new JMenuItem();

    JMenuItem saveAsPNGMenuItem = new JMenuItem();

    JMenuItem saveToClipboardMenuItem = new JMenuItem();

    JMenuItem deleteAllTestCasesMenuItem = new JMenuItem();

    JMenuItem menuLoadXmlTestFolder = new JMenuItem();

    JMenuItem precisionModelMenuItem = new JMenuItem();

    JMenuItem removeDuplicatePoints = new JMenuItem();

    JMenuItem changeToLines = new JMenuItem();

    JTSTestBuilderFrame tbFrame;

    public JTSTestBuilderMenuBar(JTSTestBuilderFrame tbFrame) {
        this.tbFrame = tbFrame;
    }

    public JMenuBar getMenuBar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JMenuItem menuItemCheck(String name, boolean init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JMenuItem menuItemCheck(String name, boolean init, ActionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JMenuItem menuItemRadio(String name, boolean init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JMenuItem menuItemRadio(String name, boolean init, ActionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JMenuItem createMenuItemSelectable(JMenuItem item, String name, boolean init, ActionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
