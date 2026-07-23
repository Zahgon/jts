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
package org.locationtech.jts.operation.buffer;

/**
 * @version 1.7
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Position;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.geomgraph.DirectedEdge;
import org.locationtech.jts.geomgraph.DirectedEdgeStar;
import org.locationtech.jts.geomgraph.Label;
import org.locationtech.jts.geomgraph.Node;

/**
 * A connected subset of the graph of
 * {@link DirectedEdge}s and {@link Node}s.
 * Its edges will generate either
 * <ul>
 * <li> a single polygon in the complete buffer, with zero or more holes, or
 * <li> one or more connected holes
 * </ul>
 *
 * @version 1.7
 */
class BufferSubgraph implements Comparable {

    private RightmostEdgeFinder finder;

    private List dirEdgeList = new ArrayList();

    private List nodes = new ArrayList();

    private Coordinate rightMostCoord = null;

    private Envelope env = null;

    public BufferSubgraph() {
        finder = new RightmostEdgeFinder();
    }

    public List getDirectedEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate getRightmostCoordinate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void create(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds all nodes and edges reachable from this node to the subgraph.
     * Uses an explicit stack to avoid a large depth of recursion.
     *
     * @param node a node known to be in the subgraph
     */
    private void addReachable(Node startNode) {
        Stack nodeStack = new Stack();
        nodeStack.add(startNode);
        while (!nodeStack.empty()) {
            Node node = (Node) nodeStack.pop();
            add(node, nodeStack);
        }
    }

    /**
     * Adds the argument node and all its out edges to the subgraph
     * @param node the node to add
     * @param nodeStack the current set of nodes being traversed
     */
    private void add(Node node, Stack nodeStack) {
        node.setVisited(true);
        nodes.add(node);
        for (Iterator i = ((DirectedEdgeStar) node.getEdges()).iterator(); i.hasNext(); ) {
            DirectedEdge de = (DirectedEdge) i.next();
            dirEdgeList.add(de);
            DirectedEdge sym = de.getSym();
            Node symNode = sym.getNode();
            /**
             * NOTE: this is a depth-first traversal of the graph.
             * This will cause a large depth of recursion.
             * It might be better to do a breadth-first traversal.
             */
            if (!symNode.isVisited())
                nodeStack.push(symNode);
        }
    }

    private void clearVisitedEdges() {
        for (Iterator it = dirEdgeList.iterator(); it.hasNext(); ) {
            DirectedEdge de = (DirectedEdge) it.next();
            de.setVisited(false);
        }
    }

    public void computeDepth(int outsideDepth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute depths for all dirEdges via breadth-first traversal of nodes in graph
     * @param startEdge edge to start processing with
     */
    // <FIX> MD - use iteration & queue rather than recursion, for speed and robustness
    private void computeDepths(DirectedEdge startEdge) {
        Set nodesVisited = new HashSet();
        LinkedList nodeQueue = new LinkedList();
        Node startNode = startEdge.getNode();
        nodeQueue.addLast(startNode);
        nodesVisited.add(startNode);
        startEdge.setVisited(true);
        while (!nodeQueue.isEmpty()) {
            //System.out.println(nodes.size() + " queue: " + nodeQueue.size());
            Node n = (Node) nodeQueue.removeFirst();
            nodesVisited.add(n);
            // compute depths around node, starting at this edge since it has depths assigned
            computeNodeDepth(n);
            // add all adjacent nodes to process queue,
            // unless the node has been visited already
            for (Iterator i = ((DirectedEdgeStar) n.getEdges()).iterator(); i.hasNext(); ) {
                DirectedEdge de = (DirectedEdge) i.next();
                DirectedEdge sym = de.getSym();
                if (sym.isVisited())
                    continue;
                Node adjNode = sym.getNode();
                if (!(nodesVisited.contains(adjNode))) {
                    nodeQueue.addLast(adjNode);
                    nodesVisited.add(adjNode);
                }
            }
        }
    }

    private void computeNodeDepth(Node n) {
        // find a visited dirEdge to start at
        DirectedEdge startEdge = null;
        for (Iterator i = ((DirectedEdgeStar) n.getEdges()).iterator(); i.hasNext(); ) {
            DirectedEdge de = (DirectedEdge) i.next();
            if (de.isVisited() || de.getSym().isVisited()) {
                startEdge = de;
                break;
            }
        }
        // MD - testing  Result: breaks algorithm
        //if (startEdge == null) return;
        // only compute string append if assertion would fail
        if (startEdge == null)
            throw new TopologyException("unable to find edge to compute depths at " + n.getCoordinate());
        ((DirectedEdgeStar) n.getEdges()).computeDepths(startEdge);
        // copy depths to sym edges
        for (Iterator i = ((DirectedEdgeStar) n.getEdges()).iterator(); i.hasNext(); ) {
            DirectedEdge de = (DirectedEdge) i.next();
            de.setVisited(true);
            copySymDepths(de);
        }
    }

    private void copySymDepths(DirectedEdge de) {
        DirectedEdge sym = de.getSym();
        sym.setDepth(Position.LEFT, de.getDepth(Position.RIGHT));
        sym.setDepth(Position.RIGHT, de.getDepth(Position.LEFT));
    }

    public void findResultEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    /*
// DEBUGGING only - comment out
  private static final String SAVE_DIREDGES = "saveDirEdges";
  private static int saveCount = 0;
  public void saveDirEdges()
  {
    GeometryFactory fact = new GeometryFactory();
    for (Iterator it = dirEdgeList.iterator(); it.hasNext(); ) {
      DirectedEdge de = (DirectedEdge) it.next();
      double dx = de.getDx();
      double dy = de.getDy();
      Coordinate p0 = de.getCoordinate();
      double ang = Math.atan2(dy, dx);
      Coordinate p1 = new Coordinate(
          p0.x + .4 * Math.cos(ang),
          p0.y + .4 * Math.sin(ang));
//      DebugFeature.add(SAVE_DIREDGES,
//                       fact.createLineString(new Coordinate[] { p0, p1 } ),
//                       de.getDepth(Position.LEFT) + "/" + de.getDepth(Position.RIGHT)
//                       );
    }
  String filepath = "x:\\jts\\testBuffer\\dirEdges" + saveCount++ + ".jml";
    DebugFeature.saveFeatures(SAVE_DIREDGES, filepath);
  }
  */
}
