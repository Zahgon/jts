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
package org.locationtech.jtstest.geomfunction;

import java.util.Arrays;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.util.ClassUtil;

/**
 * A base for implementations of
 * {@link GeometryFunction} which provides most
 * of the required structure.
 * Extenders must supply the behaviour for the
 * actual function invocation.
 *
 * @author Martin Davis
 */
public abstract class BaseGeometryFunction implements GeometryFunction, Comparable {

    public static boolean isBinaryGeomFunction(GeometryFunction func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int firstScalarParamIndex(GeometryFunction func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String category = null;

    protected String name;

    protected String description;

    protected String[] parameterNames;

    protected Class[] parameterTypes;

    protected Class returnType;

    protected boolean isRequiredB = true;

    public BaseGeometryFunction(String category, String name, String[] parameterNames, Class[] parameterTypes, Class returnType) {
        this.category = category;
        this.name = name;
        this.parameterNames = parameterNames;
        this.parameterTypes = parameterTypes;
        this.returnType = returnType;
    }

    public BaseGeometryFunction(String category, String name, String description, String[] parameterNames, Class[] parameterTypes, Class returnType) {
        this.category = category;
        this.name = name;
        this.description = description;
        this.parameterNames = parameterNames;
        this.parameterTypes = parameterTypes;
        this.returnType = returnType;
    }

    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getParameterNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class[] getParameterTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class getReturnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRequiredB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Double getDoubleOrNull(Object[] args, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Integer getIntegerOrNull(Object[] args, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Object invoke(Geometry geom, Object[] args);

    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* (non-Javadoc)
   * @see java.lang.Object#hashCode()
   */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int compareTo(Class c1, Class c2) {
        return c1.getName().compareTo(c2.getName());
    }
}
