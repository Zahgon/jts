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
package org.locationtech.jts.operation.overlayng;

import java.util.Collection;
import java.util.List;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.geomgraph.Label;
import org.locationtech.jts.noding.MCIndexNoder;
import org.locationtech.jts.noding.Noder;
import org.locationtech.jts.noding.snap.SnappingNoder;
import org.locationtech.jts.noding.snapround.SnapRoundingNoder;
import org.locationtech.jts.operation.overlay.OverlayOp;

/**
 * Computes the geometric overlay of two {@link Geometry}s,
 * using an explicit precision model to allow robust computation.
 * <p>
 * The overlay can be used to determine any of the
 * following set-theoretic operations (boolean combinations) of the geometries:</p>
 * <ul>
 * <li>{@link #INTERSECTION} - all points which lie in both geometries</li>
 * <li>{@link #UNION} - all points which lie in at least one geometry</li>
 * <li>{@link #DIFFERENCE} - all points which lie in the first geometry but not the second</li>
 * <li>{@link #SYMDIFFERENCE} - all points which lie in one geometry but not both</li>
 * </ul>
 * Input geometries may have different dimension.
 * Input collections must be homogeneous (all elements must have the same dimension).
 * Inputs may be <b>simple</b> {@link GeometryCollection}s.
 * A GeometryCollection is simple if it can be flattened into a valid Multi-geometry;
 * i.e. it is homogeneous and does not contain any overlapping Polygons.
 * <p>
 * The precision model used for the computation can be supplied
 * independent of the precision model of the input geometry.
 * The main use for this is to allow using a fixed precision
 * for geometry with a floating precision model.
 * This does two things: ensures robust computation;
 * and forces the output to be validly rounded to the precision model.</p>
 * <p>
 * For fixed precision models noding is performed using a {@link SnapRoundingNoder}.
 * This provides robust computation (as long as precision is limited to
 * around 13 decimal digits).</p>
 * <p>
 * For floating precision an {@link MCIndexNoder} is used.
 * This is not fully robust, so can sometimes result in
 * {@link TopologyException}s being thrown.
 * For robust full-precision overlay see {@link OverlayNGRobust}.</p>
 * <p>
 * A custom {@link Noder} can be supplied.
 * This allows using a more performant noding strategy in specific cases,
 * for instance in {@link CoverageUnion}.</p>
 * <p>
 * <b>Note:</b If a {@link SnappingNoder} is used
 * it is best to specify a fairly small snap tolerance,
 * since the intersection clipping optimization can
 * interact with the snapping to alter the result.</p>
 * <p>
 * Optionally the overlay computation can process using strict mode
 * (via {@link #setStrictMode(boolean)}.
 * In strict mode result semantics are:</p>
 * <ul>
 * <li>Lines and Points resulting from topology collapses are not included in the result</li>
 * <li>Result geometry is homogeneous
 *     for the {@link #INTERSECTION} and {@link #DIFFERENCE} operations.</li>
 * <li>Result geometry is homogeneous
 *     for the {@link #UNION} and {@link #SYMDIFFERENCE} operations
 *     if the inputs have the same dimension</li>
 * </ul>
 * <p>
 * Strict mode has the following benefits:</p>
 * <ul>
 * <li>Results are simpler</li>
 * <li>Overlay operations are chainable
 *     without needing to remove lower-dimension elements</li>
 * </ul>
 * <p>
 * The original JTS overlay semantics corresponds to non-strict mode.</p>
 * <p>
 * If a robustness error occurs, a {@link TopologyException} is thrown.
 * These are usually caused by numerical rounding causing the noding output
 * to not be fully noded.
 * For robust computation with full-precision {@link OverlayNGRobust} can be used.</p>
 *
 * @author mdavis
 *
 * @see OverlayNGRobust
 */
public class OverlayNG {

    /**
     * The code for the Intersection overlay operation.
     */
    public static final int INTERSECTION = OverlayOp.INTERSECTION;

    /**
     * The code for the Union overlay operation.
     */
    public static final int UNION = OverlayOp.UNION;

    /**
     *  The code for the Difference overlay operation.
     */
    public static final int DIFFERENCE = OverlayOp.DIFFERENCE;

    /**
     *  The code for the Symmetric Difference overlay operation.
     */
    public static final int SYMDIFFERENCE = OverlayOp.SYMDIFFERENCE;

