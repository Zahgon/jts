/*
 * Copyright (c) 2019 Martin Davis.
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

import java.io.IOException;
import java.io.OutputStream;

/**
 * Runs an OS command, capturing stdout and stderr
 *
 * @author Martin Davis
 */
public class CommandRunner {

    private String stdout;

    private String stderr;

    public int exec(String cmd) throws IOException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int exec(String cmd, String stdinData) throws IOException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStdout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStderr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String[] cmdArray(String cmd) {
        boolean isWindows = System.getProperty("os.name").toLowerCase().startsWith("windows");
        // -- Linux --
        // Run a shell command
        // Process process = Runtime.getRuntime().exec("ls /home/foo/");
        // Run a shell script
        // Process process = Runtime.getRuntime().exec("path/to/hello.sh");
        // -- Windows --
        // Run a command
        //Process process = Runtime.getRuntime().exec("cmd /c dir C:\\Users\\foo");
        /**
         * Use array form of exec args, because that doesn't do weird things with quotes
         */
        String[] osCmd = new String[3];
        if (isWindows) {
            osCmd[0] = "cmd";
            osCmd[1] = "/c";
        } else {
            // assume *nix
            osCmd[0] = "sh";
            osCmd[1] = "-c";
        }
        osCmd[2] = cmd;
        return osCmd;
    }
}
