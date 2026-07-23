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
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Location;

/**
 * A map of nodes, indexed by the coordinate of the node
 * @version 1.7
 */
public class NodeMap {

    //Map nodeMap = new HashMap();
    Map nodeMap = new TreeMap();

    NodeFactory nodeFact;

    public NodeMap(NodeFactory nodeFact) {
        this.nodeFact = nodeFact;
    }

    /**
     * Factory function - subclasses can override to create their own types of nodes
     */
    /*
  protected Node createNode(Coordinate coord)
  {
    return new Node(coord);
  }
  */
    public Node addNode(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node addNode(Node n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(EdgeEnd e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node find(Coordinate coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getBoundaryNodes(int geomIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