    /**
     * The default setting for Strict Mode.
     *
     * The original JTS overlay semantics used non-strict result
     * semantics, including;
     * - An Intersection result can be mixed-dimension,
     *   due to inclusion of intersection components of all dimensions
     * - Results can include lines caused by Area topology collapse
     */
    static final boolean STRICT_MODE_DEFAULT = false;

    static boolean isResultOfOpPoint(OverlayLabel label, int opCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isResultOfOp(int overlayOpCode, int loc0, int loc1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry overlay(Geometry geom0, Geometry geom1, int opCode, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry overlay(Geometry geom0, Geometry geom1, int opCode, PrecisionModel pm, Noder noder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry overlay(Geometry geom0, Geometry geom1, int opCode, Noder noder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Geometry overlay(Geometry geom0, Geometry geom1, int opCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry union(Geometry geom, PrecisionModel pm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Geometry union(Geometry geom, PrecisionModel pm, Noder noder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int opCode;

    private InputGeometry inputGeom;

    private GeometryFactory geomFact;

    private PrecisionModel pm;

    private Noder noder;

    private boolean isStrictMode = STRICT_MODE_DEFAULT;

    private boolean isOptimized = true;

    private boolean isAreaResultOnly = false;

    private boolean isOutputEdges = false;

    private boolean isOutputResultEdges = false;

    private boolean isOutputNodedEdges = false;

    /**
     * Creates an overlay operation on the given geometries,
     * with a defined precision model.
     * The noding strategy is determined by the precision model.
     *
     * @param geom0 the A operand geometry
     * @param geom1 the B operand geometry (may be null)
     * @param pm the precision model to use
     * @param opCode the overlay opcode
     */
    public OverlayNG(Geometry geom0, Geometry geom1, PrecisionModel pm, int opCode) {
        this.pm = pm;
        this.opCode = opCode;
        geomFact = geom0.getFactory();
        inputGeom = new InputGeometry(geom0, geom1);
    }

    /**
     * Creates an overlay operation on the given geometries
     * using the precision model of the geometries.
     * <p>
     * The noder is chosen according to the precision model specified.
     * <ul>
     * <li>For {@link PrecisionModel#FIXED}
     * a snap-rounding noder is used, and the computation is robust.
     * <li>For {@link PrecisionModel#FLOATING}
     * a non-snapping noder is used,
     * and this computation may not be robust.
     * If errors occur a {@link TopologyException} is thrown.
     * </ul>
     *
     * @param geom0 the A operand geometry
     * @param geom1 the B operand geometry (may be null)
     * @param opCode the overlay opcode
     */
    public OverlayNG(Geometry geom0, Geometry geom1, int opCode) {
        this(geom0, geom1, geom0.getFactory().getPrecisionModel(), opCode);
    }

    /**
     * Creates a union of a single geometry with a given precision model.
     *
     * @param geom the geometry
     * @param pm the precision model to use
     */
    OverlayNG(Geometry geom, PrecisionModel pm) {
        this(geom, null, pm, UNION);
    }

    public void setStrictMode(boolean isStrictMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOptimized(boolean isOptimized) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setAreaResultOnly(boolean isAreaResultOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //------ Testing options -------
    public void setOutputEdges(boolean isOutputEdges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutputNodedEdges(boolean isOutputNodedEdges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutputResultEdges(boolean isOutputResultEdges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //---------------------------------
    void setNoder(Noder noder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Geometry computeEdgeOverlay() {
        List<Edge> edges = nodeEdges();
        OverlayGraph graph = buildGraph(edges);
        if (isOutputNodedEdges) {
            return OverlayUtil.toLines(graph, isOutputEdges, geomFact);
        }
        labelGraph(graph);
        //for (OverlayEdge e : graph.getEdges()) {  Debug.println(e);  }
        if (isOutputEdges || isOutputResultEdges) {
            return OverlayUtil.toLines(graph, isOutputEdges, geomFact);
        }
        Geometry result = extractResult(opCode, graph);
        /**
         * Heuristic check on result area.
         * Catches cases where noding causes vertex to move
         * and make topology graph area "invert".
         */
        if (OverlayUtil.isFloating(pm)) {
            boolean isAreaConsistent = OverlayUtil.isResultAreaConsistent(inputGeom.getGeometry(0), inputGeom.getGeometry(1), opCode, result);
            if (!isAreaConsistent)
                throw new TopologyException("Result area inconsistent with overlay operation");
        }
        return result;
    }

    private List<Edge> nodeEdges() {
        /**
         * Node the edges, using whatever noder is being used
         */
        EdgeNodingBuilder nodingBuilder = new EdgeNodingBuilder(pm, noder);
        /**
         * Optimize Intersection and Difference by clipping to the
         * result extent, if enabled.
         */
        if (isOptimized) {
            Envelope clipEnv = OverlayUtil.clippingEnvelope(opCode, inputGeom, pm);
            if (clipEnv != null)
                nodingBuilder.setClipEnvelope(clipEnv);
        }
        List<Edge> mergedEdges = nodingBuilder.build(inputGeom.getGeometry(0), inputGeom.getGeometry(1));
        /**
         * Record if an input geometry has collapsed.
         * This is used to avoid trying to locate disconnected edges
         * against a geometry which has collapsed completely.
         */
        inputGeom.setCollapsed(0, !nodingBuilder.hasEdgesFor(0));
        inputGeom.setCollapsed(1, !nodingBuilder.hasEdgesFor(1));
        return mergedEdges;
    }

    private OverlayGraph buildGraph(Collection<Edge> edges) {
        OverlayGraph graph = new OverlayGraph();
        for (Edge e : edges) {
            graph.addEdge(e.getCoordinates(), e.createLabel());
        }
        return graph;
    }

    private void labelGraph(OverlayGraph graph) {
        OverlayLabeller labeller = new OverlayLabeller(graph, inputGeom);
        labeller.computeLabelling();
        labeller.markResultAreaEdges(opCode);
        labeller.unmarkDuplicateEdgesFromResultArea();
    }

    /**
     * Extracts the result geometry components from the fully labelled topology graph.
     * <p>
     * This method implements the semantic that the result of an
     * intersection operation is homogeneous with highest dimension.
     * In other words,
     * if an intersection has components of a given dimension
     * no lower-dimension components are output.
     * For example, if two polygons intersect in an area,
     * no linestrings or points are included in the result,
     * even if portions of the input do meet in lines or points.
     * This semantic choice makes more sense for typical usage,
     * in which only the highest dimension components are of interest.
     *
     * @param opCode the overlay operation
     * @param graph the topology graph
     * @return the result geometry
     */
    private Geometry extractResult(int opCode, OverlayGraph graph) {
        boolean isAllowMixedIntResult = !isStrictMode;
        //--- Build polygons
        List<OverlayEdge> resultAreaEdges = graph.getResultAreaEdges();
        PolygonBuilder polyBuilder = new PolygonBuilder(resultAreaEdges, geomFact);
        List<Polygon> resultPolyList = polyBuilder.getPolygons();
        boolean hasResultAreaComponents = resultPolyList.size() > 0;
        List<LineString> resultLineList = null;
        List<Point> resultPointList = null;
        if (!isAreaResultOnly) {
            //--- Build lines
            boolean allowResultLines = !hasResultAreaComponents || isAllowMixedIntResult || opCode == SYMDIFFERENCE || opCode == UNION;
            if (allowResultLines) {
                LineBuilder lineBuilder = new LineBuilder(inputGeom, graph, hasResultAreaComponents, opCode, geomFact);
                lineBuilder.setStrictMode(isStrictMode);
                resultLineList = lineBuilder.getLines();
            }
            /**
             * Operations with point inputs are handled elsewhere.
             * Only an Intersection op can produce point results
             * from non-point inputs.
             */
            boolean hasResultComponents = hasResultAreaComponents || resultLineList.size() > 0;
            boolean allowResultPoints = !hasResultComponents || isAllowMixedIntResult;
            if (opCode == INTERSECTION && allowResultPoints) {
                IntersectionPointBuilder pointBuilder = new IntersectionPointBuilder(graph, geomFact);
                pointBuilder.setStrictMode(isStrictMode);
                resultPointList = pointBuilder.getPoints();
            }
        }
        if (isEmpty(resultPolyList) && isEmpty(resultLineList) && isEmpty(resultPointList))
            return createEmptyResult();
        Geometry resultGeom = OverlayUtil.createResultGeometry(resultPolyList, resultLineList, resultPointList, geomFact);
        return resultGeom;
    }

    private static boolean isEmpty(List list) {
        return list == null || list.size() == 0;
    }

    private Geometry createEmptyResult() {
        return OverlayUtil.createEmptyResult(OverlayUtil.resultDimension(opCode, inputGeom.getDimension(0), inputGeom.getDimension(1)), geomFact);
    }
}
