/*
 * Copyright (c) 2022 Martin Davis.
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

import java.util.HashMap;
import java.util.Map;
import org.locationtech.jts.algorithm.PolygonNodeTopology;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Dimension;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.util.Assert;

class TopologyComputer {

    private static final String MSG_GEOMETRY_DIMENSION_UNEXPECTED = "Unexpected combination of geometry dimensions";

    private TopologyPredicate predicate;

    private RelateGeometry geomA;

    private RelateGeometry geomB;

    private Map<Coordinate, NodeSections> nodeMap = new HashMap<Coordinate, NodeSections>();

    public TopologyComputer(TopologyPredicate predicate, RelateGeometry geomA, RelateGeometry geomB) {
        this.predicate = predicate;
        this.geomA = geomA;
        this.geomB = geomB;
        initExteriorDims();
    }

    /**
     * Determine a priori partial EXTERIOR topology based on dimensions.
     */
    private void initExteriorDims() {
        int dimRealA = geomA.getDimensionReal();
        int dimRealB = geomB.getDimensionReal();
        /**
         * For P/L case, P exterior intersects L interior
         */
        if (dimRealA == Dimension.P && dimRealB == Dimension.L) {
            updateDim(Location.EXTERIOR, Location.INTERIOR, Dimension.L);
        } else if (dimRealA == Dimension.L && dimRealB == Dimension.P) {
            updateDim(Location.INTERIOR, Location.EXTERIOR, Dimension.L);
        } else /**
         * For P/A case, the Area Int and Bdy intersect the Point exterior.
         */
        if (dimRealA == Dimension.P && dimRealB == Dimension.A) {
            updateDim(Location.EXTERIOR, Location.INTERIOR, Dimension.A);
            updateDim(Location.EXTERIOR, Location.BOUNDARY, Dimension.L);
        } else if (dimRealA == Dimension.A && dimRealB == Dimension.P) {
            updateDim(Location.INTERIOR, Location.EXTERIOR, Dimension.A);
            updateDim(Location.BOUNDARY, Location.EXTERIOR, Dimension.L);
        } else if (dimRealA == Dimension.L && dimRealB == Dimension.A) {
            updateDim(Location.EXTERIOR, Location.INTERIOR, Dimension.A);
        } else if (dimRealA == Dimension.A && dimRealB == Dimension.L) {
            updateDim(Location.INTERIOR, Location.EXTERIOR, Dimension.A);
        } else //-- cases where one geom is EMPTY
        if (dimRealA == Dimension.FALSE || dimRealB == Dimension.FALSE) {
            if (dimRealA != Dimension.FALSE) {
                initExteriorEmpty(RelateGeometry.GEOM_A);
            }
            if (dimRealB != Dimension.FALSE) {
                initExteriorEmpty(RelateGeometry.GEOM_B);
            }
        }
    }

    private void initExteriorEmpty(boolean geomNonEmpty) {
        int dimNonEmpty = getDimension(geomNonEmpty);
        switch(dimNonEmpty) {
            case Dimension.P:
                updateDim(geomNonEmpty, Location.INTERIOR, Location.EXTERIOR, Dimension.P);
                break;
            case Dimension.L:
                if (getGeometry(geomNonEmpty).hasBoundary()) {
                    updateDim(geomNonEmpty, Location.BOUNDARY, Location.EXTERIOR, Dimension.P);
                }
                updateDim(geomNonEmpty, Location.INTERIOR, Location.EXTERIOR, Dimension.L);
                break;
            case Dimension.A:
                updateDim(geomNonEmpty, Location.BOUNDARY, Location.EXTERIOR, Dimension.L);
                updateDim(geomNonEmpty, Location.INTERIOR, Location.EXTERIOR, Dimension.A);
                break;
        }
    }

    private RelateGeometry getGeometry(boolean isA) {
        return isA ? geomA : geomB;
    }

    public int getDimension(boolean isA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAreaArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelfNodingRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExteriorCheckRequired(boolean isA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateDim(int locA, int locB, int dimension) {
        //System.out.println(Location.toLocationSymbol(locA) + "/" + Location.toLocationSymbol(locB) + ": " + dimension);
        predicate.updateDimension(locA, locB, dimension);
    }

    private void updateDim(boolean isAB, int loc1, int loc2, int dimension) {
        if (isAB) {
            updateDim(loc1, loc2, dimension);
        } else {
            // is ordered BA
            updateDim(loc2, loc1, dimension);
        }
    }

    public boolean isResultKnown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void finish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NodeSections getNodeSections(Coordinate nodePt) {
        NodeSections node = nodeMap.get(nodePt);
        if (node == null) {
            node = new NodeSections(nodePt);
            nodeMap.put(nodePt, node);
        }
        return node;
    }

    public void addIntersection(NodeSection a, NodeSection b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update topology for an intersection between A and B.
     *
     * @param a the section for geometry A
     * @param b the section for geometry B
     */
    private void updateIntersectionAB(NodeSection a, NodeSection b) {
        if (NodeSection.isAreaArea(a, b)) {
            updateAreaAreaCross(a, b);
        }
        updateNodeLocation(a, b);
    }

    /**
     * Updates topology for an AB Area-Area crossing node.
     * Sections cross at a node if (a) the intersection is proper
     * (i.e. in the interior of two segments)
     * or (b) if non-proper then whether the linework crosses
     * is determined by the geometry of the segments on either side of the node.
     * In these situations the area geometry interiors intersect (in dimension 2).
     *
     * @param a the section for geometry A
     * @param b the section for geometry B
     */
    private void updateAreaAreaCross(NodeSection a, NodeSection b) {
        boolean isProper = NodeSection.isProper(a, b);
        if (isProper || PolygonNodeTopology.isCrossing(a.nodePt(), a.getVertex(0), a.getVertex(1), b.getVertex(0), b.getVertex(1))) {
            updateDim(Location.INTERIOR, Location.INTERIOR, Dimension.A);
        }
    }

    /**
     * Updates topology for a node at an AB edge intersection.
     *
     * @param a the section for geometry A
     * @param b the section for geometry B
     */
    private void updateNodeLocation(NodeSection a, NodeSection b) {
        Coordinate pt = a.nodePt();
        int locA = geomA.locateNode(pt, a.getPolygonal());
        int locB = geomB.locateNode(pt, b.getPolygonal());
        updateDim(locA, locB, Dimension.P);
    }

    private void addNodeSections(NodeSection ns0, NodeSection ns1) {
        NodeSections sections = getNodeSections(ns0.nodePt());
        sections.addNodeSection(ns0);
        sections.addNodeSection(ns1);
    }

    public void addPointOnPointInterior(Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPointOnPointExterior(boolean isGeomA, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPointOnGeometry(boolean isA, int locTarget, int dimTarget, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLineEndOnGeometry(boolean isLineA, int locLineEnd, int locTarget, int dimTarget, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addLineEndOnLine(boolean isLineA, int locLineEnd, int locLine, Coordinate pt) {
        /**
         * When a line end is in the EXTERIOR of a Line,
         * some length of the source Line INTERIOR
         * is also in the target Line EXTERIOR.
         * This works for zero-length lines as well.
         */
        if (locLine == Location.EXTERIOR) {
            updateDim(isLineA, Location.INTERIOR, Location.EXTERIOR, Dimension.L);
        }
    }

    private void addLineEndOnArea(boolean isLineA, int locLineEnd, int locArea, Coordinate pt) {
        if (locArea != Location.BOUNDARY) {
            /**
             * When a line end is in an Area INTERIOR or EXTERIOR
             * some length of the source Line Interior
             * AND the Exterior of the line
             * is also in that location of the target.
             * NOTE: this assumes the line end is NOT also in an Area of a mixed-dim GC
             */
            //TODO: handle zero-length lines?
            updateDim(isLineA, Location.INTERIOR, locArea, Dimension.L);
            updateDim(isLineA, Location.EXTERIOR, locArea, Dimension.A);
        }
    }

    public void addAreaVertex(boolean isAreaA, int locArea, int locTarget, int dimTarget, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates topology for an area vertex (in Interior or on Boundary)
     * intersecting a point.
     * Note that because the largest dimension of intersecting target is determined,
     * the intersecting point is not part of any other target geometry,
     * and hence its neighbourhood is in the Exterior of the target.
     *
     * @param isAreaA whether the area is the A input
     * @param locArea the location of the vertex in the area
     * @param pt the point at which topology is being updated
     */
    private void addAreaVertexOnPoint(boolean isAreaA, int locArea, Coordinate pt) {
        //-- Assert: locArea != EXTERIOR
        //-- Assert: locTarget == INTERIOR
        /**
         * The vertex location intersects the Point.
         */
        updateDim(isAreaA, locArea, Location.INTERIOR, Dimension.P);
        /**
         * The area interior intersects the point's exterior neighbourhood.
         */
        updateDim(isAreaA, Location.INTERIOR, Location.EXTERIOR, Dimension.A);
        /**
         * If the area vertex is on the boundary,
         * the area boundary and exterior intersect the point's exterior neighbourhood
         */
        if (locArea == Location.BOUNDARY) {
            updateDim(isAreaA, Location.BOUNDARY, Location.EXTERIOR, Dimension.L);
            updateDim(isAreaA, Location.EXTERIOR, Location.EXTERIOR, Dimension.A);
        }
    }

    private void addAreaVertexOnLine(boolean isAreaA, int locArea, int locTarget, Coordinate pt) {
        //-- Assert: locArea != EXTERIOR
        /**
         * If an area vertex intersects a line, all we know is the
         * intersection at that point.
         * e.g. the line may or may not be collinear with the area boundary,
         * and the line may or may not intersect the area interior.
         * Full topology is determined later by node analysis
         */
        updateDim(isAreaA, locArea, locTarget, Dimension.P);
        if (locArea == Location.INTERIOR) {
            /**
             * The area interior intersects the line's exterior neighbourhood.
             */
            updateDim(isAreaA, Location.INTERIOR, Location.EXTERIOR, Dimension.A);
        }
    }

    public void addAreaVertexOnArea(boolean isAreaA, int locArea, int locTarget, Coordinate pt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void evaluateNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void evaluateNode(NodeSections nodeSections) {
        Coordinate p = nodeSections.getCoordinate();
        RelateNode node = nodeSections.createNode();
        //-- Node must have edges for geom, but may also be in interior of a overlapping GC
        boolean isAreaInteriorA = geomA.isNodeInArea(p, nodeSections.getPolygonal(RelateGeometry.GEOM_A));
        boolean isAreaInteriorB = geomB.isNodeInArea(p, nodeSections.getPolygonal(RelateGeometry.GEOM_B));
        node.finish(isAreaInteriorA, isAreaInteriorB);
        evaluateNodeEdges(node);
    }

    private void evaluateNodeEdges(RelateNode node) {
        //TODO: collect distinct dim settings by using temporary matrix?
        for (RelateEdge e : node.getEdges()) {
            //-- An optimization to avoid updates for cases with a linear geometry
            if (isAreaArea()) {
                updateDim(e.location(RelateGeometry.GEOM_A, Position.LEFT), e.location(RelateGeometry.GEOM_B, Position.LEFT), Dimension.A);
                updateDim(e.location(RelateGeometry.GEOM_A, Position.RIGHT), e.location(RelateGeometry.GEOM_B, Position.RIGHT), Dimension.A);
            }
            updateDim(e.location(RelateGeometry.GEOM_A, Position.ON), e.location(RelateGeometry.GEOM_B, Position.ON), Dimension.L);
        }
    }
}
