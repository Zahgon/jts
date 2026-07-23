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
package org.locationtech.jts.noding;

import java.util.Collection;
import java.util.List;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.io.WKTWriter;

/**
 * Validates that a collection of {@link SegmentString}s is correctly noded.
 * Indexing is used to improve performance.
 * By default validation stops after a single
 * non-noded intersection is detected.
 * Alternatively, it can be requested to detect all intersections
 * by using {@link #setFindAllIntersections(boolean)}.
 * <p>
 * The validator does not check for topology collapse situations
 * (e.g. where two segment strings are fully co-incident).
 * <p>
 * The validator checks for the following situations which indicated incorrect noding:
 * <ul>
 * <li>Proper intersections between segments (i.e. the intersection is interior to both segments)
 * <li>Intersections at an interior vertex (i.e. with an endpoint or another interior vertex)
 * </ul>
 * <p>
 * The client may either test the {@link #isValid()} condition,
 * or request that a suitable {@link TopologyException} be thrown.
 *
 * @version 1.7
 *
 * @see NodingIntersectionFinder
 */
public class FastNodingValidator {

    public static List computeIntersections(Collection segStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LineIntersector li = new RobustLineIntersector();

    private Collection segStrings;

    private boolean findAllIntersections = false;

    private NodingIntersectionFinder segInt = null;

    private boolean isValid = true;

    /**
     * Creates a new noding validator for a given set of linework.
     *
     * @param segStrings a collection of {@link SegmentString}s
     */
    public FastNodingValidator(Collection segStrings) {
        this.segStrings = segStrings;
    }

    public void setFindAllIntersections(boolean findAllIntersections) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getIntersections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErrorMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void execute() {
        if (segInt != null)
            return;
        checkInteriorIntersections();
    }

    private void checkInteriorIntersections() {
        /**
         * MD - It may even be reliable to simply check whether
         * end segments (of SegmentStrings) have an interior intersection,
         * since noding should have split any true interior intersections already.
         */
        isValid = true;
        segInt = new NodingIntersectionFinder(li);
        segInt.setFindAllIntersections(findAllIntersections);
        MCIndexNoder noder = new MCIndexNoder();
        noder.setSegmentIntersector(segInt);
        noder.computeNodes(segStrings);
        if (segInt.hasIntersection()) {
            isValid = false;
            return;
        }
    }
}
