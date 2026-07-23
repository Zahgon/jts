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
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.jts.geom.CoordinateArrays;

/**
 * Dissolves a noded collection of {@link SegmentString}s to produce
 * a set of merged linework with unique segments.
 * A custom {@link SegmentStringMerger} merging strategy
 * can be supplied.
 * This strategy will be called when two identical (up to orientation)
 * strings are dissolved together.
 * The default merging strategy is simply to discard one of the merged strings.
 * <p>
 * A common use for this class is to merge noded edges
 * while preserving topological labelling.
 * This requires a custom merging strategy to be supplied
 * to merge the topology labels appropriately.
 *
 * @version 1.7
 * @see SegmentStringMerger
 */
public class SegmentStringDissolver {

    /**
     * A merging strategy which can be used to update the context data of {@link SegmentString}s
     * which are merged during the dissolve process.
     *
     * @author mbdavis
     */
    public interface SegmentStringMerger {

        /**
         * Updates the context data of a SegmentString
         * when an identical (up to orientation) one is found during dissolving.
         *
         * @param mergeTarget the segment string to update
         * @param ssToMerge the segment string being dissolved
         * @param isSameOrientation <code>true</code> if the strings are in the same direction,
         * <code>false</code> if they are opposite
         */
        void merge(SegmentString mergeTarget, SegmentString ssToMerge, boolean isSameOrientation);
    }

    private SegmentStringMerger merger;

    private Map ocaMap = new TreeMap();

    // testing only
    //private List testAddedSS = new ArrayList();
    /**
     * Creates a dissolver with a user-defined merge strategy.
     *
     * @param merger the merging strategy to use
     */
    public SegmentStringDissolver(SegmentStringMerger merger) {
        this.merger = merger;
    }

    /**
     * Creates a dissolver with the default merging strategy.
     */
    public SegmentStringDissolver() {
        this(null);
    }

    public void dissolve(Collection segStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void add(OrientedCoordinateArray oca, SegmentString segString) {
        ocaMap.put(oca, segString);
        //testAddedSS.add(oca);
    }

    public void dissolve(SegmentString segString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SegmentString findMatching(OrientedCoordinateArray oca, SegmentString segString) {
        SegmentString matchSS = (SegmentString) ocaMap.get(oca);
        /*
    boolean hasBeenAdded = checkAdded(oca);
    if (matchSS == null && hasBeenAdded) {
      System.out.println("added!");
    }
    */
        return matchSS;
    }

    /*

  private boolean checkAdded(OrientedCoordinateArray oca)
  {
    for (Iterator i = testAddedSS.iterator(); i.hasNext(); ) {
      OrientedCoordinateArray addedOCA = (OrientedCoordinateArray) i.next();
      if (oca.compareTo(addedOCA) == 0)
        return true;
    }
    return false;
  }
*/
    public Collection getDissolved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
