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
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geom.Quadrant;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.util.Assert;

/**
 * A DirectedEdgeStar is an ordered list of <b>outgoing</b> DirectedEdges around a node.
 * It supports labelling the edges as well as linking the edges to form both
 * MaximalEdgeRings and MinimalEdgeRings.
 *
 * @version 1.7
 */
public class DirectedEdgeStar extends EdgeEndStar {

    /**
     * A list of all outgoing edges in the result, in CCW order
     */
    private List resultAreaEdgeList;

    private Label label;

    public DirectedEdgeStar() {
    }

    public void insert(EdgeEnd ee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Label getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOutgoingDegree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOutgoingDegree(EdgeRing er) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedEdge getRightmostEdge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeLabelling(GeometryGraph[] geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void mergeSymLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateLabelling(Label nodeLabel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List getResultAreaEdges() {
        //print(System.out);
        if (resultAreaEdgeList != null)
            return resultAreaEdgeList;
        resultAreaEdgeList = new ArrayList();
        for (Iterator it = iterator(); it.hasNext(); ) {
            DirectedEdge de = (DirectedEdge) it.next();
            if (de.isInResult() || de.getSym().isInResult())
                resultAreaEdgeList.add(de);
        }
        return resultAreaEdgeList;
    }

    private static final int SCANNING_FOR_INCOMING = 1;

    private static final int LINKING_TO_OUTGOING = 2;

    public void linkResultDirectedEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void linkMinimalDirectedEdges(EdgeRing er) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void linkAllDirectedEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void findCoveredLineEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeDepths(DirectedEdge de) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute the DirectedEdge depths for a subsequence of the edge array.
     *
     * @return the last depth assigned (from the R side of the last edge visited)
     */
    private int computeDepths(int startIndex, int endIndex, int startDepth) {
        int currDepth = startDepth;
        for (int i = startIndex; i < endIndex; i++) {
            DirectedEdge nextDe = (DirectedEdge) edgeList.get(i);
            nextDe.setEdgeDepths(Position.RIGHT, currDepth);
            currDepth = nextDe.getDepth(Position.LEFT);
        }
        return currDepth;
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
