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

import java.awt.Dimension;
import java.awt.Point;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.text.NumberFormat;
import org.locationtech.jts.awt.PointTransformation;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.math.MathUtil;
import org.locationtech.jtstest.testbuilder.GeometryEditPanel;

/**
 * Maintains the information associated with mapping
 * the model view to the screen
 *
 * @author Martin Davis
 */
public class Viewport implements PointTransformation {

    private static double INITIAL_SCALE = 1.0;

    private static int INITIAL_ORIGIN_X = -10;

    private static int INITIAL_ORIGIN_Y = -10;

    private GeometryEditPanel panel;

    /**
     * Origin of view in model space
     */
    private Point2D originInModel = new Point2D.Double(INITIAL_ORIGIN_X, INITIAL_ORIGIN_Y);

    /**
     * The scale is the factor which model distance
     * is multiplied by to get view distance
     */
    private double scale = 1;

    private PrecisionModel scalePM = new PrecisionModel(scale);

    private NumberFormat scaleFormat;

    private Envelope viewEnvInModel;

    private AffineTransform modelToViewTransform;

    private java.awt.geom.Point2D.Double srcPt = new java.awt.geom.Point2D.Double(0, 0);

    private java.awt.geom.Point2D.Double destPt = new java.awt.geom.Point2D.Double(0, 0);

    private Dimension viewSize;

    public Viewport(GeometryEditPanel panel) {
        this.panel = panel;
        setScaleNoUpdate(1.0);
    }

    private void viewUpdated() {
        panel.forceRepaint();
    }

    public Envelope getModelEnv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Envelope getViewEnv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setScaleNoUpdate(double scale) {
        this.scale = snapScale(scale);
        scalePM = new PrecisionModel(this.scale);
        scaleFormat = NumberFormat.getInstance();
        int fracDigits = (int) (MathUtil.log10(this.scale));
        if (fracDigits < 0)
            fracDigits = 0;
        //System.out.println("scale = " + this.scale);
        //System.out.println("fracdigits = " + fracDigits);
        scaleFormat.setMaximumFractionDigits(fracDigits);
        // don't show commas
        scaleFormat.setGroupingUsed(false);
    }

    private void setScale(double scale) {
        setScaleNoUpdate(scale);
        update();
    }

    private void setOrigin(double viewOriginX, double viewOriginY) {
        this.originInModel = new Point2D.Double(viewOriginX, viewOriginY);
        update();
    }

    public NumberFormat getScaleFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final double ROUND_ERROR_REMOVAL = 0.00000001;

    /**
     * Snaps scale to nearest multiple of 2, 5 or 10.
     * This ensures that model coordinates entered
     * via the geometry view
     * don't carry more precision than the zoom level warrants.
     *
     * @param scaleRaw
     * @return
     */
    private static double snapScale(double scaleRaw) {
        double scale = snapScaleToSingleDigitPrecision(scaleRaw);
        return scale;
    }

    private static double snapScaleToSingleDigitPrecision(double scaleRaw) {
        // if the rounding error is not nudged, snapping can "stick" at some values
        double pow10 = Math.floor(MathUtil.log10(scaleRaw) + ROUND_ERROR_REMOVAL);
        double nearestLowerPow10 = Math.pow(10, pow10);
        int scaleDigit = (int) ((scaleRaw + +ROUND_ERROR_REMOVAL) / nearestLowerPow10);
        double scale = scaleDigit * nearestLowerPow10;
        //System.out.println("requested scale = " + scaleRaw + " scale = " + scale  + "   Pow10 = " + pow10);
        return scale;
    }

    /**
     * Not used - scaling to multiples of 10,5,2 is too coarse.
     *
     * @param scaleRaw
     * @return
     */
    private static double snapScaleTo_10_2_5(double scaleRaw) {
        // if the rounding error is not nudged, snapping can "stick" at some values
        double pow10 = Math.floor(MathUtil.log10(scaleRaw) + ROUND_ERROR_REMOVAL);
        double scaleRoundedToPow10 = Math.pow(10, pow10);
        double scale = scaleRoundedToPow10;
        // rounding to a power of 10 is too coarse, so allow some finer gradations
        //*
        if (3.5 * scaleRoundedToPow10 <= scaleRaw)
            scale = 5 * scaleRoundedToPow10;
        else if (2 * scaleRoundedToPow10 <= scaleRaw)
            scale = 2 * scaleRoundedToPow10;
        //*/
        //System.out.println("requested scale = " + scaleRaw + " scale = " + scale  + "   Pow10 = " + pow10);
        return scale;
    }

    public boolean intersectsInModel(Envelope env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersectsInModel(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point2D toModel(Point2D viewPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Coordinate toModelCoordinate(Point2D viewPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void transform(Coordinate modelCoordinate, Point2D point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point2D toView(Coordinate modelCoordinate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point2D toView(Point2D modelPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Point2D toView(Point2D modelPt, Point2D viewPt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double toModel(double viewDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double toView(double modelDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(Dimension viewSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void update() {
        updateModelToViewTransform();
        viewEnvInModel = computeEnvelopeInModel();
        viewUpdated();
    }

    private void updateModelToViewTransform() {
        modelToViewTransform = new AffineTransform();
        modelToViewTransform.translate(0, viewSize.height);
        modelToViewTransform.scale(1, -1);
        modelToViewTransform.scale(scale, scale);
        modelToViewTransform.translate(-originInModel.getX(), -originInModel.getY());
    }

    public AffineTransform getModelToViewTransform() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomToInitialExtent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoom(Envelope zoomEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoomPan(double dx, double dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void zoom(Point2D zoomPt, double zoomScale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double getWidthInModel() {
        return toModel(viewSize.width);
    }

    private double getHeightInModel() {
        return toModel(viewSize.height);
    }

    public Point2D getLowerLeftCornerInModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getHeightInView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getWidthInView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Envelope computeEnvelopeInModel() {
        return new Envelope(originInModel.getX(), originInModel.getX() + getWidthInModel(), originInModel.getY(), originInModel.getY() + getHeightInModel());
    }

    public boolean containsInModel(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsInModel(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Point2D p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int MIN_GRID_RESOLUTION_PIXELS = 2;

    public int gridMagnitudeModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrecisionModel getGridPrecisionModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getGridSizeModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
