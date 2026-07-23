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

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jtstest.test.TestCase;
import org.locationtech.jtstest.test.Testable;

/**
 * @version 1.7
 */
public class TestCaseEdit implements Testable {

    private Geometry[] geom = new Geometry[2];

    private Testable testable;

    private String opName = "";

    private Geometry resultGeom = null;

    public TestCaseEdit(PrecisionModel pm) {
        TestCase testCase = new TestCase();
        testCase.setPrecisionModel(pm);
        testable = testCase;
    }

    public TestCaseEdit(Testable tc) throws ParseException {
        this.testable = tc;
        testable.initGeometry();
        setGeometry(0, testable.getGeometry(0));
        setGeometry(1, testable.getGeometry(1));
    }

    public TestCaseEdit(TestCaseEdit tce) {
        this.testable = new TestCase();
        setGeometry(0, tce.getGeometry(0));
        setGeometry(1, tce.getGeometry(1));
    }

    public TestCaseEdit(Geometry[] geom) {
        this.testable = new TestCase();
        setGeometry(0, geom[0]);
        setGeometry(1, geom[1]);
    }

    public TestCaseEdit(Geometry[] geom, String name) {
        this.testable = new TestCase();
        setGeometry(0, geom[0]);
        setGeometry(1, geom[1]);
        testable.setName(name);
    }

    private static Geometry cloneGeometry(Geometry geom) {
        if (geom == null)
            return null;
        return (Geometry) geom.clone();
    }

    public void setGeometry(int i, Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResult(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOpName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOpName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Testable getTestable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntersectionMatrix getIntersectionMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIntersectionMatrix(IntersectionMatrix im) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWellKnownText(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initGeometry() throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry[] getGeometries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntersectionMatrix getIM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void runRelate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
