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
package org.locationtech.jtstest.testbuilder.ui;

import javax.swing.SwingUtilities;

/**
 * This is the 3rd version of SwingWorker (also known as
 * SwingWorker 3), an abstract class that you subclass to
 * perform GUI-related work in a dedicated thread.  For
 * instructions on using this class, see:
 *
 * http://java.sun.com/docs/books/tutorial/uiswing/misc/threads.html
 *
 * Note that the API changed slightly in the 3rd version:
 * You must now invoke start() on the SwingWorker after
 * creating it.
 */
public abstract class SwingWorker {

    // see getValue(), setValue()
    private Object value;

    /**
     * Class to maintain reference to current worker thread
     * under separate synchronization control.
     */
    private static class ThreadVar {

        private Thread thread;

        ThreadVar(Thread t) {
            thread = t;
        }

        synchronized Thread get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        synchronized void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private ThreadVar threadVar;

    protected synchronized Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the value produced by worker thread
     */
    private synchronized void setValue(Object x) {
        value = x;
    }

    /**
     * Compute the value to be returned by the <code>get</code> method.
     */
    public abstract Object construct();

    public void finished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void interrupt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Start a thread that will call the <code>construct</code> method
     * and then exit.
     */
    public SwingWorker() {
        final Runnable doFinished = new Runnable() {

            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        Runnable doConstruct = new Runnable() {

            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        Thread t = new Thread(doConstruct);
        threadVar = new ThreadVar(t);
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
