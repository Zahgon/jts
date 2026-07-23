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

/**
 * @version 1.7
 */
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.Orientation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Quadrant;
import org.locationtech.jts.util.Debug;

/**
 * The computation of the <code>IntersectionMatrix</code> relies on the use of a structure
 * called a "topology graph".  The topology graph contains nodes and edges
 * corresponding to the nodes and line segments of a <code>Geometry</code>. Each
 * node and edge in the graph is labeled with its topological location relative to
 * the source geometry.
 * <P>
 * Note that there is no requirement that points of self-intersection be a vertex.
 * Thus to obtain a correct topology graph, <code>Geometry</code>s must be
 * self-noded before constructing their graphs.
 * <P>
 * Two fundamental operations are supported by topology graphs:
 * <UL>
 *   <LI>Computing the intersections between all the edges and nodes of a single graph
 *   <LI>Computing the intersections between the edges and nodes of two different graphs
 * </UL>
 *
 * @version 1.7
 */
public class PlanarGraph {

    public static void linkResultDirectedEdges(Collection nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List edges = new ArrayList();

    protected NodeMap nodes;

    protected List edgeEndList = new ArrayList();

    public PlanarGraph(NodeFactory nodeFact) {
        nodes = new NodeMap(nodeFact);
    }

    public PlanarGraph() {
        nodes = new NodeMap(new NodeFactory());
    }

    public Iterator getEdgeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getEdgeEnds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundaryNode(int geomIndex, Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void insertEdge(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(EdgeEnd e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator getNodeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node addNode(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node addNode(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node find(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEdges(List edgesToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void linkResultDirectedEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void linkAllDirectedEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EdgeEnd findEdgeEnd(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Edge findEdge(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Edge findEdgeInSameDirection(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The coordinate pairs match if they define line segments lying in the same direction.
     * E.g. the segments are parallel and in the same quadrant
     * (as opposed to parallel and opposite!).
     */
    private boolean matchInSameDirection(Coordinate p0, Coordinate p1, Coordinate ep0, Coordinate ep1) {
        if (!p0.equals(ep0))
            return false;
        if (Orientation.index(p0, p1, ep1) == Orientation.COLLINEAR && Quadrant.quadrant(p0, p1) == Quadrant.quadrant(ep0, ep1))
            return true;
        return false;
    }

    public void printEdges(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
