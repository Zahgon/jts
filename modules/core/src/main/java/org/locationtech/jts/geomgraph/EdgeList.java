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
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.noding.OrientedCoordinateArray;

/**
 * A EdgeList is a list of Edges.  It supports locating edges
 * that are pointwise equals to a target edge.
 * @version 1.7
 */
public class EdgeList {

    private List edges = new ArrayList();

    /**
     * An index of the edges, for fast lookup.
     */
    private Map ocaMap = new TreeMap();

    public EdgeList() {
    }

    public void add(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAll(Collection edgeColl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Edge findEqualEdge(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Edge get(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int findEdgeIndex(Edge e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void print(PrintStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
