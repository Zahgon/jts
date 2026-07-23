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

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jtstest.function.AffineTransformationFunctions;
import org.locationtech.jtstest.function.BoundaryFunctions;
import org.locationtech.jtstest.function.BufferByUnionFunctions;
import org.locationtech.jtstest.function.BufferFunctions;
import org.locationtech.jtstest.function.ConstructionFunctions;
import org.locationtech.jtstest.function.ConversionFunctions;
import org.locationtech.jtstest.function.CoverageFunctions;
import org.locationtech.jtstest.function.CreateFractalShapeFunctions;
import org.locationtech.jtstest.function.CreateRandomShapeFunctions;
import org.locationtech.jtstest.function.CreateShapeFunctions;
import org.locationtech.jtstest.function.DiffFunctions;
import org.locationtech.jtstest.function.DissolveFunctions;
import org.locationtech.jtstest.function.DistanceFunctions;
import org.locationtech.jtstest.function.DoubleKeyMap;
import org.locationtech.jtstest.function.EditFunctions;
import org.locationtech.jtstest.function.GeometryFunctions;
import org.locationtech.jtstest.function.HullFunctions;
import org.locationtech.jtstest.function.JTSFunctions;
import org.locationtech.jtstest.function.LineHandlingFunctions;
import org.locationtech.jtstest.function.LineSegmentFunctions;
import org.locationtech.jtstest.function.LinearReferencingFunctions;
import org.locationtech.jtstest.function.NodingFunctions;
import org.locationtech.jtstest.function.OffsetCurveFunctions;
import org.locationtech.jtstest.function.OrientationFPFunctions;
import org.locationtech.jtstest.function.OrientationFunctions;
import org.locationtech.jtstest.function.OverlayFunctions;
import org.locationtech.jtstest.function.OverlayNGFunctions;
import org.locationtech.jtstest.function.OverlayNGOptFunctions;
import org.locationtech.jtstest.function.OverlayNGRobustFunctions;
import org.locationtech.jtstest.function.OverlayNGSRFunctions;
import org.locationtech.jtstest.function.OverlayNGSnappingFunctions;
import org.locationtech.jtstest.function.OverlayNGStrictFunctions;
import org.locationtech.jtstest.function.OverlayNGTestFunctions;
import org.locationtech.jtstest.function.OverlayNoSnapFunctions;
import org.locationtech.jtstest.function.PointLocationFunctions;
import org.locationtech.jtstest.function.PolygonOverlayFunctions;
import org.locationtech.jtstest.function.PolygonizeFunctions;
import org.locationtech.jtstest.function.PrecisionFunctions;
import org.locationtech.jtstest.function.PreparedGeometryFunctions;
import org.locationtech.jtstest.function.SelectionFunctions;
import org.locationtech.jtstest.function.SelectionNGFunctions;
import org.locationtech.jtstest.function.SimplificationFunctions;
import org.locationtech.jtstest.function.SnappingFunctions;
import org.locationtech.jtstest.function.SortingFunctions;
import org.locationtech.jtstest.function.SpatialIndexFunctions;
import org.locationtech.jtstest.function.SpatialPredicateFunctions;
import org.locationtech.jtstest.function.SpatialPredicateNGFunctions;
import org.locationtech.jtstest.function.TriangleFunctions;
import org.locationtech.jtstest.function.TriangulatePolyFunctions;
import org.locationtech.jtstest.function.TriangulationFunctions;
import org.locationtech.jtstest.function.UserDataFunctions;
import org.locationtech.jtstest.function.ValidationFunctions;
import org.locationtech.jtstest.function.WriterFunctions;

/**
 * A registry to manage a collection of {@link GeometryFunction}s.
 *
 * @author Martin Davis
 */
public class GeometryFunctionRegistry {

    public static GeometryFunctionRegistry createTestBuilderRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String functionDescriptionHTML(GeometryFunction func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<GeometryFunction> functions = new ArrayList<GeometryFunction>();

    private Map<String, GeometryFunction> sortedFunctions = new TreeMap<String, GeometryFunction>();

    private DoubleKeyMap categorizedFunctions = new DoubleKeyMap();

    private DoubleKeyMap categorizedGeometryFunctions = new DoubleKeyMap();

    private DoubleKeyMap categorizedScalarFunctions = new DoubleKeyMap();

    public GeometryFunctionRegistry() {
    }

    public GeometryFunctionRegistry(Class<?> clz) {
        add(clz);
    }

    public List<GeometryFunction> getFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GeometryFunction> getGeometryFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasGeometryResult(GeometryFunction func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GeometryFunction> getScalarFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public void add(Class<?> geomFuncClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(String geomFuncClassname) throws ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Collection<StaticMethodGeometryFunction> funcs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<StaticMethodGeometryFunction> createFunctions(Class<?> functionClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isGeometryFunction(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(GeometryFunction func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DoubleKeyMap getCategorizedGeometryFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DoubleKeyMap getCategorizedScalarFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<?> getCategories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<?> getFunctions(String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
		int index = functions.indexOf(func);
		if (index == -1) {
			sortedFunctions.put(func.getName(), func);
		}
		else {
			functions.set(index, func);
		}	
	}
	*/
    public GeometryFunction find(String name, Class<Object>[] paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFunction find(String name, int argCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFunction find(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFunction find(String category, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
