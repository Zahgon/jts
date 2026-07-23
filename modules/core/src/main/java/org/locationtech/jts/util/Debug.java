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
 * @version 1.7
 */
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;

/**
 * Provides routines to simplify and localize debugging output.
 * Debugging is controlled via a Java system property value.
 * If the system property with the name given in
 * DEBUG_PROPERTY_NAME (currently "jts.debug") has the value
 * "on" or "true" debugging is enabled.
 * Otherwise, debugging is disabled.
 * The system property can be set by specifying the following JVM option:
 * <pre>
 * -Djts.debug=on
 * </pre>
 *
 * @version 1.7
 */
public class Debug {

    public static String DEBUG_PROPERTY_NAME = "jts.debug";

    public static String DEBUG_PROPERTY_VALUE_ON = "on";

    public static String DEBUG_PROPERTY_VALUE_TRUE = "true";

    private static boolean debugOn = false;

    static {
        String debugValue = System.getProperty(DEBUG_PROPERTY_NAME);
        if (debugValue != null) {
            if (debugValue.equalsIgnoreCase(DEBUG_PROPERTY_VALUE_ON) || debugValue.equalsIgnoreCase(DEBUG_PROPERTY_VALUE_TRUE))
                debugOn = true;
        }
    }

    private static Stopwatch stopwatch = new Stopwatch();

    private static long lastTimePrinted;

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Debug debug = new Debug();

    private static final GeometryFactory fact = new GeometryFactory();

    private static final String DEBUG_LINE_TAG = "D! ";

    private PrintStream out;

    private Class[] printArgs;

    private Object watchObj = null;

    private Object[] args = new Object[1];

    public static boolean isDebugging() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LineString toLine(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LineString toLine(Coordinate p0, Coordinate p1, Coordinate p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LineString toLine(Coordinate p0, Coordinate p1, Coordinate p2, Coordinate p3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void print(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
  public static void println(String str) {
    if (! debugOn) return;
    debug.instancePrint(str);
    debug.println();
  }
*/
    public static void print(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void print(boolean isTrue, Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void println(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void resetTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void printTime(String tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String formatField(String s, int fieldLen) {
        int nPad = fieldLen - s.length();
        if (nPad <= 0)
            return s;
        String padStr = spaces(nPad) + s;
        return padStr.substring(padStr.length() - fieldLen);
    }

    private static String spaces(int n) {
        char[] ch = new char[n];
        for (int i = 0; i < n; i++) {
            ch[i] = ' ';
        }
        return new String(ch);
    }

    public static boolean equals(Coordinate c1, Coordinate c2, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addWatch(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void printWatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void printIfWatch(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void breakIf(boolean cond) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void breakIfEqual(Object o1, Object o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void breakIfEqual(Coordinate p0, Coordinate p1, double tolerance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void doBreak() {
        // Put breakpoint on following statement to break here
        return;
    }

    public static boolean hasSegment(Geometry geom, Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class SegmentFindingFilter implements CoordinateSequenceFilter {

        private Coordinate p0, p1;

        private boolean hasSegment = false;

        public SegmentFindingFilter(Coordinate p0, Coordinate p1) {
            this.p0 = p0;
            this.p1 = p1;
        }

        public boolean hasSegment() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void filter(CoordinateSequence seq, int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isGeometryChanged() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private Debug() {
        out = System.out;
        printArgs = new Class[1];
        try {
            printArgs[0] = Class.forName("java.io.PrintStream");
        } catch (Exception ex) {
            // ignore this exception - it will fail later anyway
        }
    }

    public void instancePrintWatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void instancePrintIfWatch(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void instancePrint(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void instancePrint(Iterator it) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void instancePrintObject(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void println() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void instanceAddWatch(Object obj) {
        watchObj = obj;
    }

    private void instancePrint(String str) {
        out.print(DEBUG_LINE_TAG);
        out.print(str);
    }
}
