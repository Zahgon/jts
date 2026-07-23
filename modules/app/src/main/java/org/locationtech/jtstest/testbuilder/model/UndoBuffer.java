/*
 * Copyright (c) 2019 Martin Davis
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * and Eclipse Distribution License v. 1.0 which accompanies this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v20.html
 * and the Eclipse Distribution License is available at
 *
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */
package org.locationtech.jtstest.testbuilder.model;

import java.util.Stack;
import org.locationtech.jts.geom.Geometry;

public class UndoBuffer {

    Stack<Geometry> buffer = new Stack<Geometry>();

    public void save(Geometry g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry pop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pop(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
