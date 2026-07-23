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
package org.locationtech.jts.index.quadtree;

import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.util.Assert;

/**
 * Represents a node of a {@link Quadtree}.  Nodes contain
 * items which have a spatial extent corresponding to the node's position
 * in the quadtree.
 *
 * @version 1.7
 */
public class Node extends NodeBase {

    public static Node createNode(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Node createExpanded(Node node, Envelope addEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Envelope env;

    private double centrex;

    private double centrey;

    private int level;

    public Node(Envelope env, int level) {
        //this.parent = parent;
        this.env = env;
        this.level = level;
        centrex = (env.getMinX() + env.getMaxX()) / 2;
        centrey = (env.getMinY() + env.getMaxY()) / 2;
    }

    public Envelope getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isSearchMatch(Envelope searchEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node getNode(Envelope searchEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeBase find(Envelope searchEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void insertNode(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get the subquad for the index.
     * If it doesn't exist, create it
     */
    private Node getSubnode(int index) {
        if (subnode[index] == null) {
            subnode[index] = createSubnode(index);
        }
        return subnode[index];
    }

    private Node createSubnode(int index) {
        // create a new subquad in the appropriate quadrant
        double minx = 0.0;
        double maxx = 0.0;
        double miny = 0.0;
        double maxy = 0.0;
        switch(index) {
            case 0:
                minx = env.getMinX();
                maxx = centrex;
                miny = env.getMinY();
                maxy = centrey;
                break;
            case 1:
                minx = centrex;
                maxx = env.getMaxX();
                miny = env.getMinY();
                maxy = centrey;
                break;
            case 2:
                minx = env.getMinX();
                maxx = centrex;
                miny = centrey;
                maxy = env.getMaxY();
                break;
            case 3:
                minx = centrex;
                maxx = env.getMaxX();
                miny = centrey;
                maxy = env.getMaxY();
                break;
        }
        Envelope sqEnv = new Envelope(minx, maxx, miny, maxy);
        Node node = new Node(sqEnv, level - 1);
        return node;
    }

    int getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
