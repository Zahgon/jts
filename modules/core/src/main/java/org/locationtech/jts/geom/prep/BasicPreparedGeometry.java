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
package org.locationtech.jts.geom.prep;

import java.util.Iterator;
import java.util.List;
import org.locationtech.jts.algorithm.PointLocator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.util.ComponentCoordinateExtracter;

/**
 * A base class for {@link PreparedGeometry} subclasses.
 * Contains default implementations for methods, which simply delegate
 * to the equivalent {@link Geometry} methods.
 * This class may be used as a "no-op" class for Geometry types
 * which do not have a corresponding {@link PreparedGeometry} implementation.
 *
 * @author Martin Davis
 */
class BasicPreparedGeometry implements PreparedGeometry {

    private final Geometry baseGeom;

    // List<Coordinate>
    private final List representativePts;

    public BasicPreparedGeometry(Geometry geom) {
        baseGeom = geom;
        representativePts = ComponentCoordinateExtracter.getCoordinates(geom);
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List getRepresentativePoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAnyTargetComponentInTest(Geometry testGeom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean envelopesIntersect(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean envelopeCovers(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsProperly(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean coveredBy(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean covers(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean crosses(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean disjoint(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlaps(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean touches(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean within(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
