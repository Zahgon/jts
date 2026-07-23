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
package org.locationtech.jts.util;

import java.util.Arrays;

/**
 * An extendable array of primitive <code>int</code> values.
 *
 * @author Martin Davis
 */
public class IntArrayList {

    private int[] data;

    private int size = 0;

    /**
     * Constructs an empty list.
     */
    public IntArrayList() {
        this(10);
    }

    /**
     * Constructs an empty list with the specified initial capacity
     *
     * @param initialCapacity the initial capacity of the list
     */
    public IntArrayList(int initialCapacity) {
        data = new int[initialCapacity];
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ensureCapacity(final int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAll(final int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
