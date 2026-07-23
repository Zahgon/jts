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
package org.locationtech.jtstest.testbuilder.io.shapefile;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;

/**
 *  A class that gives most of the functionality of DataInputStream, but is endian aware.
 *  Uses a real java.io.DataInputStream to actually do the writing.
 */
public class EndianDataInputStream {

    private java.io.DataInputStream inputStream;

    //chars are 16 bits, so we always quash the 1st 8 bits
    private byte[] workSpace = new byte[8];

    /**
     * Creates new EndianDataInputStream
     */
    public EndianDataInputStream(java.io.InputStream in) {
        inputStream = new DataInputStream(new BufferedInputStream(in));
    }

    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte readByteBE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte readByteLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readByteLEnum(byte[] b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readUnsignedByteBE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readUnsignedByteLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short readShortBE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short readShortLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readIntBE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readIntLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long readLongBE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long readLongLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double readDoubleBE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double readDoubleLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int skipBytes(int num) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
