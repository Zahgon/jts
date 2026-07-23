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

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.util.Assert;
import org.locationtech.jtstest.testbuilder.io.XMLTestWriter;
import org.locationtech.jtstest.testbuilder.model.DisplayParameters;
import org.locationtech.jtstest.testbuilder.model.GeometryEvent;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.testbuilder.model.TestCaseEdit;
import org.locationtech.jtstest.testbuilder.ui.SwingUtil;
import org.locationtech.jtstest.testbuilder.ui.dnd.FileDrop;
import org.locationtech.jtstest.testbuilder.ui.tools.RectangleTool;
import org.locationtech.jtstest.util.StringUtil;

/**
 * The main frame for the JTS Test Builder.
 *
 * @version 1.7
 */
public class JTSTestBuilderFrame extends JFrame {

    private static JTSTestBuilderFrame singleton = null;

    static boolean isShowingIndicators = true;

    static boolean isSavingIndicators = false;

    TestBuilderModel tbModel;

    private JTSTestBuilderMenuBar tbMenuBar = new JTSTestBuilderMenuBar(this);

    private JTSTestBuilderToolBar tbToolBar = new JTSTestBuilderToolBar(this);

    //---------------------------------------------
    JPanel contentPane;

    BorderLayout contentLayout = new BorderLayout();

    Border border4;

    JSplitPane jSplitPane1 = new JSplitPane();

    JPanel panelTop = new JPanel();

    BorderLayout borderLayout2 = new BorderLayout();

    TestCasePanel testCasePanel = new TestCasePanel();

    JPanel panelBottom = new JPanel();

    JTabbedPane inputTabbedPane = new JTabbedPane();

    BorderLayout borderLayout3 = new BorderLayout();

    JPanel testPanel = new JPanel();

    WKTPanel wktPanel = new WKTPanel(this);

    CommandPanel commandPanel = new CommandPanel();

    InspectorPanel inspectPanel = new InspectorPanel();

    TestListPanel testListPanel = new TestListPanel(this);

    LayerListPanel layerListPanel = new LayerListPanel();

    GridBagLayout gridBagLayout2 = new GridBagLayout();

    GridLayout gridLayout1 = new GridLayout();

    ResultWKTPanel resultWKTPanel = new ResultWKTPanel();

    ResultValuePanel resultValuePanel = new ResultValuePanel();

    StatsPanel statsPanel = new StatsPanel();

    InfoPanel logPanel = new InfoPanel();

    private JFileChooser fileChooser = new JFileChooser();

    private JFileChooser pngFileChooser;

    private JFileChooser fileAndDirectoryChooser = new JFileChooser();

    private JFileChooser directoryChooser = new JFileChooser();

