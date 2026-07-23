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
package org.locationtech.jts.geom;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import org.locationtech.jts.algorithm.Centroid;
import org.locationtech.jts.algorithm.ConvexHull;
import org.locationtech.jts.algorithm.InteriorPoint;
import org.locationtech.jts.io.WKTWriter;
import org.locationtech.jts.operation.buffer.BufferOp;
import org.locationtech.jts.operation.buffer.BufferParameters;
import org.locationtech.jts.operation.distance.DistanceOp;
import org.locationtech.jts.operation.linemerge.LineMerger;
import org.locationtech.jts.operation.predicate.RectangleContains;
import org.locationtech.jts.operation.predicate.RectangleIntersects;
import org.locationtech.jts.operation.relate.RelateOp;
import org.locationtech.jts.operation.union.UnaryUnionOp;
import org.locationtech.jts.operation.valid.IsSimpleOp;
import org.locationtech.jts.operation.valid.IsValidOp;
import org.locationtech.jts.util.Assert;

/**
 *  A representation of a planar, linear vector geometry.
 *  <P>
 *
 *   <H3>Binary Predicates</H3>
 *  Because it is not clear at this time
 *  what semantics for spatial
 *  analysis methods involving <code>GeometryCollection</code>s would be useful,
 *  <code>GeometryCollection</code>s are not supported as arguments to binary
 *  predicates or the <code>relate</code>
 *  method.
 *
 *  <H3>Overlay Methods</H3>
 *
 *  The overlay methods
 *  return the most specific class possible to represent the result. If the
 *  result is homogeneous, a <code>Point</code>, <code>LineString</code>, or
 *  <code>Polygon</code> will be returned if the result contains a single
 *  element; otherwise, a <code>MultiPoint</code>, <code>MultiLineString</code>,
 *  or <code>MultiPolygon</code> will be returned. If the result is
 *  heterogeneous a <code>GeometryCollection</code> will be returned. <P>
 *
 *  Because it is not clear at this time what semantics for set-theoretic
 *  methods involving <code>GeometryCollection</code>s would be useful,
 *  <code>GeometryCollections</code>
 *  are not supported as arguments to the set-theoretic methods.
 *
 *   <H4>Representation of Computed Geometries </H4>
 *
 *   The SFS states that the result
 *   of a set-theoretic method is the "point-set" result of the usual
 *   set-theoretic definition of the operation (SFS 3.2.21.1). However, there are
 *   sometimes many ways of representing a point set as a <code>Geometry</code>.
 *   <P>
 *
 *   The SFS does not specify an unambiguous representation of a given point set
 *   returned from a spatial analysis method. One goal of JTS is to make this
 *   specification precise and unambiguous. JTS uses a canonical form for
 *   <code>Geometry</code>s returned from overlay methods. The canonical
 *   form is a <code>Geometry</code> which is simple and noded:
 *   <UL>
 *     <LI> Simple means that the Geometry returned will be simple according to
 *     the JTS definition of <code>isSimple</code>.
 *     <LI> Noded applies only to overlays involving <code>LineString</code>s. It
 *     means that all intersection points on <code>LineString</code>s will be
 *     present as endpoints of <code>LineString</code>s in the result.
 *   </UL>
 *   This definition implies that non-simple geometries which are arguments to
 *   spatial analysis methods must be subjected to a line-dissolve process to
 *   ensure that the results are simple.
 *
 *   <H4> Constructed Points And The Precision Model </H4>
 *
 *   The results computed by the set-theoretic methods may
 *   contain constructed points which are not present in the input <code>Geometry</code>
 *   s. These new points arise from intersections between line segments in the
 *   edges of the input <code>Geometry</code>s. In the general case it is not
 *   possible to represent constructed points exactly. This is due to the fact
 *   that the coordinates of an intersection point may contain twice as many bits
 *   of precision as the coordinates of the input line segments. In order to
 *   represent these constructed points explicitly, JTS must truncate them to fit
 *   the <code>PrecisionModel</code>. <P>
 *
 *   Unfortunately, truncating coordinates moves them slightly. Line segments
 *   which would not be coincident in the exact result may become coincident in
 *   the truncated representation. This in turn leads to "topology collapses" --
 *   situations where a computed element has a lower dimension than it would in
 *   the exact result. <P>
 *
 *   When JTS detects topology collapses during the computation of spatial
 *   analysis methods, it will throw an exception. If possible the exception will
 *   report the location of the collapse. <P>
 *
 *  <h3>Geometry Equality</h3>
 *
 *  There are two ways of comparing geometries for equality:
 *  <b>structural equality</b> and <b>topological equality</b>.
 *
 *  <h4>Structural Equality</h4>
 *
 *  Structural Equality is provided by the
 *  {@link #equalsExact(Geometry)} method.
 *  This implements a comparison based on exact, structural pointwise
 *  equality.
 *  The {@link #equals(Object)} is a synonym for this method,
 *  to provide structural equality semantics for
 *  use in Java collections.
 *  It is important to note that structural pointwise equality
 *  is easily affected by things like
 *  ring order and component order.  In many situations
 *  it will be desirable to normalize geometries before
 *  comparing them (using the {@link #norm()}
 *  or {@link #normalize()} methods).
 *  {@link #equalsNorm(Geometry)} is provided
 *  as a convenience method to compute equality over
 *  normalized geometries, but it is expensive to use.
 *  Finally, {@link #equalsExact(Geometry, double)}
 *  allows using a tolerance value for point comparison.
 *
 *  <h4>Topological Equality</h4>
 *
 *  Topological Equality is provided by the
 *  {@link #equalsTopo(Geometry)} method.
 *  It implements the SFS definition of point-set equality
 *  defined in terms of the DE-9IM matrix.
 *  To support the SFS naming convention, the method
 *  {@link #equals(Geometry)} is also provided as a synonym.
 *  However, due to the potential for confusion with {@link #equals(Object)}
 *  its use is discouraged.
 *  <p>
 *  Since {@link #equals(Object)} and {@link #hashCode()} are overridden,
 *  Geometries can be used effectively in Java collections.
 *
 * @version 1.7
 */
