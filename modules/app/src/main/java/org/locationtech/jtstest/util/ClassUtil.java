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
package org.locationtech.jtstest.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.locationtech.jts.geom.Geometry;

public class ClassUtil {

    public static String getClassname(Class clz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] getStringArrayClassField(Class clz, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getStringClassField(Class clz, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object dynamicCall(String clzName, String methodName, Class[] methodParamTypes, Object[] methodArgs) throws ClassNotFoundException, SecurityException, NoSuchMethodException, IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumber(Class clz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double toDouble(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDouble(Class clz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isGeometry(Class<?> clz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
