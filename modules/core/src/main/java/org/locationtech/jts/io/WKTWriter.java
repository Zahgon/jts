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

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.EnumSet;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.util.Assert;

/**
 * Writes the Well-Known Text representation of a {@link Geometry}.
 * The Well-Known Text format is defined in the
 * OGC <a href="http://www.opengis.org/techno/specs.htm">
 * <i>Simple Features Specification for SQL</i></a>.
 * See {@link WKTReader} for a formal specification of the format syntax.
 * <p>
 * The <code>WKTWriter</code> outputs coordinates rounded to the precision
 * model. Only the maximum number of decimal places
 * necessary to represent the ordinates to the required precision will be
 * output.
 * <p>
 * The SFS WKT spec does not define a special tag for {@link LinearRing}s.
 * Under the spec, rings are output as <code>LINESTRING</code>s.
 * In order to allow precisely specifying constructed geometries,
 * JTS also supports a non-standard <code>LINEARRING</code> tag which is used
 * to output LinearRings.
 *
 * @version 1.7
 * @see WKTReader
 */
public class WKTWriter {

    public static String toPoint(Coordinate p0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toLineString(CoordinateSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toLineString(Coordinate[] coord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toLineString(Coordinate p0, Coordinate p1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(Coordinate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String format(double x, double y) {
        return OrdinateFormat.DEFAULT.format(x) + " " + OrdinateFormat.DEFAULT.format(y);
    }

    private static final int INDENT = 2;

    private static final int OUTPUT_DIMENSION = 2;

    /**
     *   Creates the <code>DecimalFormat</code> used to write <code>double</code>s
     *   with a sufficient number of decimal places.
     *
     * @param  precisionModel  the <code>PrecisionModel</code> used to determine
     *       the number of decimal places to write.
     * @return                 a <code>DecimalFormat</code> that write <code>double</code>
     *       s without scientific notation.
     */
    private static OrdinateFormat createFormatter(PrecisionModel precisionModel) {
        return OrdinateFormat.create(precisionModel.getMaximumSignificantDigits());
    }

    /**
     *   Returns a <code>String</code> of repeated characters.
     *
     * @param  ch     the character to repeat
     * @param  count  the number of times to repeat the character
     * @return        a <code>String</code> of characters
     */
    private static String stringOfChar(char ch, int count) {
        StringBuilder buf = new StringBuilder(count);
        for (int i = 0; i < count; i++) {
            buf.append(ch);
        }
        return buf.toString();
    }

    /**
     * A filter implementation to test if a coordinate sequence actually has
     * meaningful values for an ordinate bit-pattern
     */
    private class CheckOrdinatesFilter implements CoordinateSequenceFilter {

        private final EnumSet<Ordinate> checkOrdinateFlags;

        private final EnumSet<Ordinate> outputOrdinates;

        /**
         * Creates an instance of this class
         *
         * @param checkOrdinateFlags the index for the ordinates to test.
         */
        private CheckOrdinatesFilter(EnumSet<Ordinate> checkOrdinateFlags) {
            this.outputOrdinates = EnumSet.of(Ordinate.X, Ordinate.Y);
            this.checkOrdinateFlags = checkOrdinateFlags;
        }

        public void filter(CoordinateSequence seq, int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isGeometryChanged() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        EnumSet<Ordinate> getOutputOrdinates() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private EnumSet<Ordinate> outputOrdinates;

    private final int outputDimension;

    private PrecisionModel precisionModel = null;

    private OrdinateFormat ordinateFormat = null;

    private boolean isFormatted = false;

    private int coordsPerLine = -1;

    private String indentTabStr;

    /**
     * Creates a new WKTWriter with default settings
     */
    public WKTWriter() {
        this(OUTPUT_DIMENSION);
    }

    /**
     * Creates a writer that writes {@link Geometry}s with
     * the given output dimension (2 to 4).
     * The output follows the following rules:
     * <ul>
     *   <li>If the specified <b>output dimension is 3</b> and the <b>z is measure flag
     *   is set to true</b>, the Z value of coordinates will be written if it is present
     * (i.e. if it is not <code>Double.NaN</code>)</li>
     *   <li>If the specified <b>output dimension is 3</b> and the <b>z is measure flag
     *   is set to false</b>, the Measure value of coordinates will be written if it is present
     * (i.e. if it is not <code>Double.NaN</code>)</li>
     *   <li>If the specified <b>output dimension is 4</b>, the Z value of coordinates will
     *   be written even if it is not present when the Measure value is present. The Measure
     *   value of coordinates will be written if it is present
     * (i.e. if it is not <code>Double.NaN</code>)</li>
     * </ul>
     * See also {@link #setOutputOrdinates(EnumSet)}
     *
     * @param outputDimension the coordinate dimension to output (2 to 4)
     */
    public WKTWriter(int outputDimension) {
        setTab(INDENT);
        this.outputDimension = outputDimension;
        if (outputDimension < 2 || outputDimension > 4)
            throw new IllegalArgumentException("Invalid output dimension (must be 2 to 4)");
        this.outputOrdinates = EnumSet.of(Ordinate.X, Ordinate.Y);
        if (outputDimension > 2)
            outputOrdinates.add(Ordinate.Z);
        if (outputDimension > 3)
            outputOrdinates.add(Ordinate.M);
    }

    public void setFormatted(boolean isFormatted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxCoordinatesPerLine(int coordsPerLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTab(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutputOrdinates(EnumSet<Ordinate> outputOrdinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnumSet<Ordinate> getOutputOrdinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrecisionModel(PrecisionModel precisionModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String write(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void write(Geometry geometry, Writer writer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String writeFormatted(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFormatted(Geometry geometry, Writer writer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *   Converts a <code>Geometry</code> to its Well-known Text representation.
     *
     * @param  geometry  a <code>Geometry</code> to process
     */
    private void writeFormatted(Geometry geometry, boolean useFormatting, Writer writer) throws IOException {
        OrdinateFormat formatter = getFormatter(geometry);
        // append the WKT
        appendGeometryTaggedText(geometry, useFormatting, writer, formatter);
    }

    private OrdinateFormat getFormatter(Geometry geometry) {
        // if present use the cached formatter
        if (ordinateFormat != null)
            return ordinateFormat;
        // no precision model was specified, so use the geometry's
        PrecisionModel pm = geometry.getPrecisionModel();
        OrdinateFormat formatter = createFormatter(pm);
        return formatter;
    }

    /**
     *  Converts a <code>Geometry</code> to &lt;Geometry Tagged Text&gt; format,
     *  then appends it to the writer.
     *
     * @param  geometry           the <code>Geometry</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendGeometryTaggedText(Geometry geometry, boolean useFormatting, Writer writer, OrdinateFormat formatter) throws IOException {
        // evaluate the ordinates actually present in the geometry
        CheckOrdinatesFilter cof = new CheckOrdinatesFilter(this.outputOrdinates);
        geometry.apply(cof);
        // Append the WKT
        appendGeometryTaggedText(geometry, cof.getOutputOrdinates(), useFormatting, 0, writer, formatter);
    }

    /**
     *  Converts a <code>Geometry</code> to &lt;Geometry Tagged Text&gt; format,
     *  then appends it to the writer.
     *
     * @param  geometry           the <code>Geometry</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendGeometryTaggedText(Geometry geometry, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        indent(useFormatting, level, writer);
        if (geometry instanceof Point) {
            appendPointTaggedText((Point) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else if (geometry instanceof LinearRing) {
            appendLinearRingTaggedText((LinearRing) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else if (geometry instanceof LineString) {
            appendLineStringTaggedText((LineString) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else if (geometry instanceof Polygon) {
            appendPolygonTaggedText((Polygon) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else if (geometry instanceof MultiPoint) {
            appendMultiPointTaggedText((MultiPoint) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else if (geometry instanceof MultiLineString) {
            appendMultiLineStringTaggedText((MultiLineString) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else if (geometry instanceof MultiPolygon) {
            appendMultiPolygonTaggedText((MultiPolygon) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else if (geometry instanceof GeometryCollection) {
            appendGeometryCollectionTaggedText((GeometryCollection) geometry, outputOrdinates, useFormatting, level, writer, formatter);
        } else {
            Assert.shouldNeverReachHere("Unsupported Geometry implementation:" + geometry.getClass());
        }
    }

    /**
     *  Converts a <code>Coordinate</code> to &lt;Point Tagged Text&gt; format,
     *  then appends it to the writer.
     *
     * @param  point           the <code>Point</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter          the formatter to use when writing numbers
     */
    private void appendPointTaggedText(Point point, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.POINT);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendSequenceText(point.getCoordinateSequence(), outputOrdinates, useFormatting, level, false, writer, formatter);
    }

    /**
     *  Converts a <code>LineString</code> to &lt;LineString Tagged Text&gt;
     *  format, then appends it to the writer.
     *
     * @param  lineString  the <code>LineString</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendLineStringTaggedText(LineString lineString, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.LINESTRING);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendSequenceText(lineString.getCoordinateSequence(), outputOrdinates, useFormatting, level, false, writer, formatter);
    }

    /**
     *  Converts a <code>LinearRing</code> to &lt;LinearRing Tagged Text&gt;
     *  format, then appends it to the writer.
     *
     * @param  linearRing  the <code>LinearRing</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendLinearRingTaggedText(LinearRing linearRing, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.LINEARRING);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendSequenceText(linearRing.getCoordinateSequence(), outputOrdinates, useFormatting, level, false, writer, formatter);
    }

    /**
     *  Converts a <code>Polygon</code> to &lt;Polygon Tagged Text&gt; format,
     *  then appends it to the writer.
     *
     * @param  polygon  the <code>Polygon</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendPolygonTaggedText(Polygon polygon, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.POLYGON);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendPolygonText(polygon, outputOrdinates, useFormatting, level, false, writer, formatter);
    }

    /**
     *  Converts a <code>MultiPoint</code> to &lt;MultiPoint Tagged Text&gt;
     *  format, then appends it to the writer.
     *
     * @param  multipoint  the <code>MultiPoint</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendMultiPointTaggedText(MultiPoint multipoint, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.MULTIPOINT);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendMultiPointText(multipoint, outputOrdinates, useFormatting, level, writer, formatter);
    }

    /**
     *  Converts a <code>MultiLineString</code> to &lt;MultiLineString Tagged
     *  Text&gt; format, then appends it to the writer.
     *
     * @param  multiLineString  the <code>MultiLineString</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendMultiLineStringTaggedText(MultiLineString multiLineString, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.MULTILINESTRING);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendMultiLineStringText(multiLineString, outputOrdinates, useFormatting, level, /*false, */
        writer, formatter);
    }

    /**
     *  Converts a <code>MultiPolygon</code> to &lt;MultiPolygon Tagged Text&gt;
     *  format, then appends it to the writer.
     *
     * @param  multiPolygon  the <code>MultiPolygon</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendMultiPolygonTaggedText(MultiPolygon multiPolygon, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.MULTIPOLYGON);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendMultiPolygonText(multiPolygon, outputOrdinates, useFormatting, level, writer, formatter);
    }

    /**
     *  Converts a <code>GeometryCollection</code> to &lt;GeometryCollection
     *  Tagged Text&gt; format, then appends it to the writer.
     *
     * @param  geometryCollection  the <code>GeometryCollection</code> to process
     * @param  useFormatting      flag indicating that the output should be formatted
     * @param  level              the indentation level
     * @param  writer             the output writer to append to
     * @param  formatter       the <code>DecimalFormatter</code> to use to convert
     *      from a precise coordinate to an external coordinate
     */
    private void appendGeometryCollectionTaggedText(GeometryCollection geometryCollection, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(WKTConstants.GEOMETRYCOLLECTION);
        writer.write(" ");
        appendOrdinateText(outputOrdinates, writer);
        appendGeometryCollectionText(geometryCollection, outputOrdinates, useFormatting, level, writer, formatter);
    }

    /**
     * Appends the i'th coordinate from the sequence to the writer
     * <p>If the {@code seq} has coordinates that are {@link double.NAN}, these are not written, even though
     * {@link #outputDimension} suggests this.
     *
     * @param  seq        the <code>CoordinateSequence</code> to process
     * @param  i          the index of the coordinate to write
     * @param  writer     the output writer to append to
     * @param  formatter  the formatter to use for writing ordinate values
     */
    private void appendCoordinate(CoordinateSequence seq, EnumSet<Ordinate> outputOrdinates, int i, Writer writer, OrdinateFormat formatter) throws IOException {
        writer.write(writeNumber(seq.getX(i), formatter) + " " + writeNumber(seq.getY(i), formatter));
        if (outputOrdinates.contains(Ordinate.Z)) {
            writer.write(" ");
            writer.write(writeNumber(seq.getZ(i), formatter));
        }
        if (outputOrdinates.contains(Ordinate.M)) {
            writer.write(" ");
            writer.write(writeNumber(seq.getM(i), formatter));
        }
    }

    /**
     *   Converts a <code>double</code> to a <code>String</code>, not in scientific
     *   notation.
     *
     * @param  d  the <code>double</code> to convert
     * @return    the <code>double</code> as a <code>String</code>, not in
     *       scientific notation
     */
    private static String writeNumber(double d, OrdinateFormat formatter) {
        return formatter.format(d);
    }

    /**
     * Appends additional ordinate information. This function may
     * <ul>
     *   <li>append 'Z' if in {@code outputOrdinates} the
     *   {@link Ordinate#Z} value is included
     *   </li>
     *   <li>append 'M' if in {@code outputOrdinates} the
     *   {@link Ordinate#M} value is included
     *   </li>
     *   <li> append 'ZM' if in {@code outputOrdinates} the
     *   {@link Ordinate#Z} and
     *   {@link Ordinate#M} values are included
     *   </li>
     * </ul>
     *
     * @param outputOrdinates  a bit-pattern of ordinates to write.
     * @param writer         the output writer to append to.
     * @throws IOException   if an error occurs while using the writer.
     */
    private void appendOrdinateText(EnumSet<Ordinate> outputOrdinates, Writer writer) throws IOException {
        if (outputOrdinates.contains(Ordinate.Z))
            writer.append(WKTConstants.Z);
        if (outputOrdinates.contains(Ordinate.M))
            writer.append(WKTConstants.M);
    }

    /**
     *  Appends all members of a <code>CoordinateSequence</code> to the stream. Each {@code Coordinate} is separated from
     *  another using a colon, the ordinates of a {@code Coordinate} are separated by a space.
     *
     * @param  seq             the <code>CoordinateSequence</code> to process
     * @param  useFormatting   flag indicating that
     * @param  level           the indentation level
     * @param  indentFirst     flag indicating that the first {@code Coordinate} of the sequence should be indented for
     *                         better visibility
     * @param  writer          the output writer to append to
     * @param  formatter       the formatter to use for writing ordinate values.
     */
    private void appendSequenceText(CoordinateSequence seq, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, boolean indentFirst, Writer writer, OrdinateFormat formatter) throws IOException {
        if (seq.size() == 0) {
            writer.write(WKTConstants.EMPTY);
        } else {
            if (indentFirst)
                indent(useFormatting, level, writer);
            writer.write("(");
            for (int i = 0; i < seq.size(); i++) {
                if (i > 0) {
                    writer.write(", ");
                    if (coordsPerLine > 0 && i % coordsPerLine == 0) {
                        indent(useFormatting, level + 1, writer);
                    }
                }
                appendCoordinate(seq, outputOrdinates, i, writer, formatter);
            }
            writer.write(")");
        }
    }

    /**
     *  Converts a <code>Polygon</code> to &lt;Polygon Text&gt; format, then
     *  appends it to the writer.
     *
     * @param  polygon         the <code>Polygon</code> to process
     * @param  useFormatting   flag indicating that
     * @param  level           the indentation level
     * @param  indentFirst     flag indicating that the first {@code Coordinate} of the sequence should be indented for
     *                         better visibility
     * @param  writer          the output writer to append to
     * @param  formatter       the formatter to use for writing ordinate values.
     */
    private void appendPolygonText(Polygon polygon, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, boolean indentFirst, Writer writer, OrdinateFormat formatter) throws IOException {
        if (polygon.isEmpty()) {
            writer.write(WKTConstants.EMPTY);
        } else {
            if (indentFirst)
                indent(useFormatting, level, writer);
            writer.write("(");
            appendSequenceText(polygon.getExteriorRing().getCoordinateSequence(), outputOrdinates, useFormatting, level, false, writer, formatter);
            for (int i = 0; i < polygon.getNumInteriorRing(); i++) {
                writer.write(", ");
                appendSequenceText(polygon.getInteriorRingN(i).getCoordinateSequence(), outputOrdinates, useFormatting, level + 1, true, writer, formatter);
            }
            writer.write(")");
        }
    }

    /**
     *  Converts a <code>MultiPoint</code> to &lt;MultiPoint Text&gt; format, then
     *  appends it to the writer.
     *
     * @param  multiPoint      the <code>MultiPoint</code> to process
     * @param  useFormatting   flag indicating that
     * @param  level           the indentation level
     * @param  writer          the output writer to append to
     * @param  formatter       the formatter to use for writing ordinate values.
     */
    private void appendMultiPointText(MultiPoint multiPoint, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        if (multiPoint.getNumGeometries() == 0) {
            writer.write(WKTConstants.EMPTY);
        } else {
            writer.write("(");
            for (int i = 0; i < multiPoint.getNumGeometries(); i++) {
                if (i > 0) {
                    writer.write(", ");
                    indentCoords(useFormatting, i, level + 1, writer);
                }
                appendSequenceText(((Point) multiPoint.getGeometryN(i)).getCoordinateSequence(), outputOrdinates, useFormatting, level, false, writer, formatter);
            }
            writer.write(")");
        }
    }

    /**
     *  Converts a <code>MultiLineString</code> to &lt;MultiLineString Text&gt;
     *  format, then appends it to the writer.
     *
     * @param  multiLineString  the <code>MultiLineString</code> to process
     * @param  useFormatting    flag indicating that
     * @param  level            the indentation level
     * //@param  indentFirst      flag indicating that the first {@code Coordinate} of the sequence should be indented for
     * //                         better visibility
     * @param  writer           the output writer to append to
     * @param  formatter        the formatter to use for writing ordinate values.
     */
    private void appendMultiLineStringText(MultiLineString multiLineString, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, /*boolean indentFirst, */
    Writer writer, OrdinateFormat formatter) throws IOException {
        if (multiLineString.getNumGeometries() == 0) {
            writer.write(WKTConstants.EMPTY);
        } else {
            int level2 = level;
            boolean doIndent = false;
            writer.write("(");
            for (int i = 0; i < multiLineString.getNumGeometries(); i++) {
                if (i > 0) {
                    writer.write(", ");
                    level2 = level + 1;
                    doIndent = true;
                }
                appendSequenceText(((LineString) multiLineString.getGeometryN(i)).getCoordinateSequence(), outputOrdinates, useFormatting, level2, doIndent, writer, formatter);
            }
            writer.write(")");
        }
    }

    /**
     *  Converts a <code>MultiPolygon</code> to &lt;MultiPolygon Text&gt; format,
     *  then appends it to the writer.
     *
     * @param  multiPolygon  the <code>MultiPolygon</code> to process
     * @param  useFormatting   flag indicating that
     * @param  level           the indentation level
     * @param  writer          the output writer to append to
     * @param  formatter       the formatter to use for writing ordinate values.
     */
    private void appendMultiPolygonText(MultiPolygon multiPolygon, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        if (multiPolygon.getNumGeometries() == 0) {
            writer.write(WKTConstants.EMPTY);
        } else {
            int level2 = level;
            boolean doIndent = false;
            writer.write("(");
            for (int i = 0; i < multiPolygon.getNumGeometries(); i++) {
                if (i > 0) {
                    writer.write(", ");
                    level2 = level + 1;
                    doIndent = true;
                }
                appendPolygonText((Polygon) multiPolygon.getGeometryN(i), outputOrdinates, useFormatting, level2, doIndent, writer, formatter);
            }
            writer.write(")");
        }
    }

    /**
     *  Converts a <code>GeometryCollection</code> to &lt;GeometryCollectionText&gt;
     *  format, then appends it to the writer.
     *
     * @param  geometryCollection  the <code>GeometryCollection</code> to process
     * @param  useFormatting   flag indicating that
     * @param  level           the indentation level
     * @param  writer          the output writer to append to
     * @param  formatter       the formatter to use for writing ordinate values.
     */
    private void appendGeometryCollectionText(GeometryCollection geometryCollection, EnumSet<Ordinate> outputOrdinates, boolean useFormatting, int level, Writer writer, OrdinateFormat formatter) throws IOException {
        if (geometryCollection.getNumGeometries() == 0) {
            writer.write(WKTConstants.EMPTY);
        } else {
            int level2 = level;
            writer.write("(");
            for (int i = 0; i < geometryCollection.getNumGeometries(); i++) {
                if (i > 0) {
                    writer.write(", ");
                    level2 = level + 1;
                }
                appendGeometryTaggedText(geometryCollection.getGeometryN(i), outputOrdinates, useFormatting, level2, writer, formatter);
            }
            writer.write(")");
        }
    }

    private void indentCoords(boolean useFormatting, int coordIndex, int level, Writer writer) throws IOException {
        if (coordsPerLine <= 0 || coordIndex % coordsPerLine != 0)
            return;
        indent(useFormatting, level, writer);
    }

    private void indent(boolean useFormatting, int level, Writer writer) throws IOException {
        if (!useFormatting || level <= 0)
            return;
        writer.write("\n");
        for (int i = 0; i < level; i++) {
            writer.write(indentTabStr);
        }
    }
}
