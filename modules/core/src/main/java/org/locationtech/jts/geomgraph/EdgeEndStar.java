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
package org.locationtech.jts.geomgraph;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.jts.algorithm.BoundaryNodeRule;
import org.locationtech.jts.algorithm.locate.SimplePointInAreaLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.util.Assert;

/**
 * A EdgeEndStar is an ordered list of EdgeEnds around a node.
 * They are maintained in CCW order (starting with the positive x-axis) around the node
 * for efficient lookup and topology building.
 *
 * @version 1.7
 */
abstract public class EdgeEndStar {

    /**
     * A map which maintains the edges in sorted order around the node
     */
    protected Map edgeMap = new TreeMap();

    /**
     * A list of all outgoing edges in the result, in CCW order
     */
    protected List edgeList;

    /**
     * The location of the point for this star in Geometry i Areas
     */
    private int[] ptInAreaLocation = { Location.NONE, Location.NONE };

    public EdgeEndStar() {
    }

    /**
     * Insert a EdgeEnd into this EdgeEndStar
     * @param e EdgeEnd
     */
    abstract public void insert(EdgeEnd e);

    protected void insertEdgeEnd(EdgeEnd e, Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDegree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeEnd getNextCW(EdgeEnd ee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeLabelling(GeometryGraph[] geomGraph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void computeEdgeEndLabels(BoundaryNodeRule boundaryNodeRule) {
        // Compute edge label for each EdgeEnd
        for (Iterator it = iterator(); it.hasNext(); ) {
            EdgeEnd ee = (EdgeEnd) it.next();
            ee.computeLabel(boundaryNodeRule);
        }
    }

    private int getLocation(int geomIndex, Coordinate p, GeometryGraph[] geom) {
        // compute location only on demand
        if (ptInAreaLocation[geomIndex] == Location.NONE) {
            ptInAreaLocation[geomIndex] = SimplePointInAreaLocator.locate(p, geom[geomIndex].getGeometry());
        }
        return ptInAreaLocation[geomIndex];
    }

    public boolean isAreaLabelsConsistent(GeometryGraph geomGraph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean checkAreaLabelsConsistent(int geomIndex) {
        // Since edges are stored in CCW order around the node,
        // As we move around the ring we move from the right to the left side of the edge
        List edges = getEdges();
        // if no edges, trivially consistent
        if (edges.size() <= 0)
            return true;
        // initialize startLoc to location of last L side (if any)
        int lastEdgeIndex = edges.size() - 1;
        Label startLabel = ((EdgeEnd) edges.get(lastEdgeIndex)).getLabel();
        int startLoc = startLabel.getLocation(geomIndex, Position.LEFT);
        Assert.isTrue(startLoc != Location.NONE, "Found unlabelled area edge");
        int currLoc = startLoc;
        for (Iterator it = iterator(); it.hasNext(); ) {
            EdgeEnd e = (EdgeEnd) it.next();
            Label label = e.getLabel();
            // we assume that we are only checking a area
            Assert.isTrue(label.isArea(geomIndex), "Found non-area edge");
            int leftLoc = label.getLocation(geomIndex, Position.LEFT);
            int rightLoc = label.getLocation(geomIndex, Position.RIGHT);
            //System.out.println(leftLoc + " " + rightLoc);
            //Debug.print(this);
            // check that edge is really a boundary between inside and outside!
            if (leftLoc == rightLoc) {
                return false;
            }
            // check side location conflict
            //Assert.isTrue(rightLoc == currLoc, "side location conflict " + locStr);
            if (rightLoc != currLoc) {
                //Debug.print(this);
                return false;
            }
            currLoc = leftLoc;
        }
        return true;
    }

    void propagateSideLabels(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int findIndex(EdgeEnd eSearch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