public abstract class Geometry implements Cloneable, Comparable, Serializable {

    private static final long serialVersionUID = 8763622679187376702L;

    protected static final int TYPECODE_POINT = 0;

    protected static final int TYPECODE_MULTIPOINT = 1;

    protected static final int TYPECODE_LINESTRING = 2;

    protected static final int TYPECODE_LINEARRING = 3;

    protected static final int TYPECODE_MULTILINESTRING = 4;

    protected static final int TYPECODE_POLYGON = 5;

    protected static final int TYPECODE_MULTIPOLYGON = 6;

    protected static final int TYPECODE_GEOMETRYCOLLECTION = 7;

    public static final String TYPENAME_POINT = "Point";

    public static final String TYPENAME_MULTIPOINT = "MultiPoint";

    public static final String TYPENAME_LINESTRING = "LineString";

    public static final String TYPENAME_LINEARRING = "LinearRing";

    public static final String TYPENAME_MULTILINESTRING = "MultiLineString";

    public static final String TYPENAME_POLYGON = "Polygon";

    public static final String TYPENAME_MULTIPOLYGON = "MultiPolygon";

    public static final String TYPENAME_GEOMETRYCOLLECTION = "GeometryCollection";

    private final static GeometryComponentFilter geometryChangedFilter = new GeometryComponentFilter() {

        public void filter(Geometry geom) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     *  The bounding box of this <code>Geometry</code>.
     */
    protected Envelope envelope;

    /**
     * The {@link GeometryFactory} used to create this Geometry
     */
    protected final GeometryFactory factory;

    /**
     *  The ID of the Spatial Reference System used by this <code>Geometry</code>
     */
    protected int SRID;

    /**
     * An object reference which can be used to carry ancillary data defined
     * by the client.
     */
    private Object userData = null;

    /**
     * Creates a new <code>Geometry</code> via the specified GeometryFactory.
     *
     * @param factory
     */
    public Geometry(GeometryFactory factory) {
        this.factory = factory;
        this.SRID = factory.getSRID();
    }

    /**
     *  Returns the name of this Geometry's actual class.
     *
     * @return the name of this <code>Geometry</code>s actual class
     */
    public abstract String getGeometryType();

    protected static boolean hasNonEmptyElements(Geometry[] geometries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static boolean hasNullElements(Object[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSRID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSRID(int SRID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometryFactory getFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getUserData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumGeometries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometryN(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserData(Object userData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrecisionModel getPrecisionModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *   Returns a vertex of this geometry
     *   (usually, but not necessarily, the first one),
     *   or <code>null</code> if the geometry is empty.
     *   The returned coordinate should not be assumed
     *   to be an actual <code>Coordinate</code> object used in
     *   the internal representation.
     *
     * @return a coordinate which is a vertex of this <code>Geometry</code>.
     * @return null if this Geometry is empty
     */
    public abstract Coordinate getCoordinate();

    /**
     *   Returns an array containing the values of all the vertices for
     *   this geometry.
     *   If the geometry is a composite, the array will contain all the vertices
     *   for the components, in the order in which the components occur in the geometry.
     *   <p>
     *   In general, the array cannot be assumed to be the actual internal
     *   storage for the vertices.  Thus modifying the array
     *   may not modify the geometry itself.
     *   Use the {@link CoordinateSequence#setOrdinate} method
     *   (possibly on the components) to modify the underlying data.
     *   If the coordinates are modified,
     *   {@link #geometryChanged} must be called afterwards.
     *
     * @return    the vertices of this <code>Geometry</code>
     * @see #geometryChanged
     * @see CoordinateSequence#setOrdinate
     */
    public abstract Coordinate[] getCoordinates();

    /**
     *   Returns the count of this <code>Geometry</code>s vertices. The <code>Geometry</code>
     *   s contained by composite <code>Geometry</code>s must be
     *   Geometry's; that is, they must implement <code>getNumPoints</code>
     *
     * @return    the number of vertices in this <code>Geometry</code>
     */
    public abstract int getNumPoints();

    public boolean isSimple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Tests whether the set of points covered by this <code>Geometry</code> is
     *  empty.
     *  <p>
     *  Note this test is for topological emptiness,
     *  not structural emptiness.
     *  A collection containing only empty elements is reported as empty.
     *  To check structural emptiness use {@link #getNumGeometries()}.
     *
     * @return <code>true</code> if this <code>Geometry</code> does not cover any points
     */
    public abstract boolean isEmpty();

    public double distance(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithinDistance(Geometry geom, double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRectangle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getArea() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point getCentroid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point getInteriorPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the dimension of this geometry.
     * The dimension of a geometry is is the topological
     * dimension of its embedding in the 2-D Euclidean plane.
     * In the JTS spatial model, dimension values are in the set {0,1,2}.
     * <p>
     * Note that this is a different concept to the dimension of
     * the vertex {@link Coordinate}s.
     * The geometry dimension can never be greater than the coordinate dimension.
     * For example, a 0-dimensional geometry (e.g. a Point)
     * may have a coordinate dimension of 3 (X,Y,Z).
     *
     * @return the topological dimension of this geometry.
     *
     * @see #hasDimension(int)
     */
    public abstract int getDimension();

    public boolean hasDimension(int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Returns the boundary, or an empty geometry of appropriate dimension
     *  if this <code>Geometry</code>  is empty.
     *  (In the case of zero-dimensional geometries, '
     *  an empty GeometryCollection is returned.)
     *  For a discussion of this function, see the OpenGIS Simple
     *  Features Specification. As stated in SFS Section 2.1.13.1, "the boundary
     *  of a Geometry is a set of Geometries of the next lower dimension."
     *
     * @return    the closure of the combinatorial boundary of this <code>Geometry</code>
     */
    public abstract Geometry getBoundary();

    /**
     *   Returns the dimension of this <code>Geometry</code>s inherent boundary.
     *
     * @return    the dimension of the boundary of the class implementing this
     *       interface, whether or not this object is the empty geometry. Returns
     *       <code>Dimension.FALSE</code> if the boundary is the empty geometry.
     */
    public abstract int getBoundaryDimension();

    public Geometry getEnvelope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getEnvelopeInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void geometryChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void geometryChangedAction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean disjoint(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean touches(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean crosses(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean within(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlaps(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean covers(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean coveredBy(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean relate(Geometry g, String intersectionPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntersectionMatrix relate(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsTopo(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry buffer(double distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry buffer(double distance, int quadrantSegments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry buffer(double distance, int quadrantSegments, int endCapStyle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry convexHull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Geometry reverseInternal();

    public Geometry intersection(Geometry other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry union(Geometry other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry difference(Geometry other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry symDifference(Geometry other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry union() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the two <code>Geometry</code>s are exactly equal,
     * up to a specified distance tolerance.
     * Two Geometries are exactly equal within a distance tolerance
     * if and only if:
     * <ul>
     * <li>they have the same structure
     * <li>they have the same values for their vertices,
     * within the given tolerance distance, in exactly the same order.
     * </ul>
     * This method does <i>not</i>
     * test the values of the <code>GeometryFactory</code>, the <code>SRID</code>,
     * or the <code>userData</code> fields.
     * <p>
     * To properly test equality between different geometries,
     * it is usually necessary to {@link #normalize()} them first.
     *
     * @param other the <code>Geometry</code> with which to compare this <code>Geometry</code>
     * @param tolerance distance at or below which two <code>Coordinate</code>s
     *   are considered equal
     * @return <code>true</code> if this and the other <code>Geometry</code>
     *   have identical structure and point values, up to the distance tolerance.
     *
     * @see #equalsExact(Geometry)
     * @see #normalize()
     * @see #norm()
     */
    public abstract boolean equalsExact(Geometry other, double tolerance);

    public boolean equalsExact(Geometry other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsNorm(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *   Performs an operation with or on this <code>Geometry</code>'s
     *   coordinates.
     *   If this method modifies any coordinate values,
     *   {@link #geometryChanged} must be called to update the geometry state.
     *   Note that you cannot use this method to
     *   modify this Geometry if its underlying CoordinateSequence's #get method
     *   returns a copy of the Coordinate, rather than the actual Coordinate stored
     *   (if it even stores Coordinate objects at all).
     *
     * @param  filter  the filter to apply to this <code>Geometry</code>'s
     *       coordinates
     */
    public abstract void apply(CoordinateFilter filter);

    /**
     *   Performs an operation on the coordinates in this <code>Geometry</code>'s
     *   {@link CoordinateSequence}s.
     *   If the filter reports that a coordinate value has been changed,
     *   {@link #geometryChanged} will be called automatically.
     *
     * @param  filter  the filter to apply
     */
    public abstract void apply(CoordinateSequenceFilter filter);

    /**
     *   Performs an operation with or on this <code>Geometry</code> and its
     *   subelement <code>Geometry</code>s (if any).
     *   Only GeometryCollections and subclasses
     *   have subelement Geometry's.
     *
     * @param  filter  the filter to apply to this <code>Geometry</code> (and
     *       its children, if it is a <code>GeometryCollection</code>).
     */
    public abstract void apply(GeometryFilter filter);

    /**
     *   Performs an operation with or on this Geometry and its
     *   component Geometry's.  Only GeometryCollections and
     *   Polygons have component Geometry's; for Polygons they are the LinearRings
     *   of the shell and holes.
     *
     * @param  filter  the filter to apply to this <code>Geometry</code>.
     */
    public abstract void apply(GeometryComponentFilter filter);

    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An internal method to copy subclass-specific geometry data.
     *
     * @return a copy of the target geometry object.
     */
    protected abstract Geometry copyInternal();

    /**
     *  Converts this <code>Geometry</code> to <b>normal form</b> (or <b>
     *  canonical form</b> ). Normal form is a unique representation for <code>Geometry</code>
     *  s. It can be used to test whether two <code>Geometry</code>s are equal
     *  in a way that is independent of the ordering of the coordinates within
     *  them. Normal form equality is a stronger condition than topological
     *  equality, but weaker than pointwise equality. The definitions for normal
     *  form use the standard lexicographical ordering for coordinates. "Sorted in
     *  order of coordinates" means the obvious extension of this ordering to
     *  sequences of coordinates.
     *  <p>
     *  NOTE that this method mutates the value of this geometry in-place.
     *  If this is not safe and/or wanted, the geometry should be
     *  cloned prior to normalization.
     */
    public abstract void normalize();

    public Geometry norm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o, CoordinateSequenceComparator comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isEquivalentClass(Geometry other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void checkNotGeometryCollection(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isGeometryCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *   Returns the minimum and maximum x and y values in this <code>Geometry</code>
     *   , or a null <code>Envelope</code> if this <code>Geometry</code> is empty.
     *   Unlike <code>getEnvelopeInternal</code>, this method calculates the <code>Envelope</code>
     *   each time it is called; <code>getEnvelopeInternal</code> caches the result
     *   of this method.
     *
     * @return    this <code>Geometry</code>s bounding box; if the <code>Geometry</code>
     *       is empty, <code>Envelope#isNull</code> will return <code>true</code>
     */
    protected abstract Envelope computeEnvelopeInternal();

    /**
     *   Returns whether this <code>Geometry</code> is greater than, equal to,
     *   or less than another <code>Geometry</code> having the same class.
     *
     * @param  o  a <code>Geometry</code> having the same class as this <code>Geometry</code>
     * @return    a positive number, 0, or a negative number, depending on whether
     *       this object is greater than, equal to, or less than <code>o</code>, as
     *       defined in "Normal Form For Geometry" in the JTS Technical
     *       Specifications
     */
    protected abstract int compareToSameClass(Object o);

    /**
     *   Returns whether this <code>Geometry</code> is greater than, equal to,
     *   or less than another <code>Geometry</code> of the same class.
     *  using the given {@link CoordinateSequenceComparator}.
     *
     * @param  o  a <code>Geometry</code> having the same class as this <code>Geometry</code>
     * @param comp a <code>CoordinateSequenceComparator</code>
     * @return    a positive number, 0, or a negative number, depending on whether
     *       this object is greater than, equal to, or less than <code>o</code>, as
     *       defined in "Normal Form For Geometry" in the JTS Technical
     *       Specifications
     */
    protected abstract int compareToSameClass(Object o, CoordinateSequenceComparator comp);

    protected int compare(Collection a, Collection b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean equal(Coordinate a, Coordinate b, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract protected int getTypeCode();

    private Point createPointFromInternalCoord(Coordinate coord, Geometry exemplar) {
        // create empty point for null input
        if (coord == null)
            return exemplar.getFactory().createPoint();
        exemplar.getPrecisionModel().makePrecise(coord);
        return exemplar.getFactory().createPoint(coord);
    }
}
