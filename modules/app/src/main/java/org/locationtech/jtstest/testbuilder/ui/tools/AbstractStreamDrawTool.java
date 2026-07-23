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
package org.locationtech.jtstest.testbuilder.ui.tools;

import java.awt.event.InputEvent;
import java.awt.event.MouseEvent;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jtstest.testbuilder.AppCursors;
import org.locationtech.jtstest.testbuilder.model.GeometryType;

/**
 * @version 1.7
 */
public abstract class AbstractStreamDrawTool extends LineBandTool {

    protected AbstractStreamDrawTool() {
        super(AppCursors.DRAW_GEOM);
    }

    protected abstract int getGeometryType();

    protected void mouseLocationChanged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mouseClicked(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void bandFinished() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setType() {
        if (panel().getModel() == null)
            return;
        panel().getGeomModel().setGeometryType(getGeometryType());
    }

    private void setBandType() {
        int geomType = getGeometryType();
        setCloseRing(geomType == GeometryType.POLYGON);
    }
}
