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
package org.locationtech.jtstest.testbuilder.ui.dnd;

/**
 * This class makes it easy to drag and drop files from the operating
 * system to a Java program. Any <tt>java.awt.Component</tt> can be
 * dropped onto, but only <tt>javax.swing.JComponent</tt>s will indicate
 * the drop event with a changed border.
 * <p/>
 * To use this class, construct a new <tt>FileDrop</tt> by passing
 * it the target component and a <tt>Listener</tt> to receive notification
 * when file(s) have been dropped. Here is an example:
 * <p/>
 * <code><pre>
 *      JPanel myPanel = new JPanel();
 *      new FileDrop( myPanel, new FileDrop.Listener()
 *      {   public void filesDropped( java.io.File[] files )
 *          {
 *              // handle file drop
 *              ...
 *          }   // end filesDropped
 *      }); // end FileDrop.Listener
 * </pre></code>
 * <p/>
 * You can specify the border that will appear when files are being dragged by
 * calling the constructor with a <tt>javax.swing.border.Border</tt>. Only
 * <tt>JComponent</tt>s will show any indication with a border.
 * <p/>
 * You can turn on some debugging features by passing a <tt>PrintStream</tt>
 * object (such as <tt>System.out</tt>) into the full constructor. A <tt>null</tt>
 * value will result in no extra debugging information being output.
 * <p/>
 *
 * <p>I'm releasing this code into the Public Domain. Enjoy.
 * </p>
 * <p><em>Original author: Robert Harder, rharder@usa.net</em></p>
 *
 * @author  Robert Harder
 * @author  rharder@usa.net
 * @version 1.0
 */
public class FileDrop {

    private transient javax.swing.border.Border normalBorder;

    private transient java.awt.dnd.DropTargetListener dropListener;

    /**
     * Discover if the running JVM is modern enough to have drag and drop.
     */
    private static Boolean supportsDnD;

    // Default border color
    private static java.awt.Color defaultBorderColor = new java.awt.Color(0f, 0f, 1f, 0.25f);

