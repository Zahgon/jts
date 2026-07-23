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

/**
 * Implements a timer function which can compute
 * elapsed time as well as split times.
 *
 * @version 1.7
 */
public class Stopwatch {

    private long startTimestamp;

    private long totalTime = 0;

    private boolean isRunning = false;

    public Stopwatch() {
        start();
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long split() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateTotalTime() {
        long endTimestamp = System.currentTimeMillis();
        long elapsedTime = endTimestamp - startTimestamp;
        startTimestamp = endTimestamp;
        totalTime += elapsedTime;
    }

    public long getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTimeString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getTimeString(long timeMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
