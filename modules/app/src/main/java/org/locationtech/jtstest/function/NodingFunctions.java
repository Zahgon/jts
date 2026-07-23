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
package org.locationtech.jtstest.function;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import org.locationtech.jts.algorithm.LineIntersector;
import org.locationtech.jts.algorithm.RobustLineIntersector;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.noding.FastNodingValidator;
import org.locationtech.jts.noding.IntersectionAdder;
import org.locationtech.jts.noding.MCIndexNoder;
import org.locationtech.jts.noding.NodedSegmentString;
import org.locationtech.jts.noding.Noder;
import org.locationtech.jts.noding.NodingIntersectionFinder;
import org.locationtech.jts.noding.SegmentStringUtil;
import org.locationtech.jts.noding.snap.SnappingNoder;
import org.locationtech.jts.noding.snapround.SnapRoundingNoder;
import org.locationtech.jtstest.geomfunction.Metadata;

public class NodingFunctions {

    public static boolean isNodingValid(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSegmentNodingValid(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry findOneNode(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Finds intersection points between linestrings")
    public static Geometry findNodes(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Coordinate[] dedup(List<Coordinate> ptsList) {
        List<Coordinate> ptsNoDup = new ArrayList<>(new HashSet<>(ptsList));
        Coordinate[] pts = CoordinateArrays.toCoordinateArray(ptsNoDup);
        return pts;
    }

    @Metadata(description = "Finds interior intersection points between segments")
    public static Geometry findInteriorNodes(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int intersectionCount(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int interiorIntersectionCount(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void processNodes(Geometry geom, NodingIntersectionFinder intFinder) {
        Noder noder = new MCIndexNoder(intFinder);
        noder.computeNodes(SegmentStringUtil.extractBasicSegmentStrings(geom));
    }

    public static Geometry MCIndexNodingWithPrecision(Geometry geom, @Metadata(isRequired = false) Geometry geom2, @Metadata(title = "Precision Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry MCIndexNoding(Geometry geom, @Metadata(isRequired = false) Geometry geom2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Metadata(description = "Nodes input using the SnappingNoder")
    public static Geometry snappingNoder(Geometry geom, @Metadata(isRequired = false) Geometry geom2, @Metadata(title = "Snap distance") double snapDistance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<NodedSegmentString> extractNodedSegmentStrings(Geometry geom1, Geometry geom2) {
        @SuppressWarnings("unchecked")
        List<NodedSegmentString> segs = SegmentStringUtil.extractNodedSegmentStrings(geom1);
        if (geom2 != null) {
            @SuppressWarnings("unchecked")
            List<NodedSegmentString> segs2 = SegmentStringUtil.extractNodedSegmentStrings(geom2);
            segs.addAll(segs2);
        }
        return segs;
    }

    @Metadata(description = "Nodes input using the SnapRoundingNoder")
    public static Geometry snapRoundingNoder(Geometry geom, @Metadata(isRequired = false) Geometry geom2, @Metadata(title = "Precision Scale") double scaleFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
