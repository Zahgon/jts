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
package org.locationtech.jts.operation.polygonize;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.planargraph.DirectedEdge;
import org.locationtech.jts.planargraph.DirectedEdgeStar;
import org.locationtech.jts.planargraph.Edge;
import org.locationtech.jts.planargraph.Node;
import org.locationtech.jts.planargraph.PlanarGraph;
import org.locationtech.jts.util.Assert;

/**
 * Represents a planar graph of edges that can be used to compute a
 * polygonization, and implements the algorithms to compute the
 * {@link EdgeRing}s formed by the graph.
 * <p>
 * The marked flag on {@link DirectedEdge}s is used to indicate that a directed edge
 * has be logically deleted from the graph.
 *
 * @version 1.7
 */
class PolygonizeGraph extends PlanarGraph {

    private static int getDegreeNonDeleted(Node node) {
        List<DirectedEdge> edges = node.getOutEdges().getEdges();
        int degree = 0;
        for (Iterator<DirectedEdge> i = edges.iterator(); i.hasNext(); ) {
            PolygonizeDirectedEdge de = (PolygonizeDirectedEdge) i.next();
            if (!de.isMarked())
                degree++;
        }
        return degree;
    }

    private static int getDegree(Node node, long label) {
        List<DirectedEdge> edges = node.getOutEdges().getEdges();
        int degree = 0;
        for (Iterator<DirectedEdge> i = edges.iterator(); i.hasNext(); ) {
            PolygonizeDirectedEdge de = (PolygonizeDirectedEdge) i.next();
            if (de.getLabel() == label)
                degree++;
        }
        return degree;
    }

