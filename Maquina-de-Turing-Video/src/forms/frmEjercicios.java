/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package forms;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author luas_lp
 */

public class frmEjercicios extends javax.swing.JFrame {

    /**
     * Creates new form frmPrincipal
     */
    public frmEjercicios() {
        initComponents();
        this.setLocationRelativeTo(null);
        btnCargar.setEnabled(false);
    }

    //declaramos variables globales para el manejo de cadenas 
    String cadenaA1, aux;
    int est = 0, longitud1, longtotal, apuntador = 0;
    String arreglo1[];

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtCadena1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        lblCadena2 = new javax.swing.JLabel();
        btnLeer = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        btnCargar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        lblCadena1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jTextField8 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jTextField10 = new javax.swing.JTextField();
        jTextField11 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField12 = new javax.swing.JTextField();
        jTextField16 = new javax.swing.JTextField();
        jTextField18 = new javax.swing.JTextField();
        jTextField21 = new javax.swing.JTextField();
        jTextField13 = new javax.swing.JTextField();
        jTextField15 = new javax.swing.JTextField();
        jTextField20 = new javax.swing.JTextField();
        jTextField22 = new javax.swing.JTextField();
        jTextField14 = new javax.swing.JTextField();
        jTextField17 = new javax.swing.JTextField();
        jTextField19 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnSalir = new javax.swing.JButton();
        btnImagen = new javax.swing.JButton();
        cmbOp = new javax.swing.JComboBox<>();
        btnRegresar1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel7.setText("Validación de Cadenas");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, -1, 30));

        txtCadena1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCadena1ActionPerformed(evt);
            }
        });
        jPanel1.add(txtCadena1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 160, 310, 30));

        jLabel1.setText("Elección de Expresión");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 140, -1, -1));
        jPanel1.add(lblCadena2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 240, 30, 20));

        btnLeer.setBackground(new java.awt.Color(153, 153, 255));
        btnLeer.setText("1) LEER CADENA");
        btnLeer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLeerActionPerformed(evt);
            }
        });
        jPanel1.add(btnLeer, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 260, 170, 50));

        jLabel9.setFont(new java.awt.Font("sansserif", 0, 48)); // NOI18N
        jLabel9.setText("MAQUINA DE TURING");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, -1, -1));

        btnCargar.setBackground(new java.awt.Color(153, 153, 255));
        btnCargar.setText("2) Paso a Paso");
        btnCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCargar, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 260, 170, 50));

        jLabel4.setText("Ingresar Cadena");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, -1, -1));
        jPanel1.add(lblCadena1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 240, 30, 20));

        jTextField1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.setText("#");
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 330, 30, -1));

        jTextField2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField2.setText("#");
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 330, 30, -1));

        jTextField3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField3.setText("#");
        jPanel1.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 330, 30, -1));

        jTextField4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField4.setText("#");
        jTextField4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField4ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 330, 30, -1));

        jTextField5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField5.setText("#");
        jPanel1.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 330, 30, -1));

        jTextField6.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField6.setText("#");
        jPanel1.add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 330, 30, -1));

        jTextField7.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField7.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField7.setText("#");
        jPanel1.add(jTextField7, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 330, 30, -1));

        jTextField8.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField8.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField8.setText("#");
        jPanel1.add(jTextField8, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 330, 30, -1));

        jTextField9.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField9.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField9.setText("#");
        jPanel1.add(jTextField9, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 330, 30, -1));

        jTextField10.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField10.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField10.setText("#");
        jPanel1.add(jTextField10, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 330, 30, -1));

        jTextField11.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField11.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField11.setText("#");
        jPanel1.add(jTextField11, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 330, 30, -1));

        jLabel6.setFont(new java.awt.Font("Lucida Sans Unicode", 0, 36)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("#");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 380, 60, 40));

        jTextField12.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField12.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField12.setText("-");
        jPanel1.add(jTextField12, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 370, 30, -1));

        jTextField16.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField16.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField16.setText("-");
        jPanel1.add(jTextField16, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 370, 30, -1));

        jTextField18.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField18.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField18.setText("-");
        jPanel1.add(jTextField18, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 370, 30, -1));

        jTextField21.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField21.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField21.setText("-");
        jPanel1.add(jTextField21, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 370, 30, -1));

        jTextField13.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField13.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField13.setText("-");
        jPanel1.add(jTextField13, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 370, 30, -1));

        jTextField15.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField15.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField15.setText("-");
        jPanel1.add(jTextField15, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 370, 30, -1));

        jTextField20.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField20.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField20.setText("-");
        jPanel1.add(jTextField20, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 370, 30, -1));

        jTextField22.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField22.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField22.setText("-");
        jPanel1.add(jTextField22, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 370, 30, -1));

        jTextField14.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField14.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField14.setText("-");
        jPanel1.add(jTextField14, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 370, 30, -1));

        jTextField17.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField17.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField17.setText("-");
        jPanel1.add(jTextField17, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 370, 30, -1));

        jTextField19.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTextField19.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField19.setText("-");
        jPanel1.add(jTextField19, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 370, 30, -1));

        jLabel8.setFont(new java.awt.Font("Lucida Sans Unicode", 0, 36)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Caracteres");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, -1, -1));

        jLabel10.setFont(new java.awt.Font("Lucida Sans Unicode", 0, 24)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Estado:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, 40));

        btnSalir.setBackground(new java.awt.Color(153, 153, 255));
        btnSalir.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        jPanel1.add(btnSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 510, 100, 50));

        btnImagen.setBackground(new java.awt.Color(153, 153, 255));
        btnImagen.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnImagen.setText("Ver Imagen");
        btnImagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImagenActionPerformed(evt);
            }
        });
        jPanel1.add(btnImagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 450, 190, 50));

        cmbOp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "a* b+", "1(010)*1" }));
        jPanel1.add(cmbOp, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 160, 110, 30));

        btnRegresar1.setBackground(new java.awt.Color(153, 153, 255));
        btnRegresar1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnRegresar1.setText("Regresar");
        btnRegresar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresar1ActionPerformed(evt);
            }
        });
        jPanel1.add(btnRegresar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 510, 100, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 625, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 6, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 578, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLeerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLeerActionPerformed
        if (txtCadena1.getText().equals("")) {
            JOptionPane.showMessageDialog(rootPane, "Ingrese cadena");
            return;
        }

        cadenaA1 = txtCadena1.getText();

        longitud1 = cadenaA1.length();

        arreglo1 = new String[longitud1 + 1];

        for (int i = 0; i < longitud1; i++) {
            arreglo1[i] = "" + cadenaA1.charAt(i);
        }

        arreglo1[longitud1] = "#";

        longtotal = longitud1;

        iniciocajas1();

        apuntador = 0;

        est = 0;

        btnCargar.setEnabled(true);
    }//GEN-LAST:event_btnLeerActionPerformed

    //funcion para validar las cadenas binarias
    public static boolean validarCadena(String datos) {
        return datos.matches("a*b+");
    }

    private void btnCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarActionPerformed
        llenarcabezal();

        int opcion = cmbOp.getSelectedIndex();

        switch (opcion) {

            case 0:
                maquina1();
                break;

            case 1:
                maquina2();
                break;
        }
    }//GEN-LAST:event_btnCargarActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void txtCadena1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCadena1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCadena1ActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImagenActionPerformed
        
        int opcion = cmbOp.getSelectedIndex();

        JFrame ventana = new JFrame("Máquina de Turing");

        if (opcion == 0) {

            ventana.setContentPane(new img1());

        } else if (opcion == 1) {

            ventana.setContentPane(new img2());

        }

        ventana.pack();

        ventana.setLocationRelativeTo(null);

        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ventana.setVisible(true);
    }//GEN-LAST:event_btnImagenActionPerformed

    private void btnRegresar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresar1ActionPerformed
        // TODO add your handling code here:
        frmInicio fi = new frmInicio();
        fi.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnRegresar1ActionPerformed

    //funciones
