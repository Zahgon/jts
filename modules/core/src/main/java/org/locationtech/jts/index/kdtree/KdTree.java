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
package org.locationtech.jts.index.kdtree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Envelope;

/**
 * An implementation of a
 * <a href='https://en.wikipedia.org/wiki/K-d_tree'>KD-Tree</a>
 * over two dimensions (X and Y).
 * KD-trees provide fast range searching and fast lookup for point data.
 * The tree is built dynamically by inserting points.
 * The tree supports queries by range and for point equality.
 * For querying an internal stack is used instead of recursion to avoid overflow.
 * <p>
 * This implementation supports detecting and snapping points which are closer
 * than a given distance tolerance.
 * If the same point (up to tolerance) is inserted
 * more than once, it is snapped to the existing node.
 * In other words, if a point is inserted which lies
 * within the tolerance of a node already in the index,
 * it is snapped to that node.
 * When an inserted point is snapped to a node then a new node is not created
 * but the count of the existing node is incremented.
 * If more than one node in the tree is within tolerance of an inserted point,
 * the closest and then lowest node is snapped to.
 * <p>
 * The structure of a KD-Tree depends on the order of insertion of the points.
 * A tree may become unbalanced if the inserted points are coherent
 * (e.g. monotonic in one or both dimensions).
 * A perfectly balanced tree has depth of only log2(N),
 * but an unbalanced tree may be much deeper.
 * This has a serious impact on query efficiency.
 * One solution to this is to randomize the order of points before insertion
 * (e.g. by using <a href="https://en.wikipedia.org/wiki/Fisher%E2%80%93Yates_shuffle">Fisher-Yates shuffling</a>).
 *
 * @author David Skea
 * @author Martin Davis
 */
public class KdTree {

    public static Coordinate[] toCoordinates(Collection kdnodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Coordinate[] toCoordinates(Collection kdnodes, boolean includeRepeated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private KdNode root = null;

    private long numberOfNodes;

    private double tolerance;

    /**
     * Creates a new instance of a KdTree with a snapping tolerance of 0.0. (I.e.
     * distinct points will <i>not</i> be snapped)
     */
    public KdTree() {
        this(0.0);
    }

    /**
     * Creates a new instance of a KdTree, specifying a snapping distance
     * tolerance. Points which lie closer than the tolerance to a point already in
     * the tree will be treated as identical to the existing point.
     *
     * @param tolerance
     *          the tolerance distance for considering two points equal
     */
    public KdTree(double tolerance) {
        this.tolerance = tolerance;
    }

    public KdNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KdNode insert(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KdNode insert(Coordinate p, Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the node in the tree which is the best match for a point
     * being inserted.
     * The match is made deterministic by returning the lowest of any nodes which
     * lie the same distance from the point.
     * There may be no match if the point is not within the distance tolerance of any
     * existing node.
     *
     * @param p the point being inserted
     * @return the best matching node
     * @return null if no match was found
     */
    private KdNode findBestMatchNode(Coordinate p) {
        BestMatchVisitor visitor = new BestMatchVisitor(p, tolerance);
        query(visitor.queryEnvelope(), visitor);
        return visitor.getNode();
    }

    static private class BestMatchVisitor implements KdNodeVisitor {

        private double tolerance;

        private KdNode matchNode = null;

        private double matchDist = 0.0;

        private Coordinate p;

        public BestMatchVisitor(Coordinate p, double tolerance) {
            this.p = p;
            this.tolerance = tolerance;
        }

        public Envelope queryEnvelope() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KdNode getNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void visit(KdNode node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Inserts a point known to be beyond the distance tolerance of any existing node.
     * The point is inserted at the bottom of the exact splitting path,
     * so that tree shape is deterministic.
     *
     * @param p the point to insert
     * @param data the data for the point
     * @return the created node
     */
    private KdNode insertExact(Coordinate p, Object data) {
        KdNode currentNode = root;
        KdNode leafNode = root;
        boolean isXLevel = true;
        boolean isLessThan = true;
        /**
         * Traverse the tree, first cutting the plane left-right (by X ordinate)
         * then top-bottom (by Y ordinate)
         */
        while (currentNode != null) {
            boolean isInTolerance = p.distance(currentNode.getCoordinate()) <= tolerance;
            // check if point is already in tree (up to tolerance) and if so simply
            // return existing node
            if (isInTolerance) {
                currentNode.increment();
                return currentNode;
            }
            double splitValue = currentNode.splitValue(isXLevel);
            if (isXLevel) {
                isLessThan = p.x < splitValue;
            } else {
                isLessThan = p.y < splitValue;
            }
            leafNode = currentNode;
            if (isLessThan) {
                //System.out.print("L");
                currentNode = currentNode.getLeft();
            } else {
                //System.out.print("R");
                currentNode = currentNode.getRight();
            }
            isXLevel = !isXLevel;
        }
        //System.out.println("<<");
        // no node found, add new leaf node to tree
        numberOfNodes = numberOfNodes + 1;
        KdNode node = new KdNode(p, data);
        if (isLessThan) {
            leafNode.setLeft(node);
        } else {
            leafNode.setRight(node);
        }
        return node;
    }

    public void query(Envelope queryEnv, KdNodeVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class QueryStackFrame {

        private KdNode node;

        private boolean isXLevel = false;

        public QueryStackFrame(KdNode node, boolean isXLevel) {
            this.node = node;
            this.isXLevel = isXLevel;
        }

        public KdNode getNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isXLevel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public List query(Envelope queryEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void query(Envelope queryEnv, final List result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KdNode query(Coordinate queryPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int depth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int depthNode(KdNode currentNode) {
        if (currentNode == null)
            return 0;
        int dL = depthNode(currentNode.getLeft());
        int dR = depthNode(currentNode.getRight());
        return 1 + (dL > dR ? dL : dR);
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int sizeNode(KdNode currentNode) {
        if (currentNode == null)
            return 0;
        int sizeL = sizeNode(currentNode.getLeft());
        int sizeR = sizeNode(currentNode.getRight());
        return 1 + sizeL + sizeR;
    }
}
