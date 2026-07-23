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
package org.locationtech.jts.index.sweepline;

/**
 * @version 1.7
 */
public class SweepLineEvent implements Comparable {

    public static final int INSERT = 1;

    public static final int DELETE = 2;

    private double xValue;

    private int eventType;

    // null if this is an INSERT event
    private SweepLineEvent insertEvent;

    private int deleteEventIndex;

    SweepLineInterval sweepInt;

    public SweepLineEvent(double x, SweepLineEvent insertEvent, SweepLineInterval sweepInt) {
        xValue = x;
        this.insertEvent = insertEvent;
        this.eventType = INSERT;
        if (insertEvent != null)
            eventType = DELETE;
        this.sweepInt = sweepInt;
    }

    public boolean isInsert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDelete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SweepLineEvent getInsertEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDeleteEventIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleteEventIndex(int deleteEventIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    SweepLineInterval getInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
