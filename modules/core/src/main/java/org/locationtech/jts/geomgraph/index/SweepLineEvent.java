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
package org.locationtech.jts.geomgraph.index;

/**
 * @version 1.7
 */
public class SweepLineEvent implements Comparable {

    private static final int INSERT = 1;

    private static final int DELETE = 2;

    // used for red-blue intersection detection
    private Object label;

    private double xValue;

    private int eventType;

    // null if this is an INSERT event
    private SweepLineEvent insertEvent = null;

    private int deleteEventIndex;

    private Object obj;

    /**
     * Creates an INSERT event.
     *
     * @param label the edge set label for this object
     * @param x the event location
     * @param obj the object being inserted
     */
    public SweepLineEvent(Object label, double x, Object obj) {
        this.eventType = INSERT;
        this.label = label;
        xValue = x;
        this.obj = obj;
    }

    /**
     * Creates a DELETE event.
     *
     * @param x the event location
     * @param insertEvent the corresponding INSERT event
     */
    public SweepLineEvent(double x, SweepLineEvent insertEvent) {
        eventType = DELETE;
        xValue = x;
        this.insertEvent = insertEvent;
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

    public Object getObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSameLabel(SweepLineEvent ev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
