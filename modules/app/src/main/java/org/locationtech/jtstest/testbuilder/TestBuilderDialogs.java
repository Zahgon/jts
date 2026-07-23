/*
 * Copyright (c) 2021 Martin Davis, and others.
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

import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.util.Assert;
import org.locationtech.jtstest.testbuilder.io.HtmlSvgTestWriter;
import org.locationtech.jtstest.testbuilder.io.HtmlWriter;
import org.locationtech.jtstest.testbuilder.io.JavaTestWriter;
import org.locationtech.jtstest.testbuilder.io.XMLTestWriter;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.testrunner.GuiUtil;
import org.locationtech.jtstest.util.FileUtil;

public class TestBuilderDialogs {

    private static JFileChooser directoryChooser = new JFileChooser();

    private static JFileChooser fileChooser = new JFileChooser();

    public static void saveAsXML(JTSTestBuilderFrame tbFrame, TestBuilderModel tbModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JFileChooser htmlFileChooser = null;

    private static String chooseSVGFile(JTSTestBuilderFrame tbFrame) {
        if (htmlFileChooser == null) {
            htmlFileChooser = new JFileChooser();
            htmlFileChooser.addChoosableFileFilter(SwingUtil.HTML_FILE_FILTER);
            htmlFileChooser.setDialogTitle("Save HTML-SVG Test File");
            htmlFileChooser.setSelectedFile(new File("geoms.html"));
        }
        if (JFileChooser.APPROVE_OPTION != htmlFileChooser.showSaveDialog(tbFrame))
            return null;
        File file = htmlFileChooser.getSelectedFile();
        if (!SwingUtil.confirmOverwrite(tbFrame, file))
            return null;
        return htmlFileChooser.getSelectedFile().getPath();
    }

    public static void saveAsHtmlSVG(JTSTestBuilderFrame tbFrame, TestBuilderModel tbModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void saveAsHtml(JTSTestBuilderFrame tbFrame, TestBuilderModel tbModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void saveAsJava(JTSTestBuilderFrame tbFrame, TestBuilderModel tbModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void precisionModel(JTSTestBuilderFrame tbFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JFileChooser pngFileChooser;

    public static JFileChooser getSavePNGFileChooser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static GeometryInspectorDialog geomInspectorDlg;

    public static void inspectGeometry(JTSTestBuilderFrame tbFrame, int geomIndex, Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static TestCaseTextDialog testCaseTextDlg;

    public static void viewCaseText(JTSTestBuilderFrame tbFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void showAbout(JTSTestBuilderFrame tbFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