    /**
     *  Construct the frame
     */
    public JTSTestBuilderFrame() {
        try {
            Assert.isTrue(singleton == null);
            singleton = this;
            enableEvents(AWTEvent.WINDOW_EVENT_MASK);
            setIconImage(AppIcons.APP.getImage());
            jbInit();
            testCasePanel.cbRevealTopo.addActionListener(new java.awt.event.ActionListener() {

                public void actionPerformed(ActionEvent e) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
            //testCasePanel.editCtlPanel.stretchDist
            testCasePanel.spStretchDist.addChangeListener(new javax.swing.event.ChangeListener() {

                public void stateChanged(javax.swing.event.ChangeEvent e) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
            showGeomsTab();
            initFileDrop(testCasePanel);
            testCasePanel.getGeometryEditPanel().setCurrentTool(RectangleTool.getInstance());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initFileDrop(Component comp) {
        new FileDrop(comp, new FileDrop.Listener() {

            public void filesDropped(java.io.File[] files) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private void initFileChoosers() {
        if (pngFileChooser == null) {
            pngFileChooser = new JFileChooser();
            pngFileChooser.addChoosableFileFilter(SwingUtil.PNG_FILE_FILTER);
            pngFileChooser.setDialogTitle("Save PNG");
            pngFileChooser.setSelectedFile(new File("geoms.png"));
        }
    }

    public static JTSTestBuilderFrame instance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isShowingIndicators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSavingIndicators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryEditPanel getGeometryEditPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SpatialFunctionPanel getSpatialFunctionPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestBuilderModel getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setModel(TestBuilderModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reportException(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCursorWait() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCursorNormal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentTestCase(TestCaseEdit testCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCasePanel getTestCasePanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResultWKTPanel getResultWKTPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResultValuePanel getResultValuePanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InfoPanel getLogPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandPanel getCommandPanel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void actionExit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void showTab(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void showGeomsTab() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void showResultWKTTab() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void showResultValueTab() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void showInfoTab() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void openXmlFilesAndDirectories(File[] files) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void processWindowEvent(WindowEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void model_geometryChanged(GeometryEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TestCaseEdit currentCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateTestCases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyResultToTest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inspectResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inspectGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inspectGeometry(String tag, Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void inspectGeometry(Geometry geometry, int geomIndex, String tag, boolean isEditable) {
        inspectPanel.setGeometry(tag, geometry, geomIndex, isEditable);
        showTab(AppStrings.TAB_LABEL_INSPECT);
    }

    void menuLoadXmlTestFile_actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRunXml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void actionDeleteAllTestCases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void actionLoadXmlTestFolder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void displayRevealTopo() {
        DisplayParameters.setRevealingTopology(testCasePanel.cbRevealTopo.isSelected());
        DisplayParameters.setTopologyStretchSize(testCasePanel.getStretchSize());
        JTSTestBuilder.controller().geometryViewChanged();
    }

    /**
     *  Component initialization
     */
    private void jbInit() throws Exception {
        this.setSize(new Dimension(800, 800));
        this.setTitle("JTS TestBuilder");
        this.setJMenuBar(tbMenuBar.getMenuBar());
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setMultiSelectionEnabled(false);
        fileAndDirectoryChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        fileAndDirectoryChooser.setMultiSelectionEnabled(true);
        directoryChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        directoryChooser.setMultiSelectionEnabled(false);
        //Center the window
        //Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        //---------------------------------------------------
        wktPanel.setMinimumSize(new Dimension(111, 0));
        wktPanel.setPreferredSize(new Dimension(600, 100));
        testPanel.setLayout(gridBagLayout2);
        gridLayout1.setRows(4);
        gridLayout1.setColumns(1);
        panelTop.setLayout(borderLayout2);
        panelTop.setMinimumSize(new Dimension(431, 0));
        panelTop.add(testCasePanel, BorderLayout.CENTER);
        panelBottom.setLayout(borderLayout3);
        panelBottom.setMinimumSize(new Dimension(431, 0));
        panelBottom.add(tbToolBar.getToolBar(), BorderLayout.NORTH);
        panelBottom.add(inputTabbedPane, BorderLayout.CENTER);
        //---- Input tabs
        inputTabbedPane.setTabPlacement(JTabbedPane.LEFT);
        inputTabbedPane.add(testListPanel, AppStrings.TAB_LABEL_CASES);
        inputTabbedPane.add(layerListPanel, AppStrings.TAB_LABEL_LAYERS);
        inputTabbedPane.add(wktPanel, AppStrings.TAB_LABEL_INPUT);
        inputTabbedPane.add(resultWKTPanel, AppStrings.TAB_LABEL_RESULT);
        inputTabbedPane.add(resultValuePanel, AppStrings.TAB_LABEL_VALUE);
        inputTabbedPane.add(inspectPanel, AppStrings.TAB_LABEL_INSPECT);
        inputTabbedPane.add(statsPanel, AppStrings.TAB_LABEL_STATS);
        inputTabbedPane.add(logPanel, AppStrings.TAB_LABEL_LOG);
        inputTabbedPane.add(commandPanel, AppStrings.TAB_LABEL_COMMAND);
        inputTabbedPane.setSelectedIndex(1);
        inputTabbedPane.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        //--- main frame
        jSplitPane1.setOrientation(JSplitPane.VERTICAL_SPLIT);
        jSplitPane1.setPreferredSize(new Dimension(601, 690));
        jSplitPane1.setBorder(new EmptyBorder(2, 2, 2, 2));
        jSplitPane1.setResizeWeight(1);
        jSplitPane1.setDividerLocation(500);
        jSplitPane1.add(panelTop, JSplitPane.TOP);
        jSplitPane1.add(panelBottom, JSplitPane.BOTTOM);
        contentPane = (JPanel) this.getContentPane();
        contentPane.setLayout(contentLayout);
        contentPane.setPreferredSize(new Dimension(601, 690));
        contentPane.add(jSplitPane1, BorderLayout.CENTER);
    }

    public JTSTestBuilderToolBar getToolbar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateStatsPanelIfVisible() {
        int index = inputTabbedPane.getSelectedIndex();
        if (index < 0)
            return;
        if (inputTabbedPane.getComponent(index) == statsPanel) {
            statsPanel.refresh();
        }
    }

    public void geometryChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateWktPanel() {
        Geometry g0 = tbModel.getGeometryEditModel().getGeometry(0);
        wktPanel.setText(g0, 0);
        Geometry g1 = tbModel.getGeometryEditModel().getGeometry(1);
        wktPanel.setText(g1, 1);
    }

    void updatePrecisionModelDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateTestCaseView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateLayerList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void refreshLayerList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void reportProblemsParsingXmlTestFile(List parsingProblems) {
        if (parsingProblems.isEmpty()) {
            return;
        }
        for (Iterator i = parsingProblems.iterator(); i.hasNext(); ) {
            String problem = (String) i.next();
            System.out.println(problem);
        }
        JOptionPane.showMessageDialog(this, StringUtil.wrap(parsingProblems.size() + " problems occurred parsing the XML test file." + " The first problem was: " + parsingProblems.get(0), 80), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private Coordinate pickOffset(Geometry a, Geometry b) {
        if (a != null && !a.isEmpty()) {
            return a.getCoordinates()[0];
        }
        if (b != null && !b.isEmpty()) {
            return b.getCoordinates()[0];
        }
        return null;
    }
}
