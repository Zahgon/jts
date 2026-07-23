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
package org.locationtech.jtstest.testbuilder.model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTReader;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.math.MathUtil;
import org.locationtech.jts.util.Assert;
import org.locationtech.jtstest.test.TestCaseList;
import org.locationtech.jtstest.test.Testable;
import org.locationtech.jtstest.testbuilder.AppColors;
import org.locationtech.jtstest.testbuilder.AppConstants;
import org.locationtech.jtstest.testbuilder.AppStrings;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.testbuilder.ui.style.BasicStyle;
import org.locationtech.jtstest.testrunner.TestReader;
import org.locationtech.jtstest.testrunner.TestRun;
import org.locationtech.jtstest.util.ExceptionFormatter;
import org.locationtech.jtstest.util.StringUtil;
import org.locationtech.jtstest.util.io.IOUtil;
import org.locationtech.jtstest.util.io.MultiFormatReader;

public class TestBuilderModel {

    private PrecisionModel precisionModel = new PrecisionModel();

    private GeometryFactory geometryFactory = null;

    private GeometryEditModel geomEditModel;

    private LayerList layerList = LayerList.createFixed();

    private LayerList layerListTop = new LayerList();

    private LayerList layerListBase = new LayerList();

    private WKTWriter writer = new WKTWriter();

    private Object currResult = null;

    private String opName = "";

    public TestBuilderModel() {
        geomEditModel = new GeometryEditModel();
        initLayers();
        caseList.init();
    }