    public static void deleteAllEdges(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GeometryFactory factory;

    //private List labelledRings;
    /**
     * Create a new polygonization graph.
     */
    public PolygonizeGraph(GeometryFactory factory) {
        this.factory = factory;
    }

    public void addEdge(LineString line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Node getNode(Coordinate pt) {
        Node node = findNode(pt);
        if (node == null) {
            node = new Node(pt);
            // ensure node is only added once to graph
            add(node);
        }
        return node;
    }

    private void computeNextCWEdges() {
        // set the next pointers for the edges around each node
        for (Iterator<?> iNode = nodeIterator(); iNode.hasNext(); ) {
            Node node = (Node) iNode.next();
            computeNextCWEdges(node);
        }
    }

    /**
     * Convert the maximal edge rings found by the initial graph traversal
     * into the minimal edge rings required by JTS polygon topology rules.
     *
     * @param ringEdges the list of start edges for the edgeRings to convert.
     */
    private void convertMaximalToMinimalEdgeRings(List<PolygonizeDirectedEdge> ringEdges) {
        for (PolygonizeDirectedEdge de : ringEdges) {
            long label = de.getLabel();
            List<Node> intNodes = findIntersectionNodes(de, label);
            if (intNodes == null)
                continue;
            // flip the next pointers on the intersection nodes to create minimal edge rings
            for (Node node : intNodes) {
                computeNextCCWEdges(node, label);
            }
        }
    }

    /**
     * Finds all nodes in a maximal edgering which are self-intersection nodes
     * @param startDE
     * @param label
     * @return the list of intersection nodes found,
     * or <code>null</code> if no intersection nodes were found
     */
    private static List<Node> findIntersectionNodes(PolygonizeDirectedEdge startDE, long label) {
        PolygonizeDirectedEdge de = startDE;
        List<Node> intNodes = null;
        do {
            Node node = de.getFromNode();
            if (getDegree(node, label) > 1) {
                if (intNodes == null)
                    intNodes = new ArrayList<Node>();
                intNodes.add(node);
            }
            de = de.getNext();
            Assert.isTrue(de != null, "found null DE in ring");
            Assert.isTrue(de == startDE || !de.isInRing(), "found DE already in ring");
        } while (de != startDE);
        return intNodes;
    }

    public List<EdgeRing> getEdgeRings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds and labels all edgerings in the graph.
     * The edge rings are labeling with unique integers.
     * The labeling allows detecting cut edges.
     *
     * @param dirEdges a List of the DirectedEdges in the graph
     * @return a List of DirectedEdges, one for each edge ring found
     */
    private static List<PolygonizeDirectedEdge> findLabeledEdgeRings(Collection<PolygonizeDirectedEdge> dirEdges) {
        List<PolygonizeDirectedEdge> edgeRingStarts = new ArrayList<PolygonizeDirectedEdge>();
        // label the edge rings formed
        long currLabel = 1;
        for (Iterator<PolygonizeDirectedEdge> i = dirEdges.iterator(); i.hasNext(); ) {
            PolygonizeDirectedEdge de = (PolygonizeDirectedEdge) i.next();
            if (de.isMarked())
                continue;
            if (de.getLabel() >= 0)
                continue;
            edgeRingStarts.add(de);
            List<PolygonizeDirectedEdge> edges = EdgeRing.findDirEdgesInRing(de);
            label(edges, currLabel);
            currLabel++;
        }
        return edgeRingStarts;
    }

    @SuppressWarnings("unchecked")
    public List<LineString> deleteCutEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void label(Collection<?> dirEdges, long label) {
        for (Iterator<?> i = dirEdges.iterator(); i.hasNext(); ) {
            PolygonizeDirectedEdge de = (PolygonizeDirectedEdge) i.next();
            de.setLabel(label);
        }
    }

    private static void computeNextCWEdges(Node node) {
        DirectedEdgeStar deStar = node.getOutEdges();
        PolygonizeDirectedEdge startDE = null;
        PolygonizeDirectedEdge prevDE = null;
        // the edges are stored in CCW order around the star
        for (Iterator<?> i = deStar.getEdges().iterator(); i.hasNext(); ) {
            PolygonizeDirectedEdge outDE = (PolygonizeDirectedEdge) i.next();
            if (outDE.isMarked())
                continue;
            if (startDE == null)
                startDE = outDE;
            if (prevDE != null) {
                PolygonizeDirectedEdge sym = (PolygonizeDirectedEdge) prevDE.getSym();
                sym.setNext(outDE);
            }
            prevDE = outDE;
        }
        if (prevDE != null) {
            PolygonizeDirectedEdge sym = (PolygonizeDirectedEdge) prevDE.getSym();
            sym.setNext(startDE);
        }
    }

    /**
     * Computes the next edge pointers going CCW around the given node, for the
     * given edgering label.
     * This algorithm has the effect of converting maximal edgerings into minimal edgerings
     */
    private static void computeNextCCWEdges(Node node, long label) {
        DirectedEdgeStar deStar = node.getOutEdges();
        //PolyDirectedEdge lastInDE = null;
        PolygonizeDirectedEdge firstOutDE = null;
        PolygonizeDirectedEdge prevInDE = null;
        // the edges are stored in CCW order around the star
        List<?> edges = deStar.getEdges();
        //for (Iterator i = deStar.getEdges().iterator(); i.hasNext(); ) {
        for (int i = edges.size() - 1; i >= 0; i--) {
            PolygonizeDirectedEdge de = (PolygonizeDirectedEdge) edges.get(i);
            PolygonizeDirectedEdge sym = (PolygonizeDirectedEdge) de.getSym();
            PolygonizeDirectedEdge outDE = null;
            if (de.getLabel() == label)
                outDE = de;
            PolygonizeDirectedEdge inDE = null;
            if (sym.getLabel() == label)
                inDE = sym;
            // this edge is not in edgering
            if (outDE == null && inDE == null)
                continue;
            if (inDE != null) {
                prevInDE = inDE;
            }
            if (outDE != null) {
                if (prevInDE != null) {
                    prevInDE.setNext(outDE);
                    prevInDE = null;
                }
                if (firstOutDE == null)
                    firstOutDE = outDE;
            }
        }
        if (prevInDE != null) {
            Assert.isTrue(firstOutDE != null);
            prevInDE.setNext(firstOutDE);
        }
    }

    private EdgeRing findEdgeRing(PolygonizeDirectedEdge startDE) {
        EdgeRing er = new EdgeRing(factory);
        er.build(startDE);
        return er;
    }

    public List<LineString> deleteDangles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
