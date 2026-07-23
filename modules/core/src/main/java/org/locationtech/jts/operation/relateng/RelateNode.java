/*
 * Copyright (c) 2023 Martin Davis.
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
import org.locationtech.jts.geom.Dimension;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.io.WKTWriter;

class RelateNode {

    private Coordinate nodePt;

    /**
     * A list of the edges around the node in CCW order,
     * ordered by their CCW angle with the positive X-axis.
     */
    private ArrayList<RelateEdge> edges = new ArrayList<RelateEdge>();

    public RelateNode(Coordinate pt) {
        this.nodePt = pt;
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RelateEdge> getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEdges(List<NodeSection> nss) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEdges(NodeSection ns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateEdgesInArea(boolean isA, int indexFrom, int indexTo) {
        int index = nextIndex(edges, indexFrom);
        while (index != indexTo) {
            RelateEdge edge = edges.get(index);
            edge.setAreaInterior(isA);
            index = nextIndex(edges, index);
        }
    }

    private void updateIfAreaPrev(boolean isA, int index) {
        int indexPrev = prevIndex(edges, index);
        RelateEdge edgePrev = edges.get(indexPrev);
        if (edgePrev.isInterior(isA, Position.LEFT)) {
            RelateEdge edge = edges.get(index);
            edge.setAreaInterior(isA);
        }
    }

    private void updateIfAreaNext(boolean isA, int index) {
        int indexNext = nextIndex(edges, index);
        RelateEdge edgeNext = edges.get(indexNext);
        if (edgeNext.isInterior(isA, Position.RIGHT)) {
            RelateEdge edge = edges.get(index);
            edge.setAreaInterior(isA);
        }
    }

    private RelateEdge addLineEdge(boolean isA, Coordinate dirPt) {
        return addEdge(isA, dirPt, Dimension.L, false);
    }

    private RelateEdge addAreaEdge(boolean isA, Coordinate dirPt, boolean isForward) {
        return addEdge(isA, dirPt, Dimension.A, isForward);
    }

    /**
     * Adds or merges an edge to the node.
     *
     * @param isA
     * @param dirPt
     * @param dim dimension of the geometry element containing the edge
     * @param isForward the direction of the edge
     *
     * @return the created or merged edge for this point
     */
    private RelateEdge addEdge(boolean isA, Coordinate dirPt, int dim, boolean isForward) {
        //-- check for well-formed edge - skip null or zero-len input
        if (dirPt == null)
            return null;
        if (nodePt.equals2D(dirPt))
            return null;
        int insertIndex = -1;
        for (int i = 0; i < edges.size(); i++) {
            RelateEdge e = edges.get(i);
            int comp = e.compareToEdge(dirPt);
            if (comp == 0) {
                e.merge(isA, dirPt, dim, isForward);
                return e;
            }
            if (comp == 1) {
                //-- found further edge, so insert a new edge at this position
                insertIndex = i;
                break;
            }
        }
        //-- add a new edge
        RelateEdge e = RelateEdge.create(this, dirPt, isA, dim, isForward);
        if (insertIndex < 0) {
            //-- add edge at end of list
            edges.add(e);
        } else {
            //-- add edge before higher edge found
            edges.add(insertIndex, e);
        }
        return e;
    }

    public void finish(boolean isAreaInteriorA, boolean isAreaInteriorB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void finishNode(boolean isA, boolean isAreaInterior) {
        if (isAreaInterior) {
            RelateEdge.setAreaInterior(edges, isA);
        } else {
            int startIndex = RelateEdge.findKnownEdgeIndex(edges, isA);
            //-- only interacting nodes are finished, so this should never happen
            //Assert.isTrue(startIndex >= 0l, "Node at "+ nodePt + "does not have AB interaction");
            propagateSideLocations(isA, startIndex);
        }
    }

    private void propagateSideLocations(boolean isA, int startIndex) {
        int currLoc = edges.get(startIndex).location(isA, Position.LEFT);
        //-- edges are stored in CCW order
        int index = nextIndex(edges, startIndex);
        while (index != startIndex) {
            RelateEdge e = edges.get(index);
            e.setUnknownLocations(isA, currLoc);
            currLoc = e.location(isA, Position.LEFT);
            index = nextIndex(edges, index);
        }
    }

    private static int prevIndex(ArrayList<RelateEdge> list, int index) {
        if (index > 0)
            return index - 1;
        //-- index == 0
        return list.size() - 1;
    }

    private static int nextIndex(List<RelateEdge> list, int i) {
        if (i >= list.size() - 1) {
            return 0;
        }
        return i + 1;
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasExteriorEdge(boolean isA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
