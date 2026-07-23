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
package org.locationtech.jts.edgegraph;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.locationtech.jts.geom.Coordinate;

/**
 * A graph comprised of {@link HalfEdge}s.
 * It supports tracking the vertices in the graph
 * via edges incident on them,
 * to allow efficient lookup of edges and vertices.
 * <p>
 * This class may be subclassed to use a
 * different subclass of HalfEdge,
 * by overriding {@link #createEdge(Coordinate)}.
 * If additional logic is required to initialize
 * edges then {@link EdgeGraph#addEdge(Coordinate, Coordinate)}
 * can be overridden as well.
 *
 * @author Martin Davis
 */
public class EdgeGraph {

    private Map vertexMap = new HashMap();

    public EdgeGraph() {
    }

    protected HalfEdge createEdge(Coordinate orig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a HalfEge pair, using the HalfEdge type of the graph subclass.
     *
     * @param p0
     * @param p1
     * @return
     */
    private HalfEdge create(Coordinate p0, Coordinate p1) {
        HalfEdge e0 = createEdge(p0);
        HalfEdge e1 = createEdge(p1);
        e0.link(e1);
        return e0;
    }

    public HalfEdge addEdge(Coordinate orig, Coordinate dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValidEdge(Coordinate orig, Coordinate dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inserts an edge not already present into the graph.
     *
     * @param orig the edge origin location
     * @param dest the edge destination location
     * @param eAdj an existing edge with same orig (if any)
     * @return the created edge
     */
    private HalfEdge insert(Coordinate orig, Coordinate dest, HalfEdge eAdj) {
        // edge does not exist, so create it and insert in graph
        HalfEdge e = create(orig, dest);
        if (eAdj != null) {
            eAdj.insert(e);
        } else {
            // add halfedges to to map
            vertexMap.put(orig, e);
        }
        HalfEdge eAdjDest = (HalfEdge) vertexMap.get(dest);
        if (eAdjDest != null) {
            eAdjDest.insert(e.sym());
        } else {
            vertexMap.put(dest, e.sym());
        }
        return e;
    }

    public Collection getVertexEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HalfEdge findEdge(Coordinate orig, Coordinate dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
