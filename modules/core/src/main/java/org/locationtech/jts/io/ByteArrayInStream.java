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
 * Allows an array of bytes to be used as an {@link InStream}.
 * To optimize memory usage, instances can be reused
 * with different byte arrays.
 */
public class ByteArrayInStream implements InStream {

    /*
	 * Implementation improvement suggested by Andrea Aime - Dec 15 2007
	 */
    private byte[] buffer;

    private int position;

    /**
     * Creates a new stream based on the given buffer.
     *
     * @param buffer the bytes to read
     */
    public ByteArrayInStream(final byte[] buffer) {
        setBytes(buffer);
    }

    public void setBytes(final byte[] buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int read(final byte[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
