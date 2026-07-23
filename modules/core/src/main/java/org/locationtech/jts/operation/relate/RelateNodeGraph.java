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
package org.locationtech.jts.operation.relate;

/**
 * @version 1.7
 */
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geomgraph.Edge;
import org.locationtech.jts.geomgraph.EdgeEnd;
import org.locationtech.jts.geomgraph.EdgeIntersection;
import org.locationtech.jts.geomgraph.GeometryGraph;
import org.locationtech.jts.geomgraph.Node;
import org.locationtech.jts.geomgraph.NodeMap;

/**
 * Implements the simple graph of Nodes and EdgeEnd which is all that is
 * required to determine topological relationships between Geometries.
 * Also supports building a topological graph of a single Geometry, to
 * allow verification of valid topology.
 * <p>
 * It is <b>not</b> necessary to create a fully linked
 * PlanarGraph to determine relationships, since it is sufficient
 * to know how the Geometries interact locally around the nodes.
 * In fact, this is not even feasible, since it is not possible to compute
 * exact intersection points, and hence the topology around those nodes
 * cannot be computed robustly.
 * The only Nodes that are created are for improper intersections;
 * that is, nodes which occur at existing vertices of the Geometries.
 * Proper intersections (e.g. ones which occur between the interior of line segments)
 * have their topology determined implicitly, without creating a Node object
 * to represent them.
 *
 * @version 1.7
 */
public class RelateNodeGraph {

    private NodeMap nodes = new NodeMap(new RelateNodeFactory());

    public RelateNodeGraph() {
    }

    public Iterator getNodeIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void build(GeometryGraph geomGraph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeIntersectionNodes(GeometryGraph geomGraph, int argIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyNodesAndLabels(GeometryGraph geomGraph, int argIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insertEdgeEnds(List ee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
