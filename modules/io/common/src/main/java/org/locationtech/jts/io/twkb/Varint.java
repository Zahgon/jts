/**
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Original file: https://svn.apache.org/repos/asf/mahout/branches/mahout-0.8/core/src/main/java/org/apache/mahout/math/Varint.java
 */
package org.locationtech.jts.io.twkb;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/**
 * <p>
 * Encodes signed and unsigned values using a common variable-length scheme, found for example in
 * <a href="http://code.google.com/apis/protocolbuffers/docs/encoding.html"> Google's Protocol
 * Buffers</a>. It uses fewer bytes to encode smaller values, but will use slightly more bytes to
 * encode large values.
 * </p>
 *
 * <p>
 * Signed values are further encoded using so-called zig-zag encoding in order to make them
 * "compatible" with variable-length encoding.
 * </p>
 */
final class Varint {

    private Varint() {
    }

    public static int zigZagEncode(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int zigzagDecode(int input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long zigZagEncode(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeSignedVarLong(long value, DataOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedVarLong(long value, DataOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeSignedVarInt(int value, DataOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedVarInt(int value, DataOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long readSignedVarLong(DataInput in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long readUnsignedVarLong(DataInput in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readSignedVarInt(DataInput in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readUnsignedVarInt(DataInput in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readUnsignedVarInt(byte[] from) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