    public GeometryEditModel getGeometryEditModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrecisionModel getPrecisionModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrecisionModel(PrecisionModel precisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFactory getGeometryFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResultDisplayString(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LayerList getLayers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LayerList getLayersAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LayerList getLayersTop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LayerList getLayersBase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Layer> getLayersLegend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addLegendLayers(LayerList layerList, List<Layer> layers) {
        for (int i = 0; i < layerList.size(); i++) {
            if (layerList.getLayer(i).hasGeometry() && layerList.getLayer(i).isEnabled())
                layers.add(layerList.getLayer(i));
        }
    }

    public Layer getLayerIndicators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Layer createIndicatorLayer() {
        Layer ind = new Layer(AppStrings.LYR_INDICATORS, new ListGeometryContainer(), new BasicStyle(AppConstants.INDICATOR_LINE_CLR, AppConstants.INDICATOR_FILL_CLR));
        ind.getLayerStyle().setVertices(false);
        return ind;
    }

    public void addIndicator(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasLayer(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Layer findLayer(String name) {
        Layer lyr = layerListTop.find(name);
        if (lyr != null)
            return lyr;
        lyr = layerListBase.find(name);
        if (lyr != null)
            return lyr;
        return layerList.find(name);
    }

    private void initLayers() {
        GeometryContainer geomCont0 = new IndexedGeometryContainer(geomEditModel, 0);
        GeometryContainer geomCont1 = new IndexedGeometryContainer(geomEditModel, 1);
        layerList.getLayer(LayerList.LYR_A).setSource(geomCont0);
        layerList.getLayer(LayerList.LYR_B).setSource(geomCont1);
        if (geomEditModel != null)
            layerList.getLayer(LayerList.LYR_RESULT).setSource(new ResultGeometryContainer(geomEditModel));
        Layer lyrA = layerList.getLayer(LayerList.LYR_A);
        lyrA.setGeometryStyle(new BasicStyle(AppColors.GEOM_A_LINE_CLR, AppColors.GEOM_A_FILL_CLR));
        Layer lyrB = layerList.getLayer(LayerList.LYR_B);
        lyrB.setGeometryStyle(new BasicStyle(AppColors.GEOM_B_LINE_CLR, AppColors.GEOM_B_FILL_CLR));
        Layer lyrR = layerList.getLayer(LayerList.LYR_RESULT);
        lyrR.setGeometryStyle(new BasicStyle(AppColors.GEOM_RESULT_LINE_CLR, AppColors.GEOM_RESULT_FILL_CLR));
    }

    public void pasteGeometry(int geomIndex) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry readGeometryFromClipboard() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry readGeometryText(String geomStr, GeometryFactory geomFact) throws Exception {
        Geometry g = null;
        if (geomStr.length() > 0) {
            try {
                MultiFormatReader reader = new MultiFormatReader(geomFact);
                g = reader.read(geomStr);
            } catch (ParseException ex) {
                String msg = "Unable to parse data: '" + ExceptionFormatter.condense(geomStr) + "'";
                throw new IllegalArgumentException(msg);
            }
        }
        return g;
    }

    public void loadMultipleGeometriesFromFile(int geomIndex, String filename) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadGeometryText(String wktA, String wktB) throws ParseException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //=============================================================
    private CaseList caseList = new CaseList(new CaseList.CaseFactory() {

        public TestCaseEdit create() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    });

    public CaseList cases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCaseEdit getCurrentCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCurrentCaseIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCasesSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getCases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCaseList getTestCaseList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCase(Geometry[] geoms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCase(Geometry[] geoms, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //=================================================================
    public void openXmlFilesAndDirectories(File[] files) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void loadTestCaseList(TestCaseList tcl, PrecisionModel precisionModel) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadEditList(TestCaseList tcl) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TestCaseList createTestCaseList(File[] filesAndDirectories) {
        TestCaseList testCaseList = new TestCaseList();
        for (int i = 0; i < filesAndDirectories.length; i++) {
            File fileOrDirectory = filesAndDirectories[i];
            if (fileOrDirectory.isFile()) {
                testCaseList.add(createTestCaseList(fileOrDirectory));
            } else if (fileOrDirectory.isDirectory()) {
                testCaseList.add(createTestCaseListFromDirectory(fileOrDirectory));
            }
        }
        return testCaseList;
    }

    private TestCaseList createTestCaseListFromDirectory(File directory) {
        Assert.isTrue(directory.isDirectory());
        TestCaseList testCaseList = new TestCaseList();
        List files = Arrays.asList(directory.listFiles());
        for (Iterator i = files.iterator(); i.hasNext(); ) {
            File file = (File) i.next();
            testCaseList.add(createTestCaseList(file));
        }
        return testCaseList;
    }

    private TestCaseList createTestCaseList(File xmlTestFile) {
        TestReader testReader = new TestReader();
        TestRun testRun = testReader.createTestRun(xmlTestFile, 1);
        parseErrors = testReader.getParsingProblems();
        TestCaseList tcl = new TestCaseList();
        if (hasParseErrors()) {
            return tcl;
        }
        for (Iterator i = testRun.getTestCases().iterator(); i.hasNext(); ) {
            org.locationtech.jtstest.testrunner.TestCase testCase = (org.locationtech.jtstest.testrunner.TestCase) i.next();
            tcl.add(new TestRunnerTestCaseAdapter(testCase));
        }
        return tcl;
    }

    private List parseErrors = null;

    public List getParsingProblems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasParseErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResult(Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOpName(String opName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOpName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyResult(boolean isFormatted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ArrayList wktABeforePMChange = new ArrayList();

    private ArrayList wktBBeforePMChange = new ArrayList();

    public void changePrecisionModel(PrecisionModel precisionModel) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void saveWKTBeforePMChange() {
        wktABeforePMChange.clear();
        wktBBeforePMChange.clear();
        for (Iterator i = getCases().iterator(); i.hasNext(); ) {
            Testable testable = (Testable) i.next();
            Geometry a = testable.getGeometry(0);
            Geometry b = testable.getGeometry(1);
            wktABeforePMChange.add(a != null ? a.toText() : null);
            wktBBeforePMChange.add(b != null ? b.toText() : null);
        }
    }

    private void loadWKTAfterPMChange() throws ParseException {
        WKTReader reader = new WKTReader(new GeometryFactory(getPrecisionModel(), 0));
        for (int i = 0; i < getCases().size(); i++) {
            Testable testable = (Testable) getCases().get(i);
            String wktA = (String) wktABeforePMChange.get(i);
            String wktB = (String) wktBBeforePMChange.get(i);
            testable.setGeometry(0, wktA != null ? reader.read(wktA) : null);
            testable.setGeometry(1, wktB != null ? reader.read(wktB) : null);
        }
    }

    /**
     * Encapsulates test case cursor logic.
     * @author Martin Davis
     */
    public static class CaseList {

        public static interface CaseFactory {

            TestCaseEdit create();
        }

        private TestCaseList tcList = new TestCaseList();

        private int tcIndex = -1;

        private CaseFactory caseFactory;

        public CaseList(CaseFactory caseFactory) {
            this.caseFactory = caseFactory;
        }

        public void init() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void init(TestCaseList tcl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List getCases() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCurrent(TestCaseEdit testCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TestCaseEdit getCurrentCase() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Testable getCurrentTestable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getCurrentTestIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCurrentTestIndex(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TestCaseList getTestList() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void prevCase() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void nextCase() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void copyCase() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void createNew() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void addCase(TestCaseEdit testcase) {
            if (tcIndex < 0) {
                tcList.add(testcase);
            } else {
                tcList.add(testcase, tcIndex + 1);
            }
            tcIndex++;
        }

        public void deleteCase() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public Layer layerCopy(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void layerDelete(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void layerUp(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void layerDown(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLayerFixed(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
