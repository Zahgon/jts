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

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.text.NumberFormat;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.util.AffineTransformation;
import org.locationtech.jtstest.testbuilder.model.DisplayParameters;
import org.locationtech.jtstest.testbuilder.model.GeometryEditModel;
import org.locationtech.jtstest.testbuilder.model.GeometryStretcherView;
import org.locationtech.jtstest.testbuilder.model.Layer;
import org.locationtech.jtstest.testbuilder.model.LayerList;
import org.locationtech.jtstest.testbuilder.model.StaticGeometryContainer;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.testbuilder.ui.ColorUtil;
import org.locationtech.jtstest.testbuilder.ui.GeometryLocationsWriter;
import org.locationtech.jtstest.testbuilder.ui.Viewport;
import org.locationtech.jtstest.testbuilder.ui.render.DrawingGrid;
import org.locationtech.jtstest.testbuilder.ui.render.GeometryPainter;
import org.locationtech.jtstest.testbuilder.ui.render.GridElement;
import org.locationtech.jtstest.testbuilder.ui.render.LayerRenderer;
import org.locationtech.jtstest.testbuilder.ui.render.LegendElement;
import org.locationtech.jtstest.testbuilder.ui.render.RenderManager;
import org.locationtech.jtstest.testbuilder.ui.render.Renderer;
import org.locationtech.jtstest.testbuilder.ui.render.TitleElement;
import org.locationtech.jtstest.testbuilder.ui.render.ViewStyle;
import org.locationtech.jtstest.testbuilder.ui.style.AWTUtil;
import org.locationtech.jtstest.testbuilder.ui.tools.Tool;

/**
 * Panel which displays rendered geometries.
 *
 * Zoom methods take arguments in model space.
 *
 * @version 1.7
 */
public class GeometryEditPanel extends JPanel {

    private TestBuilderModel tbModel;

    private DrawingGrid grid = new DrawingGrid();

    private GridElement gridElement;

    private LegendElement legendElement;

    private TitleElement titleElement;

    boolean stateAddingPoints = false;

    Coordinate markPoint;

    Point2D lastPt = new Point2D.Double();

    //PolygonTool.getInstance();
    private Tool currentTool = null;

    private Viewport viewport = new Viewport(this);

    private RenderManager renderMgr;

    //private OperationMonitorManager opMonitor;
    //----------------------------------------
    BorderLayout borderLayout1 = new BorderLayout();

    GeometryPopupMenu menu = new GeometryPopupMenu();

    private ViewStyle viewStyle;

