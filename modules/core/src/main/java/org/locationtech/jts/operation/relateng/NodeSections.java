/*
 * Copyright (c) 2024 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.relateng;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;

class NodeSections {

    private Coordinate nodePt;

    private List<NodeSection> sections = new ArrayList<NodeSection>();

    public NodeSections(Coordinate pt) {
        this.nodePt = pt;
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNodeSection(NodeSection e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasInteractionAB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getPolygonal(boolean isA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelateNode createNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sorts the sections so that:
     * <ul>
     * <li>lines are before areas
     * <li>edges from the same polygon are contiguous
     * </ul>
     */
    private void prepareSections() {
        sections.sort(null);
        //TODO: remove duplicate sections
    }

    private static boolean hasMultiplePolygonSections(List<NodeSection> sections, int i) {
        //-- if last section can only be one
        if (i >= sections.size() - 1)
            return false;
        //-- check if there are at least two sections for same polygon
        NodeSection ns = sections.get(i);
        NodeSection nsNext = sections.get(i + 1);
        return ns.isSamePolygon(nsNext);
    }

    private static List<NodeSection> collectPolygonSections(List<NodeSection> sections, int i) {
        List<NodeSection> polySections = new ArrayList<NodeSection>();
        //-- note ids are only unique to a geometry
        NodeSection polySection = sections.get(i);
        while (i < sections.size() && polySection.isSamePolygon(sections.get(i))) {
            polySections.add(sections.get(i));
            i++;
        }
        return polySections;
    }
}