void iniciocajas1() {
    int pos = 0;
    while (pos < longtotal) {
        switch (pos) {
            case 0: {
                jTextField1.setText(arreglo1[0]);
                break;
            }
            case 1: {
                jTextField2.setText(arreglo1[1]);
                break;
            }
            case 2: {
                jTextField3.setText(arreglo1[2]);
                break;
            }
            case 3: {
                jTextField4.setText(arreglo1[3]);
                break;
            }
            case 4: {
                jTextField5.setText(arreglo1[4]);
                break;
            }
            case 5: {
                jTextField6.setText(arreglo1[5]);
                break;
            }
            case 6: {
                jTextField7.setText(arreglo1[6]);
                break;
            }
            case 7: {
                jTextField8.setText(arreglo1[7]);
                break;
            }
            case 8: {
                jTextField9.setText(arreglo1[8]);
                break;
            }
            case 9: {
                jTextField10.setText(arreglo1[9]);
                break;
            }
            case 10: {
                jTextField11.setText(arreglo1[10]);
                break;
            }
        }
        pos++;
    }
    jTextField12.setText("^");
}

void maquina1() {

    switch (est) {

        case 0:
            q0();
            break;

        case 1:
            q1();
            break;

        case 2:
            q2();
            break;

    }
}

void maquina2() {

    switch (est) {

        case 0:
            q0_2();
            break;

        case 1:
            q1_2();
            break;

        case 2:
            q2_2();
            break;

        case 3:
            q3_2();
            break;

        case 4:
            q4_2();
            break;
    }
}

