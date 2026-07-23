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
package org.locationtech.jtstest.test;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTReader;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.util.Assert;

/**
 * @version 1.7
 */
public class TestCase implements Testable {

    private PrecisionModel pm = new PrecisionModel();

    private WKTWriter wktWriter = new WKTWriter();

    protected String name, description, expectedIM;

    protected boolean isRun = false;

    protected boolean failed = false;

    //protected boolean passed = false;
    protected String failedMsg = "";

    private Geometry expectedConvexHull = null;

    private Geometry expectedBoundary = null;

    private Geometry expectedIntersection = null;

    private Geometry expectedUnion = null;

    private Geometry expectedDifference = null;

    private Geometry expectedSymDifference = null;

    //private Geometry expectedCentroid = null;
    private IntersectionMatrix im;

    private Geometry[] geom = new Geometry[2];

    private String wkta;

    private String wktb;

    public TestCase() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public TestCase(String name) {
        this(name, null, null, null, null, null, null, null, null, null);
    }

    public TestCase(String name, String description, String wkta, String wktb, String expectedIM) {
        this(name, description, wkta, wktb, expectedIM, null, null, null, null, null);
    }

    public TestCase(String name, String description, String wkta, String wktb, String expectedIM, String expectedConvexHull, String expectedIntersection, String expectedUnion, String expectedDifference, String expectedSymDifference) {
        this(name, description, wkta, wktb, expectedIM, expectedConvexHull, expectedIntersection, expectedUnion, expectedDifference, expectedSymDifference, null);
    }

    public TestCase(String name, String description, String wkta, String wktb, String expectedIM, String expectedConvexHull, String expectedIntersection, String expectedUnion, String expectedDifference, String expectedSymDifference, String expectedBoundary) {
        try {
            init(name, description, wkta, wktb, expectedIM, toNullOrGeometry(expectedConvexHull), toNullOrGeometry(expectedIntersection), toNullOrGeometry(expectedUnion), toNullOrGeometry(expectedDifference), toNullOrGeometry(expectedSymDifference), toNullOrGeometry(expectedBoundary));
        } catch (ParseException e) {
            Assert.shouldNeverReachHere();
        }
    }

    public TestCase(TestCase tc) {
        init(tc.name, tc.description, tc.getWellKnownText(0), tc.getWellKnownText(1), tc.expectedIM, tc.getExpectedConvexHull(), tc.getExpectedIntersection(), tc.getExpectedUnion(), tc.getExpectedDifference(), tc.getExpectedSymDifference(), tc.getExpectedBoundary());
    }

    public void setGeometry(int index, Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase setPrecisionModel(PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIntersectionMatrix(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedIntersectionMatrix(String expectedIntersectionMatrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase setExpectedRelateMatrix(String expectedIntersectionMatrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase setTestName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedConvexHull(Geometry expectedConvexHull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedBoundary(Geometry expectedBoundary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedIntersection(Geometry expectedIntersection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedUnion(Geometry expectedUnion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedDifference(Geometry expectedDifference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedSymDifference(Geometry expectedSymDifference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase setExpectedIntersection(String wkt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase setExpectedBoundary(String wkt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase setA(String wkta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase setB(String wktb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntersectionMatrix getIntersectionMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExpectedIntersectionMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFailedMsg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPassed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRun() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWellKnownText(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getExpectedConvexHull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getExpectedBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getExpectedIntersection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getExpectedUnion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getExpectedDifference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getExpectedSymDifference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry[] getGeometries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void runTest() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initGeometry() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void init(String name, String description, String wkta, String wktb, String expectedIM, Geometry expectedConvexHull, Geometry expectedIntersection, Geometry expectedUnion, Geometry expectedDifference, Geometry expectedSymDifference, Geometry expectedBoundary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    IntersectionMatrix relate(Geometry a, Geometry b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void assertEquals(Object o1, Object o2, String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void assertEqualsExact(Geometry g1, Geometry g2, String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void assertTrue(boolean val, String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry toNullOrGeometry(String wellKnownText) throws ParseException {
        if (wellKnownText == null) {
            return null;
        }
        GeometryFactory fact = new GeometryFactory(pm, 0);
        WKTReader wktRdr = new WKTReader(fact);
        return wktRdr.read(wellKnownText);
    }
}
