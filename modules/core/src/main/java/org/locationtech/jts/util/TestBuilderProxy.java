/*
 * Copyright (c) 2019 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.util;

import java.awt.Color;
import java.lang.reflect.Method;
import org.locationtech.jts.geom.Geometry;

/**
 * A proxy to call TestBuilder functions.
 * If the code is not being run in the context of the
 * TestBuilder, functions act as a no-op.
 * <p>
 * It is recommended that functions only be inserted into
 * code temporarily (i.e. in a development environment).
 * <p>
 * This class is experimental, and
 * is not recommended for production use.
 *
 * @author Martin Davis
 */
public class TestBuilderProxy {

    private static final String CLASS_FUNCTIONS_UTIL = "org.locationtech.jtstest.function.FunctionsUtil";

    private static Class<?> tbClass;

    private static Method methodShowIndicator;

    private static Method methodShowIndicatorLine;

    private static void init() {
        if (tbClass != null)
            return;
        try {
            tbClass = TestBuilderProxy.class.getClassLoader().loadClass(CLASS_FUNCTIONS_UTIL);
            methodShowIndicator = tbClass.getMethod("showIndicator", Geometry.class);
            methodShowIndicatorLine = tbClass.getMethod("showIndicator", Geometry.class, Color.class);
        } catch (Exception ex) {
            // Fail silently to avoid unexpected output in production
            //System.err.println("TestBuilderProxy: Can't init");
        }
    }

    public static boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void showIndicator(Geometry geom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void showIndicator(Geometry geom, Color lineClr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