    /**
     * Constructs a {@link FileDrop} with a default light-blue border
     * and, if <var>c</var> is a {@link java.awt.Container}, recursively
     * sets all elements contained within as drop targets, though only
     * the top level container will change borders.
     *
     * @param c Component on which files will be dropped.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.awt.Component c, final Listener listener) {
        this(// Logging stream
        null, // Drop target
        c, // Drag border
        javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, defaultBorderColor), // Recursive
        true, listener);
    }

    // end constructor
    /**
     * Constructor with a default border and the option to recursively set drop targets.
     * If your component is a <tt>java.awt.Container</tt>, then each of its children
     * components will also listen for drops, though only the parent will change borders.
     *
     * @param c Component on which files will be dropped.
     * @param recursive Recursively set children as drop targets.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.awt.Component c, final boolean recursive, final Listener listener) {
        this(// Logging stream
        null, // Drop target
        c, // Drag border
        javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, defaultBorderColor), // Recursive
        recursive, listener);
    }

    // end constructor
    /**
     * Constructor with a default border and debugging optionally turned on.
     * With Debugging turned on, more status messages will be displayed to
     * <tt>out</tt>. A common way to use this constructor is with
     * <tt>System.out</tt> or <tt>System.err</tt>. A <tt>null</tt> value for
     * the parameter <tt>out</tt> will result in no debugging output.
     *
     * @param out PrintStream to record debugging info or null for no debugging.
     * @param c Component on which files will be dropped.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.io.PrintStream out, final java.awt.Component c, final Listener listener) {
        this(// Logging stream
        out, // Drop target
        c, javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, defaultBorderColor), // Recursive
        false, listener);
    }

    // end constructor
    /**
     * Constructor with a default border, debugging optionally turned on
     * and the option to recursively set drop targets.
     * If your component is a <tt>java.awt.Container</tt>, then each of its children
     * components will also listen for drops, though only the parent will change borders.
     * With Debugging turned on, more status messages will be displayed to
     * <tt>out</tt>. A common way to use this constructor is with
     * <tt>System.out</tt> or <tt>System.err</tt>. A <tt>null</tt> value for
     * the parameter <tt>out</tt> will result in no debugging output.
     *
     * @param out PrintStream to record debugging info or null for no debugging.
     * @param c Component on which files will be dropped.
     * @param recursive Recursively set children as drop targets.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.io.PrintStream out, final java.awt.Component c, final boolean recursive, final Listener listener) {
        this(// Logging stream
        out, // Drop target
        c, // Drag border
        javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, defaultBorderColor), // Recursive
        recursive, listener);
    }

    // end constructor
    /**
     * Constructor with a specified border
     *
     * @param c Component on which files will be dropped.
     * @param dragBorder Border to use on <tt>JComponent</tt> when dragging occurs.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.awt.Component c, final javax.swing.border.Border dragBorder, final Listener listener) {
        this(// Logging stream
        null, // Drop target
        c, // Drag border
        dragBorder, // Recursive
        false, listener);
    }

    // end constructor
    /**
     * Constructor with a specified border and the option to recursively set drop targets.
     * If your component is a <tt>java.awt.Container</tt>, then each of its children
     * components will also listen for drops, though only the parent will change borders.
     *
     * @param c Component on which files will be dropped.
     * @param dragBorder Border to use on <tt>JComponent</tt> when dragging occurs.
     * @param recursive Recursively set children as drop targets.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.awt.Component c, final javax.swing.border.Border dragBorder, final boolean recursive, final Listener listener) {
        this(null, c, dragBorder, recursive, listener);
    }

    // end constructor
    /**
     * Constructor with a specified border and debugging optionally turned on.
     * With Debugging turned on, more status messages will be displayed to
     * <tt>out</tt>. A common way to use this constructor is with
     * <tt>System.out</tt> or <tt>System.err</tt>. A <tt>null</tt> value for
     * the parameter <tt>out</tt> will result in no debugging output.
     *
     * @param out PrintStream to record debugging info or null for no debugging.
     * @param c Component on which files will be dropped.
     * @param dragBorder Border to use on <tt>JComponent</tt> when dragging occurs.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.io.PrintStream out, final java.awt.Component c, final javax.swing.border.Border dragBorder, final Listener listener) {
        this(// Logging stream
        out, // Drop target
        c, // Drag border
        dragBorder, // Recursive
        false, listener);
    }

    // end constructor
    /**
     * Full constructor with a specified border and debugging optionally turned on.
     * With Debugging turned on, more status messages will be displayed to
     * <tt>out</tt>. A common way to use this constructor is with
     * <tt>System.out</tt> or <tt>System.err</tt>. A <tt>null</tt> value for
     * the parameter <tt>out</tt> will result in no debugging output.
     *
     * @param out PrintStream to record debugging info or null for no debugging.
     * @param c Component on which files will be dropped.
     * @param dragBorder Border to use on <tt>JComponent</tt> when dragging occurs.
     * @param recursive Recursively set children as drop targets.
     * @param listener Listens for <tt>filesDropped</tt>.
     * @since 1.0
     */
    public FileDrop(final java.io.PrintStream out, final java.awt.Component c, final javax.swing.border.Border dragBorder, final boolean recursive, final Listener listener) {
        if (supportsDnD()) {
            // Make a drop listener
            dropListener = new java.awt.dnd.DropTargetListener() {

                public void dragEnter(java.awt.dnd.DropTargetDragEvent evt) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                // end dragEnter
                public void dragOver(java.awt.dnd.DropTargetDragEvent evt) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                // end dragOver
                public void drop(java.awt.dnd.DropTargetDropEvent evt) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                // end drop
                public void dragExit(java.awt.dnd.DropTargetEvent evt) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                // end dragExit
                public void dropActionChanged(java.awt.dnd.DropTargetDragEvent evt) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            };
            // end DropTargetListener
            // Make the component (and possibly children) drop targets
            makeDropTarget(out, c, recursive);
        } else // end if: supports dnd
        {
            log(out, "FileDrop: Drag and drop is not supported with this JVM");
        }
        // end else: does not support DnD
    }

