/*
 * Copyright (c) 2023 Martin Davis.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jts.operation.relateng;

import org.locationtech.jts.geom.Dimension;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.Location;

/**
 * A predicate that matches a DE-9IM pattern.
 *
 * <h3>FUTURE WORK</h3>
 * Extend the expressiveness of the DE-9IM pattern language to allow:
 * <ul>
 * <li>Combining patterns via disjunction using "|".
 * <li>Limiting patterns via geometry dimension.
 * A dimension limit specifies the allowable dimensions
 * for both or individual geometries as [d] or [ab] or [ab;cd]
 * </ul>
 *
 * @author Martin Davis
 */
class IMPatternMatcher extends IMPredicate {

    private String imPattern = null;

    private IntersectionMatrix patternMatrix;

    public IMPatternMatcher(String imPattern) {
        this.imPattern = imPattern;
        this.patternMatrix = new IntersectionMatrix(imPattern);
    }

    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //TODO: implement requiresExteriorCheck by inspecting matrix entries for E
    public void init(Envelope envA, Envelope envB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean requireInteraction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean requireInteraction(IntersectionMatrix im) {
        boolean requiresInteraction = isInteraction(im.get(Location.INTERIOR, Location.INTERIOR)) || isInteraction(im.get(Location.INTERIOR, Location.BOUNDARY)) || isInteraction(im.get(Location.BOUNDARY, Location.INTERIOR)) || isInteraction(im.get(Location.BOUNDARY, Location.BOUNDARY));
        return requiresInteraction;
    }

    private static boolean isInteraction(int imDim) {
        return imDim == Dimension.TRUE || imDim >= Dimension.P;
    }

    @Override
    public boolean isDetermined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean valueIM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
