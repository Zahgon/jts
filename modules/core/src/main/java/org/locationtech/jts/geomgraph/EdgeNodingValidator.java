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
package org.locationtech.jts.geomgraph;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.locationtech.jts.geom.TopologyException;
import org.locationtech.jts.noding.BasicSegmentString;
import org.locationtech.jts.noding.FastNodingValidator;

/**
 * Validates that a collection of {@link Edge}s is correctly noded.
 * Throws an appropriate exception if an noding error is found.
 * Uses {@link FastNodingValidator} to perform the validation.
 *
 * @version 1.7
 *
 * @see FastNodingValidator
 */
public class EdgeNodingValidator {

    public static void checkValid(Collection edges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection toSegmentStrings(Collection edges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FastNodingValidator nv;

    /**
     * Creates a new validator for the given collection of {@link Edge}s.
     *
     * @param edges a collection of Edges.
     */
    public EdgeNodingValidator(Collection edges) {
        nv = new FastNodingValidator(toSegmentStrings(edges));
    }

    public void checkValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
