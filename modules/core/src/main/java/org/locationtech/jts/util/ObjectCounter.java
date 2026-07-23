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
package org.locationtech.jts.util;

import java.util.HashMap;
import java.util.Map;

/**
 * Counts occurrences of objects.
 *
 * @author Martin Davis
 */
public class ObjectCounter {

    private Map counts = new HashMap();

    public ObjectCounter() {
    }

    public void add(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: add remove(Object o)
    public int count(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class Counter {

        int count = 0;

        public Counter() {
        }

        public Counter(int count) {
            this.count = count;
        }

        public int count() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void increment() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
