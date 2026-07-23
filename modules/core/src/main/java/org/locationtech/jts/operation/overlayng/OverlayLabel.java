/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.overlayng;

import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Position;

/**
 * A structure recording the topological situation
 * for an edge in a topology graph
 * used during overlay processing.
 * A label contains the topological {@link Location}s for
 * one or two input geometries to an overlay operation.
 * An input geometry may be either a Line or an Area.
 * The label locations for each input geometry are populated
 * with the {@Location}s for the edge {@link Position}s
 * when they are created or once they are computed by topological evaluation.
 * A label also records the (effective) dimension of each input geometry.
 * For area edges the role (shell or hole)
 * of the originating ring is recorded, to allow
 * determination of edge handling in collapse cases.
 * <p>
 * In an {@link OverlayGraph} a single label is shared between
 * the two oppositely-oriented {@ link OverlayEdge}s of a symmetric pair.
 * Accessors for orientation-sensitive information
 * are parameterized by the orientation of the containing edge.
 * <p>
 * For each input geometry (0 and 1), the label records
 * that an edge is in one of the following states
 * (identified by the <code>dim</code> field).
 * Each state has additional information about the edge topology.
 * <ul>
 * <li>A <b>Boundary</b> edge of an Area (polygon)
 *   <ul>
 *   <li><code>dim</code> = DIM_BOUNDARY</li>
 *   <li><code>locLeft, locRight</code> : the locations of the edge sides for the Area</li>
 *   <li><code>locLine</code> : INTERIOR</li>
 *   <li><code>isHole</code> : whether the
 * edge is in a shell or a hole (the ring role)</li>
 *   </ul>
 * </li>
 * <li>A <b>Collapsed</b> edge of an input Area
 * (formed by merging two or more parent edges)
 *   <ul>
 *   <li><code>dim</code> = DIM_COLLAPSE</li>
 *   <li><code>locLine</code> : the location of the edge relative to the effective input Area
 *       (a collapsed spike is EXTERIOR, a collapsed gore or hole is INTERIOR)</li>
 *   <li><code>isHole</code> : <code>true</code> if all parent edges are in holes;
 *                             <code>false</code> if some parent edge is in a shell
 *   </ul>
 * </li>
 * <li>A <b>Line</b> edge from an input line
 *   <ul>
 *   <li><code>dim</code> = DIM_LINE</li>
 *   <li><code>locLine</code> : the location of the edge relative to the Line.
 *   Initialized to LOC_UNKNOWN to simplify logic.</li>
 *   </ul>
 * </li>
 * <li>An edge which is <b>Not Part</b> of an input geometry
 * (and thus must be part of the other geometry).
 *   <ul>
 *   <li><code>dim</code> = NOT_PART</li>
 *   </ul>
 * </li>
 * </ul>
 * Note that:
 * <ul>
 * <li>an edge cannot be both a Collapse edge and a Line edge in the same input geometry,
 * because input geometries must be homogeneous in dimension.
 * <li>an edge may be an Boundary edge in one input geometry
 * and a Line or Collapse edge in the other input.
 * </ul>
 *
 * @author Martin Davis
 */
class OverlayLabel {

    private static final char SYM_UNKNOWN = '#';

    private static final char SYM_BOUNDARY = 'B';

    private static final char SYM_COLLAPSE = 'C';

    private static final char SYM_LINE = 'L';

    /**
     * The dimension of an input geometry which is not known
     */
    public static final int DIM_UNKNOWN = -1;

    /**
     * The dimension of an edge which is not part of a specified input geometry.
     */
    public static final int DIM_NOT_PART = DIM_UNKNOWN;

    /**
     * The dimension of an edge which is a line.
     */
    public static final int DIM_LINE = 1;

    /**
     * The dimension for an edge which is part of an input Area geometry boundary.
     */
    public static final int DIM_BOUNDARY = 2;

    /**
     * The dimension for an edge which is a collapsed part of an input Area geometry boundary.
     * A collapsed edge represents two or more line segments which have the same endpoints.
     * They usually are caused by edges in valid polygonal geometries
     * having their endpoints become identical due to precision reduction.
     */
    public static final int DIM_COLLAPSE = 3;

    /**
     * Indicates that the location is currently unknown
     */
    public static int LOC_UNKNOWN = Location.NONE;

    private int aDim = DIM_NOT_PART;

    private boolean aIsHole = false;

    private int aLocLeft = LOC_UNKNOWN;

    private int aLocRight = LOC_UNKNOWN;

    private int aLocLine = LOC_UNKNOWN;

    private int bDim = DIM_NOT_PART;

    private boolean bIsHole = false;

    private int bLocLeft = LOC_UNKNOWN;

    private int bLocRight = LOC_UNKNOWN;

    private int bLocLine = LOC_UNKNOWN;

    /**
     * Creates a label for an Area edge.
     *
     * @param index the input index of the parent geometry
     * @param locLeft the location of the left side of the edge
     * @param locRight the location of the right side of the edge
     * @param isHole whether the edge role is a hole or a shell
     */
    public OverlayLabel(int index, int locLeft, int locRight, boolean isHole) {
        initBoundary(index, locLeft, locRight, isHole);
    }

    /**
     * Creates a label for a Line edge.
     *
     * @param index the input index of the parent geometry
     */
    public OverlayLabel(int index) {
        initLine(index);
    }

    /**
     * Creates an uninitialized label.
     */
    public OverlayLabel() {
    }

    /**
     * Creates a label which is a copy of another label.
     *
     * @param lbl
     */
    public OverlayLabel(OverlayLabel lbl) {
        this.aLocLeft = lbl.aLocLeft;
        this.aLocRight = lbl.aLocRight;
        this.aLocLine = lbl.aLocLine;
        this.aDim = lbl.aDim;
        this.aIsHole = lbl.aIsHole;
        this.bLocLeft = lbl.bLocLeft;
        this.bLocRight = lbl.bLocRight;
        this.bLocLine = lbl.bLocLine;
        this.bDim = lbl.bDim;
        this.bIsHole = lbl.bIsHole;
    }

    public int dimension(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initBoundary(int index, int locLeft, int locRight, boolean isHole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initCollapse(int index, boolean isHole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initLine(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initNotPart(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocationLine(int index, int loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocationAll(int index, int loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocationCollapse(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLine(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLinear(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isKnown(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotPart(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundaryEither() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundaryBoth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundaryCollapse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundaryTouch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundary(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoundarySingleton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLineLocationUnknown(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLineInArea(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHole(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCollapse(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteriorCollapse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCollapseAndNotPartInterior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLineLocation(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLineInterior(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLocation(int index, int position, boolean isForward) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLocationBoundaryOrLine(int index, int position, boolean isForward) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLocation(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSides(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OverlayLabel copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(boolean isForward) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String locationString(int index, boolean isForward) {
        StringBuilder buf = new StringBuilder();
        if (isBoundary(index)) {
            buf.append(Location.toLocationSymbol(getLocation(index, Position.LEFT, isForward)));
            buf.append(Location.toLocationSymbol(getLocation(index, Position.RIGHT, isForward)));
        } else {
            // is a linear edge
            buf.append(Location.toLocationSymbol(index == 0 ? aLocLine : bLocLine));
        }
        if (isKnown(index))
            buf.append(dimensionSymbol(index == 0 ? aDim : bDim));
        if (isCollapse(index)) {
            buf.append(ringRoleSymbol(index == 0 ? aIsHole : bIsHole));
        }
        return buf.toString();
    }

    public static char ringRoleSymbol(boolean isHole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static char dimensionSymbol(int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
