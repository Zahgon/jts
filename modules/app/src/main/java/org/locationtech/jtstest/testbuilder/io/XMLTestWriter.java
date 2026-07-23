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
package org.locationtech.jtstest.testbuilder.io;

import java.io.File;
import java.util.Iterator;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.Lineal;
import org.locationtech.jts.geom.Polygonal;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.Puntal;
import org.locationtech.jts.io.WKBWriter;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.util.Assert;
import org.locationtech.jtstest.test.TestCase;
import org.locationtech.jtstest.test.TestCaseList;
import org.locationtech.jtstest.test.Testable;
import org.locationtech.jtstest.testbuilder.model.TestCaseEdit;
import org.locationtech.jtstest.testbuilder.model.TestRunnerTestCaseAdapter;
import org.locationtech.jtstest.util.StringUtil;

/**
 * @version 1.7
 */
public class XMLTestWriter {

    public static String toXML(PrecisionModel precisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private WKTWriter wktWriter = new WKTWriter();

    private WKBWriter wkbWriter = new WKBWriter();

    public XMLTestWriter() {
    }

    public String getTestXML(Geometry geometry, String opName, String[] arguments, boolean useWKT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isGdbcTestCase(TestCase testCase) {
        if (testCase.getName() == null || testCase.getDescription() == null) {
            return false;
        }
        if (testCase.getName().equalsIgnoreCase(testCase.getDescription())) {
            return false;
        }
        int nameColonIndex = testCase.getName().indexOf(":");
        int descriptionColonIndex = testCase.getDescription().indexOf(":");
        if (nameColonIndex == -1 || descriptionColonIndex == -1) {
            return false;
        }
        if (nameColonIndex != descriptionColonIndex) {
            return false;
        }
        return true;
    }

    public String getDescriptionForXmlFromGdbcTestCase(TestCase testCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescriptionForXml(Testable testCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getGeometryArgPairCode(Geometry geom0, Geometry geom1) {
        return getGeometryCode(geom0) + "/" + getGeometryCode(geom1);
    }

    private static String getGeometryCode(Geometry geom) {
        String dimCode = "";
        if (geom instanceof Puntal)
            dimCode = "P";
        if (geom instanceof Lineal)
            dimCode = "L";
        if (geom instanceof Polygonal)
            dimCode = "L";
        if (geom instanceof GeometryCollection)
            return "m" + dimCode;
        return dimCode;
    }

    public String getTestXML(TestRunnerTestCaseAdapter adapter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTestXML(Testable testCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTestXML(Testable testCase, boolean useWKT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getWKTorWKB(Geometry g, boolean useWKT) {
        if (useWKT)
            return wktWriter.writeFormatted(g);
        return WKBWriter.toHex(wkbWriter.write(g));
    }

    public String getTestXML(TestCaseList tcList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRunXml(TestCaseList tcList, PrecisionModel precModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRunDescription(TestCaseList l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRunWorkspace(TestCaseList l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
