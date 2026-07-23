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
package org.locationtech.jtstest.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.Vector;

/**
 * Useful file utilities.
 *
 * @version 1.7
 */
public class FileUtil {

    public static final String EXTENSION_SEPARATOR = ".";

    public static String name(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String extension(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteFiles(String directoryName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean directoryExists(String directoryName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List getContents(String textFileName) throws FileNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readText(String filename) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readText(File file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setContents(String textFileName, String contents) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyFile(File source, File destination) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
