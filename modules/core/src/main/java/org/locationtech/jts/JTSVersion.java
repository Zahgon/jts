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
package org.locationtech.jts;

/**
 * JTS API version information.
 * <p>
 * Versions consist of a 3-part version number: <code>major.minor.patch</code>
 * An optional release status string may be present in the string version of
 * the version.
 *
 * @version 1.7
 */
public class JTSVersion {

    /**
     * The current version number of the JTS API.
     */
    public static final JTSVersion CURRENT_VERSION = new JTSVersion();

    /**
     * The major version number.
     */
    public static final int MAJOR = 1;

    /**
     * The minor version number.
     */
    public static final int MINOR = 20;

    /**
     * The patch version number.
     */
    public static final int PATCH = 0;

    /**
     * An optional string providing further release info (such as "alpha 1");
     */
    private static final String RELEASE_INFO = "";

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JTSVersion() {
    }

    public int getMajor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
