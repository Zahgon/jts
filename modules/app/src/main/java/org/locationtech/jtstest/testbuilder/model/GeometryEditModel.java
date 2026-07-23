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

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.util.Assert;
import org.locationtech.jtstest.testbuilder.JTSTestBuilder;
import org.locationtech.jtstest.testbuilder.geom.AdjacentVertexFinder;
import org.locationtech.jtstest.testbuilder.geom.ComponentLocater;
import org.locationtech.jtstest.testbuilder.geom.GeometryCombiner;
import org.locationtech.jtstest.testbuilder.geom.GeometryLocation;
import org.locationtech.jtstest.testbuilder.geom.GeometryPointLocater;
import org.locationtech.jtstest.testbuilder.geom.GeometryUtil;
import org.locationtech.jtstest.testbuilder.geom.GeometryVertexMover;

/**
 * Holds the current {@link TestCaseEdit}.
 *
 * @author Martin Davis
 */
public class GeometryEditModel {

    private static WKTWriter wktWriter = new WKTWriter();

    private boolean readOnly = true;

    // the index of the currently selected geometry
    private int editGeomIndex = 0;

    // from GeometryType
    private int geomType = GeometryType.POLYGON;

    private TestCaseEdit testCase;

    private transient Vector geometryListeners;

    private UndoBuffer[] undoBuffers = new UndoBuffer[] { new UndoBuffer(), new UndoBuffer() };

    public GeometryEditModel() {
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelopeAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelopeResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getGeomIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEditGeomIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getGeometryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeometryType(int geomType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReadOnly(boolean readOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText(int textType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getText(Geometry geom, int textType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toStringVeryLarge(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //====================================
    public Geometry getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTestCase(TestCaseEdit testCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeometry(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeometry(int i, Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setGeometryInternal(int i, Geometry g) {
        testCase.setGeometry(i, g);
        geomChanged();
    }

    public void exchangeGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void undoSave(int i, Geometry g) {
        UndoBuffer undoBuf = undoBuffers[i];
        /**
         * If for some reason old geom is not saved, save it first
         */
        if (undoBuf.isEmpty()) {
            undoBuf.save(getGeometry(i));
        }
        undoBuf.save(g);
    }

    private void undoClear() {
        undoBuffers[0].clear();
        undoBuffers[1].clear();
    }

    public void undo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addComponent(List coordList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] getRing(List coordList) {
        List closedPts = coordList;
        Coordinate p0 = (Coordinate) coordList.get(0);
        Coordinate pn = (Coordinate) coordList.get(coordList.size() - 1);
        if (!p0.equals2D(pn)) {
            closedPts = new ArrayList(coordList);
            closedPts.add(p0.clone());
        }
        Coordinate[] pts = CoordinateArrays.toCoordinateArray(closedPts);
        return pts;
    }

    public Coordinate[] findAdjacentVertices(Coordinate vertex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryLocation locateNonVertexPoint(Coordinate testPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryLocation locateVertex(Coordinate testPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GeometryLocation> getComponents(Coordinate testPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate locateVertexPt(Coordinate testPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void moveVertex(Coordinate fromLoc, Coordinate toLoc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void geomChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //============================================
    public synchronized void removeGeometryListener(GeometryListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addGeometryListener(GeometryListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fireGeometryChanged(GeometryEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
