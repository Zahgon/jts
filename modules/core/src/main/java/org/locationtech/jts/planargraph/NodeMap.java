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
package org.locationtech.jts.planargraph;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.jts.geom.Coordinate;

/**
 * A map of {@link Node}s, indexed by the coordinate of the node.
 *
 * @version 1.7
 */
public class NodeMap {

    private Map nodeMap = new TreeMap();

    /**
     * Constructs a NodeMap without any Nodes.
     */
    public NodeMap() {
    }

    public Node add(Node n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node remove(Coordinate pt) {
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
}
