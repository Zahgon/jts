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
package org.locationtech.jtstest.testbuilder.controller;

import java.awt.Color;
import javax.swing.JFileChooser;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.LinearComponentExtracter;
import org.locationtech.jtstest.clean.CleanDuplicatePoints;
import org.locationtech.jtstest.testbuilder.AppConstants;
import org.locationtech.jtstest.testbuilder.AppStrings;
import org.locationtech.jtstest.testbuilder.GeometryEditPanel;
import org.locationtech.jtstest.testbuilder.JTSTestBuilder;
import org.locationtech.jtstest.testbuilder.JTSTestBuilderFrame;
import org.locationtech.jtstest.testbuilder.JTSTestBuilderToolBar;
import org.locationtech.jtstest.testbuilder.SpatialFunctionPanel;
import org.locationtech.jtstest.testbuilder.TestBuilderDialogs;
import org.locationtech.jtstest.testbuilder.model.GeometryEditModel;
import org.locationtech.jtstest.testbuilder.model.LayerList;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.testbuilder.ui.ImageUtil;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.testbuilder.ui.render.ViewStyle;
import org.locationtech.jtstest.testbuilder.ui.tools.DeleteByBoxTool;
import org.locationtech.jtstest.testbuilder.ui.tools.EditVertexTool;
import org.locationtech.jtstest.testbuilder.ui.tools.ExtractComponentTool;
import org.locationtech.jtstest.testbuilder.ui.tools.InfoTool;
import org.locationtech.jtstest.testbuilder.ui.tools.LineStringTool;
import org.locationtech.jtstest.testbuilder.ui.tools.MoveTool;
import org.locationtech.jtstest.testbuilder.ui.tools.PanTool;
import org.locationtech.jtstest.testbuilder.ui.tools.PointTool;
import org.locationtech.jtstest.testbuilder.ui.tools.RectangleTool;
import org.locationtech.jtstest.testbuilder.ui.tools.StreamPolygonTool;
import org.locationtech.jtstest.testbuilder.ui.tools.Tool;
import org.locationtech.jtstest.testbuilder.ui.tools.ZoomTool;

public class JTSTestBuilderController {

    private static ResultController resultController = new ResultController();

    /*
  private static boolean autoZoomOnNextChange = false;

  
  public static void requestAutoZoom()
  {
    autoZoomOnNextChange  = true;
  }
  */
    public JTSTestBuilderController() {
    }

    public static ResultController resultController() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TestBuilderModel model() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryEditPanel editPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SpatialFunctionPanel spatialFunctionPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JTSTestBuilderToolBar toolbar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JTSTestBuilderFrame frame() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryEditModel geomEditModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reportException(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void geometryChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void geometryViewChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometryA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometryB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void exchangeGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTestCase(Geometry[] geom, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void extractComponentsToTestCase(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void extractComponentsToTestCase(Geometry aoi, boolean isSegments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyComponentToClipboard(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFocusGeometry(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flash(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inspectGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inspectResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inspectGeometry(String tag, Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inspectGeometryDialogForCurrentCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResult(String opName, Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommandErr(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveImageAsPNG() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveImageToClipboard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateLayerList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //================================
    private void setTool(Tool tool) {
        editPanel().setCurrentTool(tool);
    }

    public void modeDrawRectangle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeDrawPolygon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeDrawLineString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeDrawPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeExtractComponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeDeleteVertex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeEditVertex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeMove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modeZoomIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void modePan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomOneToOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToFullExtent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToInputA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToInputB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void caseMoveTo(int dir, boolean isZoom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void caseCopy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void caseCreateNew() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void caseDelete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //========================================
    public void displayInfo(Coordinate modelPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void displayInfo(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void displayInfo(String s, boolean showTab) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //========================================
    public void setViewStyle(ViewStyle viewStyle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //=============================================
    public void removeDuplicatePoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void changeToLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //=============================================
    public void indicatorShow(Geometry geom, Color lineClr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
