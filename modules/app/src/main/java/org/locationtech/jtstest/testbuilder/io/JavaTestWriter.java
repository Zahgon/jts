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

import java.util.List;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jtstest.test.Testable;
import org.locationtech.jtstest.testbuilder.model.TestBuilderModel;
import org.locationtech.jtstest.util.StringUtil;

/**
 * @version 1.7
 */
public class JavaTestWriter {

    public static String getRunJava(String className, TestBuilderModel tbModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getTestJava(List testCases) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private WKTWriter writer = new WKTWriter();

    public JavaTestWriter() {
    }

    public String write(Testable testable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String write(Geometry geometry) {
        if (geometry == null) {
            return "null";
        }
        return "\"" + writer.write(geometry) + "\"";
    }
}
