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
package org.locationtech.jtstest.testbuilder;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Vector;
import javax.swing.ImageIcon;
import javax.swing.event.TreeModelListener;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreePath;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jtstest.testbuilder.geom.GeometryUtil;

public class GeometryTreeModel implements TreeModel {

    public static Comparator<GeometricObjectNode> SORT_AREA_ASC = new AreaComparator(false);

    public static Comparator<GeometricObjectNode> SORT_AREA_DESC = new AreaComparator(true);

    public static Comparator<GeometricObjectNode> SORT_LEN_ASC = new LengthComparator(false);

    public static Comparator<GeometricObjectNode> SORT_LEN_DESC = new LengthComparator(true);

    public static Comparator<GeometricObjectNode> SORT_NUMPTS_ASC = new NumPointsComparator(false);

    public static Comparator<GeometricObjectNode> SORT_NUMPTS_DESC = new NumPointsComparator(true);

    private Vector<TreeModelListener> treeModelListeners = new Vector<TreeModelListener>();

    private GeometricObjectNode rootGeom;

    public GeometryTreeModel(Geometry geom, int source, Comparator comp) {
        rootGeom = GeometryNode.create(geom, new GeometryContext(source, comp));
    }

    // ////////////// TreeModel interface implementation ///////////////////////
    public void addTreeModelListener(TreeModelListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getChild(Object parent, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getChildCount(Object parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndexOfChild(Object parent, Object child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLeaf(Object node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeTreeModelListener(TreeModelListener l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void valueForPathChanged(TreePath path, Object newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class AreaComparator implements Comparator<GeometricObjectNode> {

        private int dirFactor;

        public AreaComparator(boolean direction) {
            this.dirFactor = direction ? 1 : -1;
        }

        @Override
        public int compare(GeometricObjectNode o1, GeometricObjectNode o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LengthComparator implements Comparator<GeometricObjectNode> {

        private int dirFactor;

        public LengthComparator(boolean direction) {
            this.dirFactor = direction ? 1 : -1;
        }

        @Override
        public int compare(GeometricObjectNode o1, GeometricObjectNode o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class NumPointsComparator implements Comparator<GeometricObjectNode> {

        private int dirFactor;

        public NumPointsComparator(boolean direction) {
            this.dirFactor = direction ? 1 : -1;
        }

        @Override
        public int compare(GeometricObjectNode o1, GeometricObjectNode o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

abstract class GeometricObjectNode {

    protected static String indexString(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String sizeString(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int index = -1;

    protected String text = "";

    public GeometricObjectNode(String text) {
        this.text = text;
    }

    public void setIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract ImageIcon getIcon();

    public abstract Geometry getGeometry();

    public abstract boolean isLeaf();

    public abstract GeometricObjectNode getChildAt(int index);

    public abstract int getChildCount();

    public abstract int getIndexOfChild(GeometricObjectNode child);
}

class GeometryContext {

    int source = 0;

    private Comparator comp;

    GeometryContext(int source) {
        this.source = source;
    }

    public GeometryContext(int source, Comparator comp) {
        this.source = source;
        this.comp = comp;
    }

    public Comparator getComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSorted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

abstract class GeometryNode extends GeometricObjectNode {

    public static GeometryNode create(Geometry geom, GeometryContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GeometryContext context;

    private boolean isLeaf;

    protected List<GeometricObjectNode> children = null;

    public GeometryNode(Geometry geom, GeometryContext context) {
        this(geom, 0, null, context);
    }

    public GeometryNode(Geometry geom, int size, String tag, GeometryContext context) {
        super(geometryText(geom, size, tag));
        this.context = context;
        if (geom.isEmpty()) {
            isLeaf = true;
        }
    }

    private static String geometryText(Geometry geom, int size, String tag) {
        StringBuilder buf = new StringBuilder();
        if (tag != null && tag.length() > 0) {
            buf.append(tag + " : ");
        }
        buf.append(geom.getGeometryType());
        if (geom.isEmpty()) {
            buf.append(" EMPTY");
        } else {
            if (size > 0) {
                buf.append(" " + sizeString(size));
            }
        }
        String metrics = GeometryUtil.metricsSummary(geom);
        if (metrics.length() > 0) {
            buf.append("  -  ");
        }
        buf.append(metrics);
        return buf.toString();
    }

    public boolean isLeaf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ImageIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeometricObjectNode getChildAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getChildCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndexOfChild(GeometricObjectNode child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Lazily creates child nodes
     */
    private void populateChildren() {
        // already initialized
        if (children != null)
            return;
        children = new ArrayList<GeometricObjectNode>();
        fillChildren();
    }

    protected abstract void fillChildren();
}

class PolygonNode extends GeometryNode {

    Polygon poly;

    PolygonNode(Polygon poly, GeometryContext context) {
        super(poly, poly.getNumPoints(), null, context);
        this.poly = poly;
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ImageIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

class LineStringNode extends GeometryNode {

    private LineString line;

    public LineStringNode(LineString line, GeometryContext context) {
        super(line, line.getNumPoints(), null, context);
        this.line = line;
    }

    public LineStringNode(LineString line, String tag, GeometryContext context) {
        super(line, line.getNumPoints(), tag, context);
        this.line = line;
    }

    public ImageIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void populateChildren(Coordinate[] pt) {
        Envelope env = line.getEnvelopeInternal();
        for (int i = 0; i < pt.length; i++) {
            double dist = Double.NaN;
            if (i < pt.length - 1)
                dist = pt[i].distance(pt[i + 1]);
            GeometricObjectNode node = CoordinateNode.create(pt[i], i, dist);
            children.add(node);
        }
    }
}

class LinearRingNode extends LineStringNode {

    public LinearRingNode(LinearRing ring, GeometryContext context) {
        super(ring, context);
    }

    public LinearRingNode(LinearRing ring, String tag, GeometryContext context) {
        super(ring, tag, context);
    }

    public ImageIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

class PointNode extends GeometryNode {

    Point pt;

    public PointNode(Point p, GeometryContext context) {
        super(p, context);
        pt = p;
    }

    public ImageIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

class GeometryCollectionNode extends GeometryNode {

    GeometryCollection coll;

    GeometryCollectionNode(GeometryCollection coll, GeometryContext context) {
        super(coll, coll.getNumGeometries(), null, context);
        this.coll = coll;
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ImageIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

/**
 * Coordinate is the only leaf node now, but could be
 * refactored into a LeafNode class.
 *
 * @author Martin Davis
 */
class CoordinateNode extends GeometricObjectNode {

    public static CoordinateNode create(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoordinateNode create(Coordinate p, int i, double distPrev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static DecimalFormat fmt = new DecimalFormat("0.#################", new DecimalFormatSymbols());

    private static String label(Coordinate coord, int i, double distPrev) {
        String lbl = fmt.format(coord.x) + "   " + fmt.format(coord.y);
        if (!Double.isNaN(distPrev)) {
            lbl += "  --  dist: " + distPrev;
        }
        return lbl;
    }

    Coordinate coord;

    public CoordinateNode(Coordinate coord) {
        this(coord, 0, Double.NaN);
    }

    public CoordinateNode(Coordinate coord, int i, double distPrev) {
        super(label(coord, i, distPrev));
        this.coord = coord;
        this.index = i;
    }

    public ImageIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLeaf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GeometricObjectNode getChildAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getChildCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getIndexOfChild(GeometricObjectNode child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