    // end constructor
    private static boolean supportsDnD() {
        // Static Boolean
        if (supportsDnD == null) {
            boolean support = false;
            try {
                Class arbitraryDndClass = Class.forName("java.awt.dnd.DnDConstants");
                support = true;
            }// end try
             catch (Exception e) {
                support = false;
            }
            // end catch
            supportsDnD = Boolean.valueOf(support);
        }
        // end if: first time through
        return supportsDnD.booleanValue();
    }

    // end supportsDnD
    private void makeDropTarget(final java.io.PrintStream out, final java.awt.Component c, boolean recursive) {
        // Make drop target
        final java.awt.dnd.DropTarget dt = new java.awt.dnd.DropTarget();
        try {
            dt.addDropTargetListener(dropListener);
        }// end try
         catch (java.util.TooManyListenersException e) {
            e.printStackTrace();
            log(out, "FileDrop: Drop will not work due to previous error. Do you have another listener attached?");
        }
        // end catch
        // Listen for hierarchy changes and remove the drop target when the parent gets cleared out.
        c.addHierarchyListener(new java.awt.event.HierarchyListener() {

            public void hierarchyChanged(java.awt.event.HierarchyEvent evt) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // end hierarchy listener
        if (c.getParent() != null)
            new java.awt.dnd.DropTarget(c, dropListener);
        if (recursive && (c instanceof java.awt.Container)) {
            // Get the container
            java.awt.Container cont = (java.awt.Container) c;
            // Get it's components
            java.awt.Component[] comps = cont.getComponents();
            // Set it's components as listeners also
            for (int i = 0; i < comps.length; i++) makeDropTarget(out, comps[i], recursive);
        }
        // end if: recursively set components as listener
    }

    // end dropListener
    /**
     * Determine if the dragged data is a file list.
     */
    private boolean isDragOk(final java.io.PrintStream out, final java.awt.dnd.DropTargetDragEvent evt) {
        boolean ok = false;
        // Get data flavors being dragged
        java.awt.datatransfer.DataFlavor[] flavors = evt.getCurrentDataFlavors();
        // See if any of the flavors are a file list
        int i = 0;
        while (!ok && i < flavors.length) {
            // Is the flavor a file list?
            if (flavors[i].equals(java.awt.datatransfer.DataFlavor.javaFileListFlavor))
                ok = true;
            i++;
        }
        // end while: through flavors
        // If logging is enabled, show data flavors
        if (out != null) {
            if (flavors.length == 0)
                log(out, "FileDrop: no data flavors.");
            for (i = 0; i < flavors.length; i++) log(out, flavors[i].toString());
        }
        // end if: logging enabled
        return ok;
    }

    // end isDragOk
    /**
     * Outputs <tt>message</tt> to <tt>out</tt> if it's not null.
     */
    private static void log(java.io.PrintStream out, String message) {
        // Log message if requested
        if (out != null)
            out.println(message);
    }

    // end log
    public static boolean remove(java.awt.Component c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // end remove
    public static boolean remove(java.io.PrintStream out, java.awt.Component c, boolean recursive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // end remove
    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // end main
    /* ********  I N N E R   I N T E R F A C E   L I S T E N E R  ******** */
    /**
     * Implement this inner interface to listen for when files are dropped. For example
     * your class declaration may begin like this:
     * <code><pre>
     *      public class MyClass implements FileDrop.Listener
     *      ...
     *      public void filesDropped( java.io.File[] files )
     *      {
     *          ...
     *      }   // end filesDropped
     *      ...
     * </pre></code>
     *
     * @since 1.0
     */
    public interface Listener {

        /**
         * This method is called when files have been successfully dropped.
         *
         * @param files An array of <tt>File</tt>s that were dropped.
         * @since 1.0
         */
        public abstract void filesDropped(java.io.File[] files);
    }
    // end inner-interface Listener
}
// end class FileDrop
