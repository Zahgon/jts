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

import java.io.IOException;

/**
 * Allows reading a stream of Java primitive datatypes from an underlying
 * {@link InStream},
 * with the representation being in either common byte ordering.
 */
public class ByteOrderDataInStream {

    private int byteOrder = ByteOrderValues.BIG_ENDIAN;

    private InStream stream;

    // buffers to hold primitive datatypes
    private byte[] buf1 = new byte[1];

    private byte[] buf4 = new byte[4];

    private byte[] buf8 = new byte[8];

    private byte[] bufLast = null;

    private long count = 0;

    public ByteOrderDataInStream() {
        this.stream = null;
    }

    public ByteOrderDataInStream(InStream stream) {
        this.stream = stream;
    }

    public void setInStream(InStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrder(int byteOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte readByte() throws IOException, ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readInt() throws IOException, ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long readLong() throws IOException, ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double readDouble() throws IOException, ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void read(byte[] buf) throws IOException, ParseException {
        int num = stream.read(buf);
        if (num < buf.length)
            throw new ParseException("Attempt to read past end of input");
        bufLast = buf;
        count += num;
    }
}
