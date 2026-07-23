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
package org.locationtech.jts.io;

/**
 * Methods to read and write primitive Java datatypes from/to byte
 * sequences, allowing the byte order to be specified
 * <p>
 * Similar to the standard Java <code>ByteBuffer</code> class.
 */
public class ByteOrderValues {

    public static final int BIG_ENDIAN = 1;

    public static final int LITTLE_ENDIAN = 2;

    public static int getInt(byte[] buf, int byteOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void putInt(int intValue, byte[] buf, int byteOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getLong(byte[] buf, int byteOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void putLong(long longValue, byte[] buf, int byteOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double getDouble(byte[] buf, int byteOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void putDouble(double doubleValue, byte[] buf, int byteOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
