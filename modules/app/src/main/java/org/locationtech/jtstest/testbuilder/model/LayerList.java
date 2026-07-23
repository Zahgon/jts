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
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jtstest.testbuilder.AppStrings;
import org.locationtech.jtstest.testbuilder.geom.ComponentLocater;
import org.locationtech.jtstest.testbuilder.geom.GeometryLocation;
import org.locationtech.jtstest.testbuilder.geom.SegmentExtracter;

public class LayerList {

    public static LayerList createFixed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LayerList create(LayerList l1, LayerList l2, LayerList l3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int LYR_A = 0;

    public static final int LYR_B = 1;

    public static final int LYR_RESULT = 2;

    private List<Layer> layers = new ArrayList<Layer>();

    public LayerList() {
    }

    void initFixed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Layer getLayer(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getComponent(Coordinate pt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry[] getComponents(Geometry aoi, boolean isSegments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry extractComponents(Geometry parentGeom, Geometry aoi) {
        ComponentLocater locater = new ComponentLocater(parentGeom);
        List locs = locater.getComponents(aoi);
        List geoms = extractLocationGeometry(locs);
        if (geoms.size() <= 0)
            return null;
        if (geoms.size() == 1)
            return (Geometry) geoms.get(0);
        // if parent was a GC, ensure returning a GC
        if (parentGeom.getGeometryType().equals("GeometryCollection"))
            return parentGeom.getFactory().createGeometryCollection(GeometryFactory.toGeometryArray(geoms));
        // otherwise return MultiGeom
        return parentGeom.getFactory().buildGeometry(geoms);
    }

    private List extractLocationGeometry(List locs) {
        List geoms = new ArrayList();
        for (Iterator i = locs.iterator(); i.hasNext(); ) {
            GeometryLocation loc = (GeometryLocation) i.next();
            geoms.add(loc.getComponent());
        }
        return geoms;
    }

    public Layer add(Layer lyr, boolean atTop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Layer copy(Layer focusLayer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTop(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBottom(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTop(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBottom(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(LayerList lyrList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void moveUp(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void moveDown(Layer lyr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Layer find(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
