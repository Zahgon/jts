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
package org.locationtech.jtstest.function;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class DoubleKeyMap {

    private Map topMap = new TreeMap();

    public void put(Object key1, Object key2, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map createKeyMap(Object key1) {
        Map map = new TreeMap();
        topMap.put(key1, map);
        return map;
    }

    public Object get(Object key1, Object key2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set keySet(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection values(Object key1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
