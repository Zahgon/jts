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

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.Location;
import org.locationtech.jtstest.testbuilder.model.TestCaseEdit;

/**
 * @version 1.7
 */
public class RelatePanel extends JPanel {

    TestCaseEdit testCase;

    StringBuffer buf = new StringBuffer("X");

    // buffer to turn chars into strings
    //-------------------------------------
    Border border1;

    Border border2;

    JPanel jPanel2 = new JPanel();

    JLabel lblCrosses = new JLabel();

    JLabel equalsAB = new JLabel();

    JLabel lblWithin = new JLabel();

    JLabel containsBA = new JLabel();

    JLabel lblTouches = new JLabel();

    JLabel containsAB = new JLabel();

    GridBagLayout gridBagLayout1 = new GridBagLayout();

    JLabel equalsBA = new JLabel();

    JLabel lblPredBA = new JLabel();

    JLabel lblPredAB = new JLabel();

    JPanel predicates = new JPanel();

    JLabel lblIntersects = new JLabel();

    JLabel lblDisjoint = new JLabel();

    JLabel lblOverlaps = new JLabel();

    JLabel lblEquals = new JLabel();

    JLabel lblContains = new JLabel();

    JLabel disjointAB = new JLabel();

    JLabel disjointBA = new JLabel();

    JLabel intersectsAB = new JLabel();

    JLabel intersectsBA = new JLabel();

    JLabel touchesAB = new JLabel();

    JLabel touchesBA = new JLabel();

    JLabel crossesAB = new JLabel();

    JLabel crossesBA = new JLabel();

    JLabel withinAB = new JLabel();

    JLabel withinBA = new JLabel();

    JLabel overlapsAB = new JLabel();

    JLabel overlapsBA = new JLabel();

    GridBagLayout gridBagLayout3 = new GridBagLayout();

    JPanel jPanel3 = new JPanel();

    JLabel relateIE = new JLabel();

    JLabel relateIB = new JLabel();

    GridBagLayout gridBagLayout2 = new GridBagLayout();

    JPanel jPanel1 = new JPanel();

    JLabel jLabel14 = new JLabel();

    JLabel jLabel13 = new JLabel();

    JLabel jLabel12 = new JLabel();

    JLabel jLabel11 = new JLabel();

    JLabel jLabel10 = new JLabel();

    JTextField txtAB = new JTextField();

    JLabel jLabel23 = new JLabel();

    JLabel relateBI = new JLabel();

    JLabel jLabel22 = new JLabel();

    JLabel relateEI = new JLabel();

    JLabel jLabel21 = new JLabel();

    JLabel jLabel20 = new JLabel();

    JLabel relateBE = new JLabel();

    JLabel relateEE = new JLabel();

    JTextField txtBA = new JTextField();

    JLabel relateBB = new JLabel();

    JLabel jLabel9 = new JLabel();

    JLabel relateEB = new JLabel();

    JLabel jLabel8 = new JLabel();

    JLabel jLabel7 = new JLabel();

    JLabel relateII = new JLabel();

    TitledBorder titledBorder1;

    JLabel tickCrossLabel = new JLabel();

    GridBagLayout gridBagLayout4 = new GridBagLayout();

    JPanel matrixPanel = new JPanel();

    GridBagLayout gridBagLayout5 = new GridBagLayout();

    Border border3;

    private final ImageIcon tickIcon = new ImageIcon(this.getClass().getResource("tickShaded.gif"));

    private final ImageIcon crossIcon = new ImageIcon(this.getClass().getResource("crossShaded.gif"));

    private final ImageIcon clearIcon = new ImageIcon(this.getClass().getResource("clear.gif"));

    private DocumentListener expectedImDocumentListener = new DocumentListener() {

        public void insertUpdate(DocumentEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void removeUpdate(DocumentEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void changedUpdate(DocumentEvent e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private JLabel coversAB = new JLabel();

    private JLabel coversBA = new JLabel();

    private JLabel lblCoveredBy = new JLabel();

    private JLabel lblCovers = new JLabel();

    private JLabel coveredByAB = new JLabel();

    private JLabel coveredByBA = new JLabel();

    public RelatePanel() {
        try {
            jbInit();
            clearResults();
            //expectedImTextField.getDocument().addDocumentListener(expectedImDocumentListener);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void setTestCase(TestCaseEdit testCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void runTests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setRelateLabel(JLabel lbl, int imValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Color CLR_TRUE = Color.GREEN.darker().darker();

    private static Color CLR_FALSE = Color.RED.darker();

    void setPredicate(JLabel lbl, boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void jbInit() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addPredicate(String name, JLabel lblName, JLabel valueAB, JLabel valueBA, int row) {
        addPredicateName(name, lblName, row);
        addPredicateValue(valueAB, 1, row);
        addPredicateValue(valueBA, 2, row);
    }

    private void addPredicateName(String name, JLabel lbl, int y) {
        lbl.setText(name);
        lbl.setToolTipText("");
        lbl.setForeground(Color.blue);
        lbl.setFont(new java.awt.Font("Dialog", 1, 12));
        predicates.add(lbl, new GridBagConstraints(0, y, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 5, 0, 10), 0, 0));
    }

    private void addPredicateValue(JLabel lbl, int x, int y) {
        lbl.setFont(new java.awt.Font("Dialog", 1, 12));
        lbl.setText("-");
        predicates.add(lbl, new GridBagConstraints(x, y, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    }

    private void setDivider(JLabel lbl) {
        lbl.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY));
    }

    private void expectedIntersectionMatrixChanged() {
        /*
    if (expectedImTextField.getText().length() == 9) {
      testCase.setExpectedIntersectionMatrix(expectedImTextField.getText());
    }
    */
    }
}
