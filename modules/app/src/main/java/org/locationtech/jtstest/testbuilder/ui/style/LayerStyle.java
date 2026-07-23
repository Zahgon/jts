/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jtstest.testbuilder.ui.style;

import java.awt.Color;
import java.awt.Graphics2D;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.linearref.LengthIndexedLine;
import org.locationtech.jts.operation.buffer.BufferParameters;
import org.locationtech.jts.operation.buffer.OffsetCurveBuilder;
import org.locationtech.jtstest.testbuilder.ui.ColorUtil;
import org.locationtech.jtstest.testbuilder.ui.Viewport;

public class LayerStyle implements Style {

    public static final int INIT_OFFSET_SIZE = 5;

    private BasicStyle geomStyle;

    private StyleList decoratorStyle;

    private VertexStyle vertexStyle;

    private DataLabelStyle labelStyle;

    private int fillType = Palette.TYPE_BASIC;

    private StyleGroup orientStyle;

    private PolygonStructureStyle structureStyle;

    private ArrowSegmentStyle segArrowStyle;

    private ArrowLineEndStyle lineArrowStyle;

    private CircleLineEndStyle lineCircleStyle;

    private VertexLabelStyle vertexLabelStyle;

    private boolean isOffsetLine;

    private int offsetSize = INIT_OFFSET_SIZE;

    private CircleLineEndStyle startPointStyle;

    private CircleLineEndStyle endPointStyle;

    private StyleGroup endPointsStyle;

    private SegmentIndexStyle segIndexStyle;

    private boolean isShift;

    //private TintBandStyle tintBandStyle;
    public LayerStyle(BasicStyle geomStyle) {
        this.geomStyle = geomStyle;
        initDecorators(geomStyle);
    }

    public LayerStyle(BasicStyle geomStyle, StyleList decoratorStyle) {
        this.geomStyle = geomStyle;
        this.decoratorStyle = decoratorStyle;
    }

    public LayerStyle(LayerStyle layerStyle) {
        this.geomStyle = layerStyle.geomStyle.copy();
        initDecorators(geomStyle);
        update(layerStyle);
        isOffsetLine = layerStyle.isOffsetLine;
        offsetSize = layerStyle.offsetSize;
    }

    public LayerStyle copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BasicStyle getGeomStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StyleList getDecoratorStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initDecorators(BasicStyle style) {
        vertexStyle = new VertexStyle(style.getLineColor());
        vertexLabelStyle = new VertexLabelStyle(style.getLineColor());
        labelStyle = new DataLabelStyle(ColorUtil.opaque(style.getLineColor().darker()));
        segArrowStyle = new ArrowSegmentStyle(ColorUtil.lighter(style.getLineColor(), 0.8));
        lineArrowStyle = new ArrowLineEndStyle(ColorUtil.lighter(style.getLineColor(), 0.5), false, true);
        lineCircleStyle = new CircleLineEndStyle(ColorUtil.lighter(style.getLineColor(), 0.5), 6, 8, true, true);
        orientStyle = new StyleGroup(segArrowStyle, lineArrowStyle, lineCircleStyle);
        double endPtSize = 2 * vertexStyle.getSize();
        startPointStyle = new CircleLineEndStyle(style.getLineColor(), endPtSize, true, true);
        endPointStyle = new CircleLineEndStyle(style.getLineColor(), endPtSize, false, true);
        endPointsStyle = new StyleGroup(startPointStyle, endPointStyle);
        structureStyle = new PolygonStructureStyle(ColorUtil.opaque(style.getLineColor()));
        segIndexStyle = new SegmentIndexStyle(ColorUtil.opaque(style.getLineColor().darker()));
        //tintBandStyle = new TintBandStyle();
        // order is important here
        StyleList styleList = new StyleList();
        //styleList.add(tintBandStyle);
        styleList.add(vertexLabelStyle);
        styleList.add(vertexStyle);
        styleList.add(endPointsStyle);
        styleList.add(orientStyle);
        styleList.add(structureStyle);
        styleList.add(segIndexStyle);
        styleList.add(labelStyle);
        styleList.setEnabled(endPointsStyle, false);
        styleList.setEnabled(labelStyle, false);
        styleList.setEnabled(orientStyle, false);
        styleList.setEnabled(structureStyle, false);
        styleList.setEnabled(segIndexStyle, false);
        styleList.setEnabled(vertexLabelStyle, false);
        decoratorStyle = styleList;
    }

    private void update(LayerStyle layerStyle) {
        setStructure(layerStyle.isStructure());
        setSegIndex(layerStyle.isSegIndex());
        setOrientations(layerStyle.isOrientations());
        setLabel(layerStyle.isLabel());
        setLabelSize(layerStyle.getLabelSize());
        setVertices(layerStyle.isVertices());
        setVertexSize(layerStyle.getVertexSize());
        setVertexColor(layerStyle.getVertexColor());
        setVertexLabels(layerStyle.isVertexLabels());
        setVertexSymbol(layerStyle.getVertexSymbol());
        setEndpoints(layerStyle.isEndpoints());
    }

    public int getFillType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFillType(int fillType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getVertexSymbol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVertexSymbol(int sym) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColor(Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVertices(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndpoints(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEndpoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getVertexSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVertexSize(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getVertexColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVertexColor(Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVertexLabels(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVertexLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabel(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLabelSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabelSize(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Color getLabelColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabelColor(Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void paint(Geometry geom, Viewport viewport, Graphics2D g) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry transform(Geometry geom, Viewport viewport) {
        Geometry transformGeom = geom;
        if (isOffsetLine && geom instanceof LineString) {
            double offsetDistance = viewport.toModel(offsetSize);
            transformGeom = offsetLine(geom, offsetDistance);
            if (transformGeom != null) {
                transformGeom.setUserData(geom.getUserData());
            }
        }
        return transformGeom;
    }

    public void setOffset(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffsetSize(int offsetSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOffsetSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrientations(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOrientations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStructure(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStructure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSegIndex(boolean show) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSegIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShift(boolean isShift) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isShifted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry offsetLine(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Geometry trimLine(Geometry line, double distance) {
        double len = line.getLength();
        if (len < 2 * distance)
            return line;
        LengthIndexedLine indLine = new LengthIndexedLine(line);
        return indLine.extractLine(distance, len - distance);
    }
}
