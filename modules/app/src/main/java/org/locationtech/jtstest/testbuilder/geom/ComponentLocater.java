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
package org.locationtech.jtstest.testbuilder.geom;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;

/**
 * Locates the components of a Geometry
 * which lie in a target area.
 *
 * @author Martin Davis
 * @see FacetLocater
 */
public class ComponentLocater {

    public static List<GeometryLocation> getComponents(Geometry parentGeom, Coordinate queryPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry parentGeom;

    private List<GeometryLocation> components = new ArrayList();

    private Geometry aoi;

    public ComponentLocater(Geometry parentGeom) {
        this.parentGeom = parentGeom;
    }

    public List<GeometryLocation> getComponents(Coordinate queryPt, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GeometryLocation> getComponents(Geometry aoi) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry createAOI(Coordinate queryPt, double tolerance) {
        Envelope env = new Envelope(queryPt);
        env.expandBy(2 * tolerance);
        return parentGeom.getFactory().toGeometry(env);
    }

    private void findComponents(Stack path, Geometry geom, List components) {
        if (geom instanceof GeometryCollection) {
            for (int i = 0; i < geom.getNumGeometries(); i++) {
                Geometry subGeom = geom.getGeometryN(i);
                path.push(i);
                findComponents(path, subGeom, components);
                path.pop();
            }
            return;
        }
        // TODO: make this robust - do not use Geometry.intersects()
        // atomic component - check for match
        if (aoi.intersects(geom))
            components.add(new GeometryLocation(parentGeom, geom, FacetLocater.toIntArray(path)));
    }
}
