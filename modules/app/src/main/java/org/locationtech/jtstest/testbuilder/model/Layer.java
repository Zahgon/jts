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

import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.testbuilder.geom.GeometryUtil;
import org.locationtech.jtstest.testbuilder.ui.style.BasicStyle;
import org.locationtech.jtstest.testbuilder.ui.style.LayerStyle;

public class Layer {

    private String name = "";

    private GeometryContainer geomCont;

    private boolean isEnabled = true;

    private LayerStyle layerStyle;

    private BasicStyle initStyle = null;

    public Layer(String name) {
        this.name = name;
    }

    public Layer(String name, GeometryContainer source, BasicStyle style) {
        this.name = name;
        setSource(source);
        setGeometryStyle(style);
    }

    public Layer(Layer layer) {
        this.name = layer.name + "Copy";
        this.layerStyle = layer.layerStyle.copy();
        this.isEnabled = layer.isEnabled;
        this.geomCont = new StaticGeometryContainer(layer.getGeometry());
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNameSummary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnabled(boolean isEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSource(GeometryContainer geomCont) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryContainer getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LayerStyle getLayerStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BasicStyle getGeometryStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeometryStyle(BasicStyle style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeometry(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
