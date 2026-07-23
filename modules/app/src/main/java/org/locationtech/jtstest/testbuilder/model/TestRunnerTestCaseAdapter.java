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
package org.locationtech.jtstest.testbuilder.model;

import java.util.Arrays;
import java.util.Iterator;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.util.Assert;
import org.locationtech.jtstest.geomop.GeometryMethodOperation;
import org.locationtech.jtstest.test.Testable;
import org.locationtech.jtstest.testrunner.BooleanResult;
import org.locationtech.jtstest.testrunner.GeometryResult;
import org.locationtech.jtstest.testrunner.Result;
import org.locationtech.jtstest.testrunner.SimpleReportWriter;
import org.locationtech.jtstest.testrunner.Test;
import org.locationtech.jtstest.testrunner.TestCase;

/**
 * @version 1.7
 */
public class TestRunnerTestCaseAdapter implements Testable {

    private TestCase testCase;

    private boolean ranAtLeastOnce = false;

    private WKTWriter wktWriter = new WKTWriter();

    public TestRunnerTestCaseAdapter(org.locationtech.jtstest.testrunner.TestCase testCase) {
        this.testCase = testCase;
    }

    public void setGeometry(int index, Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIntersectionMatrix(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpectedIntersectionMatrix(String expectedIntersectionMatrix) {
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

    public void setExpectedCentroid(Geometry expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFailedMsg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntersectionMatrix getIntersectionMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPassed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWellKnownText(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestCase getTestRunnerTestCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExpectedIntersectionMatrix() {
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

    public void runTest() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initGeometry() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry toGeometry(Test test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setExpectedSpatialFunction(String opName, Geometry expectedGeometry) {
        if (expectedGeometry == null) {
            getOrCreateABTest(opName).getTestCase().remove(getOrCreateABTest(opName));
            return;
        }
        getOrCreateABTest(opName).setResult(new GeometryResult(expectedGeometry));
    }

    private Test getOrCreateABTest(String opName) {
        Test testToReturn = getABTest(opName);
        if (testToReturn == null) {
            testToReturn = new Test(testCase, maxTestIndex(testCase) + 1, null, opName, "A", Arrays.asList(new String[] { "B" }), getDefaultResult(opName), 0);
            testCase.add(testToReturn);
        }
        return testToReturn;
    }

    private Result getDefaultResult(String opName) {
        if (GeometryMethodOperation.isBooleanFunction(opName)) {
            return new BooleanResult(true);
        }
        if (GeometryMethodOperation.isGeometryFunction(opName)) {
            return new GeometryResult(new GeometryFactory(testCase.getTestRun().getPrecisionModel(), 0).createGeometryCollection(null));
        }
        Assert.shouldNeverReachHere();
        return null;
    }

    private Test getABTest(String opName) {
        Assert.isTrue(GeometryMethodOperation.isBooleanFunction(opName) || GeometryMethodOperation.isGeometryFunction(opName));
        for (Iterator i = testCase.getTests().iterator(); i.hasNext(); ) {
            Test test = (Test) i.next();
            if (test.getOperation().equalsIgnoreCase(opName) && ((!opName.equalsIgnoreCase("relate")) || test.getExpectedResult().equals(new BooleanResult(true))) && (test.getGeometryIndex().equalsIgnoreCase("A")) && ((test.getArgumentCount() == 0) || (test.getArgument(0) != null && (test.getArgument(0).equalsIgnoreCase("B"))))) {
                return test;
            }
        }
        return null;
    }

    private int maxTestIndex(TestCase testCase) {
        int maxTestIndex = -1;
        for (Iterator i = testCase.getTests().iterator(); i.hasNext(); ) {
            Test test = (Test) i.next();
            maxTestIndex = Math.max(maxTestIndex, test.getTestIndex());
        }
        return maxTestIndex;
    }
}
