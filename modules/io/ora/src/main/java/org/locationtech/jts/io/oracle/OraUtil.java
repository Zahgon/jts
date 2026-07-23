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
package org.locationtech.jts.io.oracle;

import java.sql.SQLException;
import oracle.jdbc.OracleConnection;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.Datum;
import oracle.sql.NUMBER;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;

/**
 * Utility methods for working with Oracle structures.
 *
 * @author Martin Davis
 */
public class OraUtil {

    public static int toInteger(Datum datum, final int defaultValue) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] toIntArray(ARRAY array, int defaultValue) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] toIntArray(Datum[] data, final int defaultValue) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] toDoubleArray(Datum[] data, final double defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] toDoubleArray(ARRAY array, final double defaultValue) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] toDoubleArray(STRUCT struct, final double defaultValue) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double toDouble(Datum datum, final double defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NUMBER toNUMBER(double number) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ARRAY toARRAY(double[] doubles, String dataType, OracleConnection connection) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ARRAY toARRAY(int[] ints, String dataType, OracleConnection connection) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static STRUCT toSTRUCT(Datum[] attributes, String dataType, OracleConnection connection) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
