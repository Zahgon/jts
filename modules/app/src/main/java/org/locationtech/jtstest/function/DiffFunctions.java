/*
 * Copyright (c) 2019 Martin Davis, and others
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateList;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineSegment;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.util.LinearComponentExtracter;

public class DiffFunctions {

    public static GeometryCollection diffVerticesBoth(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MultiPoint diffVertices(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryCollection diffSegments(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryCollection diffSegmentsBoth(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryCollection duplicateSegments(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeometryCollection singleSegments(Geometry a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static MultiLineString dupSegments(List<LineSegment> segs, GeometryFactory factory) {
        Set<LineSegment> segsAll = new HashSet<LineSegment>();
        List<LineSegment> segsDup = new ArrayList<LineSegment>();
        for (LineSegment seg : segs) {
            if (segsAll.contains(seg)) {
                segsDup.add(seg);
            } else {
                segsAll.add(seg);
            }
        }
        return toMultiLineString(segsDup, factory);
    }

    private static Map<LineSegment, Integer> countSegments(List<LineSegment> segs, GeometryFactory factory) {
        Map<LineSegment, Integer> segsAll = new HashMap<LineSegment, Integer>();
        for (LineSegment seg : segs) {
            int count = 1;
            if (segsAll.containsKey(seg)) {
                count = 1 + segsAll.get(seg);
            }
            segsAll.put(seg, count);
        }
        return segsAll;
    }

    private static MultiLineString diffSegments(List<LineSegment> segsA, List<LineSegment> segsB, GeometryFactory factory) {
        Set<LineSegment> segs = new HashSet<LineSegment>();
        segs.addAll(segsB);
        List<LineSegment> segsDiffA = new ArrayList<LineSegment>();
        for (LineSegment seg : segsA) {
            if (!segs.contains(seg)) {
                segsDiffA.add(seg);
            }
        }
        return toMultiLineString(segsDiffA, factory);
    }

    private static MultiLineString toMultiLineString(List<LineSegment> segs, GeometryFactory factory) {
        LineString[] lines = new LineString[segs.size()];
        int i = 0;
        for (LineSegment seg : segs) {
            lines[i++] = seg.toGeometry(factory);
        }
        return factory.createMultiLineString(lines);
    }

    private static List<LineSegment> extractSegmentsNorm(Geometry geom) {
        List<LineSegment> segs = new ArrayList<LineSegment>();
        List<LineString> lines = LinearComponentExtracter.getLines(geom);
        for (LineString line : lines) {
            Coordinate[] pts = line.getCoordinates();
            for (int i = 0; i < pts.length - 1; i++) {
                LineSegment seg = new LineSegment(pts[i], pts[i + 1]);
                seg.normalize();
                segs.add(seg);
            }
        }
        return segs;
    }
}
