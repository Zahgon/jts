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
package org.locationtech.jtstest.testbuilder.ui.style;

import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jtstest.testbuilder.geom.SegmentClipper;
import org.locationtech.jtstest.testbuilder.ui.Viewport;

public abstract class SegmentStyle extends LineStringStyle {

    public SegmentStyle() {
        super();
    }

    protected void paintLineString(LineString lineString, int lineType, Viewport viewport, Graphics2D graphics) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void paint(int index, Coordinate p0, Coordinate p1, int lineType, Viewport viewport, Graphics2D g) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param p0 the origin of the line segment, in view space
     * @param p1 the termination of the line segment, in view space
     * @param viewport
     * @param graphics
     * @throws Exception
     */
    protected abstract void paint(int index, Point2D p0, Point2D p1, int lineType, Viewport viewport, Graphics2D graphics) throws Exception;
}