    public GeometryEditPanel() {
        viewStyle = new ViewStyle();
        gridElement = new GridElement(viewport, grid);
        legendElement = new LegendElement(viewport);
        titleElement = new TitleElement(viewport);
        try {
            initUI();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        renderMgr = new RenderManager(this);
        //opMonitor = new OperationMonitorManager(this, viewport);
    }

    void initUI() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class PopupClickListener extends MouseAdapter {

        public void mousePressed(MouseEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void mouseReleased(MouseEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void doPopUp(MouseEvent e) {
            menu.show(e.getComponent(), e.getX(), e.getY());
        }
    }

    public void setModel(TestBuilderModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestBuilderModel getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryEditModel getGeomModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ViewStyle getViewStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setViewStyle(ViewStyle viewStyle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getBackgroundColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Viewport getViewport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forceRepaint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LayerList getLayerList() {
        return tbModel.getLayers();
    }

    public void setShowingGrid(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShowingInput(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShowingGeometryA(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShowingGeometryB(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShowingResult(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHighlightPoint(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAddingPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateGeom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getToolTipText(MouseEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getToleranceInModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInfo(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void paintComponent(Graphics g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void drawBorder(Graphics2D g, Color clr) {
        Stroke strokeBox = new // Width of stroke
        BasicStroke(// Width of stroke
        1, // End cap style
        BasicStroke.CAP_BUTT, // Join style
        BasicStroke.JOIN_MITER, // Miter limit
        10, // Dash pattern
        null, // Dash phase
        0);
        g.setStroke(strokeBox);
        g.setPaint(clr);
        int height = (int) viewport.getHeightInView();
        int width = (int) viewport.getWidthInView();
        g.drawRect(0, 0, width - 1, height - 1);
    }

    private static int VERTEX_SIZE = AppConstants.VERTEX_SIZE + 1;

    private static double VERTEX_SIZE_OVER_2 = VERTEX_SIZE / 2;

    private static int INNER_SIZE = VERTEX_SIZE - 2;

    private static double INNER_SIZE_OVER_2 = INNER_SIZE / 2;

    private void drawHighlightedVertices(Graphics2D g, List coords, Color clr) {
        Rectangle2D rect = new Rectangle2D.Double();
        for (int i = 0; i < coords.size(); i++) {
            Coordinate pt = (Coordinate) coords.get(i);
            Point2D p = viewport.toView(pt);
            rect.setFrame(p.getX() - VERTEX_SIZE_OVER_2, p.getY() - VERTEX_SIZE_OVER_2, VERTEX_SIZE, VERTEX_SIZE);
            g.setColor(clr);
            g.fill(rect);
            Rectangle2D rectInner = new Rectangle2D.Double(p.getX() - INNER_SIZE_OVER_2, p.getY() - INNER_SIZE_OVER_2, INNER_SIZE, INNER_SIZE);
            g.setColor(AppConstants.VERTEX_HIGHLIGHT_CLR);
            g.fill(rectInner);
        }
    }

    private void drawHighlightedVertex(Graphics2D g, Coordinate pt, Color clr) {
        Rectangle2D rect = new Rectangle2D.Double();
        Point2D p = viewport.toView(pt);
        rect.setFrame(p.getX() - VERTEX_SIZE_OVER_2, p.getY() - VERTEX_SIZE_OVER_2, VERTEX_SIZE, VERTEX_SIZE);
        g.setColor(clr);
        g.fill(rect);
        Rectangle2D rectInner = new Rectangle2D.Double(p.getX() - INNER_SIZE_OVER_2, p.getY() - INNER_SIZE_OVER_2, INNER_SIZE, INNER_SIZE);
        g.setColor(AppConstants.VERTEX_HIGHLIGHT_CLR);
        g.fill(rectInner);
    }

    private static double VERTEX_SHADOW_SIZE_OVER_2 = AppConstants.VERTEX_SHADOW_SIZE / 2;

    private void drawVertexShadow(Graphics2D g, Coordinate pt, Color clr) {
        Ellipse2D rect = new Ellipse2D.Double();
        Point2D p = viewport.toView(pt);
        rect.setFrame(p.getX() - VERTEX_SHADOW_SIZE_OVER_2, p.getY() - VERTEX_SHADOW_SIZE_OVER_2, AppConstants.VERTEX_SHADOW_SIZE, AppConstants.VERTEX_SHADOW_SIZE);
        g.setColor(clr);
        g.fill(rect);
    }

    private void drawMark(Graphics2D g) {
        if (markPoint == null)
            return;
        String markLabel = markPoint.x + ",  " + markPoint.y;
        int strWidth = g.getFontMetrics().stringWidth(markLabel);
        double markSize = AppConstants.HIGHLIGHT_SIZE;
        Point2D highlightPointView = viewport.toView(markPoint);
        double markX = highlightPointView.getX();
        double markY = highlightPointView.getY();
        Ellipse2D.Double shape = new Ellipse2D.Double(markX - markSize / 2, markY - markSize / 2, markSize, markSize);
        AWTUtil.setStroke(g, 4);
        g.setColor(AppConstants.HIGHLIGHT_CLR);
        g.draw(shape);
        // draw label box
        Envelope viewEnv = viewport.getViewEnv();
        int bottomOffset = 10;
        int boxHgt = 20;
        int boxPadX = 20;
        int boxWidth = strWidth + 2 * boxPadX;
        int arrowWidth = 10;
        int arrowOffset = 2;
        int labelOffsetY = 5;
        int bottom = (int) viewEnv.getMaxY() - bottomOffset;
        int centreX = (int) (viewEnv.getMinX() + viewEnv.getMaxX()) / 2;
        int boxMinX = centreX - boxWidth / 2;
        int boxMaxX = centreX + boxWidth / 2;
        int boxMinY = bottom - boxHgt;
        int boxMaxY = bottom;
        int[] xpts = new int[] { boxMinX, centreX - arrowWidth / 2, (int) markX, centreX + arrowWidth / 2, boxMaxX, boxMaxX, boxMinX };
        int[] ypts = new int[] { boxMinY, boxMinY, (int) (markY + arrowOffset), boxMinY, boxMinY, boxMaxY, boxMaxY };
        Polygon poly = new Polygon(xpts, ypts, xpts.length);
        g.setColor(AppConstants.HIGHLIGHT_FILL_CLR);
        g.fill(poly);
        AWTUtil.setStroke(g, 1);
        g.setColor(ColorUtil.opaque(AppConstants.HIGHLIGHT_CLR));
        g.draw(poly);
        // draw mark point label
        g.setColor(Color.BLACK);
        g.drawString(markLabel, centreX - strWidth / 2, boxMaxY - labelOffsetY);
    }

    /**
     * Draws a mask surround to indicate that geometry is being visually altered
     * @param g
     */
    private void drawRevealMask(Graphics2D g) {
        double viewWidth = viewport.getWidthInView();
        double viewHeight = viewport.getHeightInView();
        float minExtent = (float) Math.min(viewWidth, viewHeight);
        float maskWidth = (float) (minExtent * AppConstants.MASK_WIDTH_FRAC / 2);
        Area mask = new Area(new Rectangle2D.Float((float) 0, (float) 0, (float) viewWidth, (float) viewHeight));
        Area maskHole = new Area(new Rectangle2D.Float((float) maskWidth, (float) maskWidth, ((float) viewWidth) - 2 * maskWidth, ((float) viewHeight) - 2 * maskWidth));
        mask.subtract(maskHole);
        g.setColor(AppConstants.MASK_CLR);
        g.fill(mask);
    }

    public void draw(Geometry geom, Color lineClr, Color fillClr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flash(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double viewSize(Geometry geom) {
        Envelope env = geom.getEnvelopeInternal();
        return viewport.toView(env.getDiameter());
    }

    private Geometry flashPointGeom(Geometry g) {
        double ptRadius = viewport.toModel(4);
        return g.buffer(ptRadius);
    }

    public Point2D snapToGrid(Point2D modelPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void this_componentResized(ComponentEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentTool(Tool newTool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToGeometry(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToFullExtent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoom(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoom(Point2D zoomBox1, Point2D zoomBox2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoom(Envelope zoomEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoom(Point2D zoomPt, double zoomFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomPan(double dx, double dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String cursorLocationString(Point2D pView) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Renderer getRenderer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class GeometryEditPanelRenderer implements Renderer {

        private static final double LAYER_SHIFT_GUTTER_FACTOR = 0.3;

        private GeometryStretcherView stretchView = null;

        private Renderer currentRenderer = null;

        private boolean isRevealingTopology = false;

        private boolean isRenderingStretchVertices = false;

        private double layerShiftX;

        public GeometryEditPanelRenderer() {
            if (DisplayParameters.isRevealingTopology()) {
                stretchView = new GeometryStretcherView(getGeomModel());
                stretchView.setStretchSize(viewport.toModel(DisplayParameters.getTopologyStretchSize()));
                stretchView.setNearnessTolerance(viewport.toModel(GeometryStretcherView.NEARNESS_TOL_IN_VIEW));
                stretchView.setEnvelope(viewport.getModelEnv());
                isRevealingTopology = DisplayParameters.isRevealingTopology();
                isRenderingStretchVertices = stretchView.isViewPerformant();
            }
        }

        public void render(Graphics2D g2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private double computeLayerShift(LayerList lyrList) {
            Envelope envBase = computeLayersEnv(lyrList, false);
            Envelope envShifted = computeLayersEnv(lyrList, true);
            if (envShifted.isNull())
                return 0;
            double offsetX = envBase.getMaxX() - envShifted.getMinX();
            return (1 + LAYER_SHIFT_GUTTER_FACTOR) * offsetX;
        }

        private Envelope computeLayersEnv(LayerList lyrList, boolean isShifted) {
            Envelope env = new Envelope();
            int n = lyrList.size();
            for (int i = 0; i < n; i++) {
                Layer layer = lyrList.getLayer(i);
                if (isShifted == layer.getLayerStyle().isShifted()) {
                    env.expandToInclude(layer.getEnvelope());
                }
            }
            return env;
        }

        private void renderLayersCore(LayerList layerList, Graphics2D g) {
            int n = layerList.size();
            for (int i = 0; i < n; i++) {
                Layer layer = layerList.getLayer(i);
                currentRenderer = createRendererCore(layer, i);
                currentRenderer.render(g);
            }
            currentRenderer = null;
        }

        private void renderLayersTheme(LayerList layerList, Graphics2D g) {
            int n = layerList.size();
            for (int i = n - 1; i >= 0; i--) {
                Layer layer = layerList.getLayer(i);
                currentRenderer = createRenderer(layer);
                currentRenderer.render(g);
            }
            currentRenderer = null;
        }

        private Renderer createRendererCore(Layer layer, int i) {
            if (isRevealingTopology && isRenderingStretchVertices && stretchView != null && i < 2) {
                //System.out.println("rendering stretch verts");
                return new LayerRenderer(layer, new StaticGeometryContainer(stretchView.getStretchedGeometry(i)), viewport);
            }
            return createRenderer(layer);
        }

        private Geometry offsetGeometry(Geometry geom, double offsetX) {
            if (geom == null)
                return null;
            AffineTransformation trans = AffineTransformation.translationInstance(offsetX, 0);
            return trans.transform(geom);
        }

        private Renderer createRenderer(Layer layer) {
            if (layerShiftX > 0 && layer.getLayerStyle().isShifted()) {
                return new LayerRenderer(layer, new StaticGeometryContainer(offsetGeometry(layer.getGeometry(), layerShiftX)), viewport);
            }
            return new LayerRenderer(layer, viewport);
        }

        public void renderMagnifiedVertices(Graphics2D g) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void renderMagnifiedVertexShadows(Graphics2D g) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void renderMagnifiedVertexMask(Graphics2D g) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void renderRevealTopoWarning(Graphics2D g) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public synchronized void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
