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

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geomgraph.EdgeEndStar;
import org.locationtech.jts.geomgraph.Node;

/**
 * Represents a node in the topological graph used to compute spatial relationships.
 *
 * @version 1.7
 */
public class RelateNode extends Node {

    public RelateNode(Coordinate coord, EdgeEndStar edges) {
        super(coord, edges);
    }

    protected void computeIM(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void updateIMFromEdges(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
