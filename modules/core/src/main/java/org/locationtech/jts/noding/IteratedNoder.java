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
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.TopologyException;

/**
 * Nodes a set of {@link NodedSegmentString}s completely.
 * The set of segment strings is fully noded;
 * i.e. noding is repeated until no further
 * intersections are detected.
 * <p>
 * Iterated noding using a FLOATING precision model is not guaranteed to converge,
 * due to roundoff error.
 * This problem is detected and an exception is thrown.
 * Clients can choose to rerun the noding using a lower precision model.
 *
 * @version 1.7
 */
public class IteratedNoder implements Noder {

    public static final int MAX_ITER = 5;

    private PrecisionModel pm;

    private LineIntersector li;

    private Collection nodedSegStrings;

    private int maxIter = MAX_ITER;

    public IteratedNoder(PrecisionModel pm) {
        li = new RobustLineIntersector();
        this.pm = pm;
        li.setPrecisionModel(pm);
    }

    public void setMaximumIterations(int maxIter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection getNodedSubstrings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeNodes(Collection segStrings) throws TopologyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Node the input segment strings once
     * and create the split edges between the nodes
     */
    private void node(Collection segStrings, int[] numInteriorIntersections) {
        IntersectionAdder si = new IntersectionAdder(li);
        MCIndexNoder noder = new MCIndexNoder();
        noder.setSegmentIntersector(si);
        noder.computeNodes(segStrings);
        nodedSegStrings = noder.getNodedSubstrings();
        numInteriorIntersections[0] = si.numInteriorIntersections;
        //System.out.println("# intersection tests: " + si.numTests);
    }
}
