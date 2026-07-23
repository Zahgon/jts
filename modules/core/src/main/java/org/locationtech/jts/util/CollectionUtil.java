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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/**
 * Utilities for processing {@link Collection}s.
 *
 * @version 1.7
 */
public class CollectionUtil {

    public interface Function {

        Object execute(Object obj);
    }

    public static List transform(Collection coll, Function func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void apply(Collection coll, Function func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List select(Collection collection, Function func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