void llenarcabezal() {
    jTextField12.setText("-");
    jTextField13.setText("-");
    jTextField14.setText("-");
    jTextField15.setText("-");
    jTextField16.setText("-");
    jTextField17.setText("-");
    jTextField18.setText("-");
    jTextField19.setText("-");
    jTextField20.setText("-");
    jTextField21.setText("-");
    jTextField22.setText("-");
}

void cabezal() {

    switch (apuntador) {

        case 0:
            jTextField12.setText("^");
            break;

        case 1:
            jTextField13.setText("^");
            break;

        case 2:
            jTextField14.setText("^");
            break;

        case 3:
            jTextField15.setText("^");
            break;

        case 4:
            jTextField16.setText("^");
            break;

        case 5:
            jTextField17.setText("^");
            break;

        case 6:
            jTextField18.setText("^");
            break;

        case 7:
            jTextField19.setText("^");
            break;

        case 8:
            jTextField20.setText("^");
            break;

        case 9:
            jTextField21.setText("^");
            break;

        case 10:
            jTextField22.setText("^");
            break;
    }
    jLabel6.setText("q" + est);
}

void movder() {
    apuntador++;
}

    //estados
void q0() {

    cabezal();

    aux = arreglo1[apuntador];

    if (aux.equals("a")) {

        movder();
        est = 0;

    } else if (aux.equals("b")) {

        movder();
        est = 1;

    } else {

        JOptionPane.showMessageDialog(this, "CADENA INVALIDA");

    }

}

void q1() {
    cabezal();
    aux = arreglo1[apuntador];

    if (aux.equals("b")) {
        movder();
        est = 1;
    } else if (aux.equals("#")) {
        movder();
        est = 2;
    } else {
        JOptionPane.showMessageDialog(this, "CADENA INVALIDA");
    }
}

void q2() {
    cabezal();

    JOptionPane.showMessageDialog(this, "CADENA VALIDA");
}

void q0_2() {

    cabezal();

    aux = arreglo1[apuntador];

    if (aux.equals("1")) {

        movder();
        est = 1;

    } else {

        JOptionPane.showMessageDialog(this, "CADENA INVALIDA");
    }
}

void q1_2() {

    cabezal();

    aux = arreglo1[apuntador];

    if (aux.equals("0")) {

        movder();
        est = 2;

    } else if (aux.equals("1")) {

        movder();
        est = 4;

    } else {

        JOptionPane.showMessageDialog(this, "CADENA INVALIDA");
    }
}

void q2_2() {

    cabezal();

    aux = arreglo1[apuntador];

    if (aux.equals("1")) {

        movder();
        est = 3;

    } else {

        JOptionPane.showMessageDialog(this, "CADENA INVALIDA");
    }
}

void q3_2() {

    cabezal();

    aux = arreglo1[apuntador];

    if (aux.equals("0")) {

        movder();
        est = 1;

    } else {

        JOptionPane.showMessageDialog(this, "CADENA INVALIDA");
    }
}

void q4_2() {

    cabezal();

    aux = arreglo1[apuntador];

    if (aux.equals("#")) {

        JOptionPane.showMessageDialog(this, "CADENA VALIDA");

    } else {
        JOptionPane.showMessageDialog(this, "CADENA INVALIDA");
    }
}

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    /* Set the Nimbus look and feel */
    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
    /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
     */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(frmEjercicios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
        java.util.logging.Logger.getLogger(frmEjercicios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
        java.util.logging.Logger.getLogger(frmEjercicios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(frmEjercicios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }
    //</editor-fold>
    //</editor-fold>

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new frmEjercicios().setVisible(true);
        }
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCargar;
    private javax.swing.JButton btnImagen;
    private javax.swing.JButton btnLeer;
    private javax.swing.JButton btnRegresar1;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox<String> cmbOp;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField14;
    private javax.swing.JTextField jTextField15;
    private javax.swing.JTextField jTextField16;
    private javax.swing.JTextField jTextField17;
    private javax.swing.JTextField jTextField18;
    private javax.swing.JTextField jTextField19;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField20;
    private javax.swing.JTextField jTextField21;
    private javax.swing.JTextField jTextField22;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    private javax.swing.JLabel lblCadena1;
    private javax.swing.JLabel lblCadena2;
    private javax.swing.JTextField txtCadena1;
    // End of variables declaration//GEN-END:variables
}
