package View;
import javax.swing.JTable;
import java.sql.*;
import Controller.ControllerMP;
import com.toedter.calendar.JDateChooser; 

public class MainView extends javax.swing.JFrame {
private ControllerMP controller;
    public MainView() {
        initComponents();
        jDateChooserTanggal.setDateFormatString("yyyy--MM--dd");
        controller = new ControllerMP(this);
        //Tampilin Tabel
        controller.isitable(); 
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
         public void mouseClicked(java.awt.event.MouseEvent evt) {
        controller.isiField(jTable1.getSelectedRow());
    }

});

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollBar1 = new javax.swing.JScrollBar();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextFieldNominal = new javax.swing.JTextField();
        jButtonTambahPemasukan = new javax.swing.JButton();
        jButtonHapusPemasukan = new javax.swing.JButton();
        jButtonTampilPemasukan = new javax.swing.JButton();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaCttPemasukan = new javax.swing.JTextArea();
        jButtonUpdatePemasukan = new javax.swing.JButton();
        jTextFieldID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jDateChooserTanggal = new com.toedter.calendar.JDateChooser();
        jPanel1 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jComboBoxKategori = new javax.swing.JComboBox<>();
        jComboBoxJenis = new javax.swing.JComboBox<>();
        jButtonBack = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 73, -1, -1));

        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Nominal");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 113, -1, -1));

        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Tanggal");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 151, -1, -1));

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Catatan");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, -1, -1));

        jTextFieldNominal.setBackground(new java.awt.Color(255, 255, 255));
        jTextFieldNominal.setForeground(new java.awt.Color(0, 0, 0));
        jTextFieldNominal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldNominalActionPerformed(evt);
            }
        });
        getContentPane().add(jTextFieldNominal, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, 200, -1));

        jButtonTambahPemasukan.setText("Tambah");
        jButtonTambahPemasukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonTambahPemasukanActionPerformed(evt);
            }
        });
        getContentPane().add(jButtonTambahPemasukan, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 30, -1, -1));

        jButtonHapusPemasukan.setText("Hapus");
        jButtonHapusPemasukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonHapusPemasukanActionPerformed(evt);
            }
        });
        getContentPane().add(jButtonHapusPemasukan, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 110, 80, -1));

        jButtonTampilPemasukan.setText("Refresh");
        jButtonTampilPemasukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonTampilPemasukanActionPerformed(evt);
            }
        });
        getContentPane().add(jButtonTampilPemasukan, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 150, -1, -1));

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(jDesktopPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 6, -1, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6", "Title 7"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setMaximumSize(new java.awt.Dimension(2147, 140));
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 10, -1, 270));

        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Transaksi");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, -1));

        jTextAreaCttPemasukan.setBackground(new java.awt.Color(255, 255, 255));
        jTextAreaCttPemasukan.setColumns(20);
        jTextAreaCttPemasukan.setForeground(new java.awt.Color(0, 0, 0));
        jTextAreaCttPemasukan.setRows(5);
        jScrollPane2.setViewportView(jTextAreaCttPemasukan);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 200, 50));

        jButtonUpdatePemasukan.setText("Ubah");
        jButtonUpdatePemasukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUpdatePemasukanActionPerformed(evt);
            }
        });
        getContentPane().add(jButtonUpdatePemasukan, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 70, 80, -1));

        jTextFieldID.setEditable(false);
        jTextFieldID.setBackground(new java.awt.Color(255, 255, 255));
        jTextFieldID.setForeground(new java.awt.Color(0, 0, 0));
        jTextFieldID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldIDActionPerformed(evt);
            }
        });
        getContentPane().add(jTextFieldID, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, 200, -1));

        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Jenis");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, -1, -1));

        jDateChooserTanggal.setBackground(new java.awt.Color(255, 255, 255));
        jDateChooserTanggal.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(jDateChooserTanggal, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 150, 200, -1));

        jPanel1.setBackground(new java.awt.Color(51, 184, 245));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Kategori");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 70, -1, -1));

        jComboBoxKategori.setBackground(new java.awt.Color(255, 255, 255));
        jComboBoxKategori.setForeground(new java.awt.Color(0, 0, 0));
        jComboBoxKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "gaji", "hadiah", "bonus", "pendidikan", "konsumsi", "transportasi", "tempat tinggal", "hiburan" }));
        jComboBoxKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxKategoriActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBoxKategori, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, 203, -1));

        jComboBoxJenis.setBackground(new java.awt.Color(255, 255, 255));
        jComboBoxJenis.setForeground(new java.awt.Color(0, 0, 0));
        jComboBoxJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "pemasukan", "pengeluaran" }));
        jComboBoxJenis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxJenisActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBoxJenis, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 190, 203, -1));

        jButtonBack.setText("Back");
        jButtonBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonBackActionPerformed(evt);
            }
        });
        jPanel1.add(jButtonBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 220, -1, -1));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("ID");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 360));

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonTambahPemasukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonTambahPemasukanActionPerformed
    controller.insert();   
    }//GEN-LAST:event_jButtonTambahPemasukanActionPerformed

    private void jButtonHapusPemasukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHapusPemasukanActionPerformed
    controller.delete();   

    }//GEN-LAST:event_jButtonHapusPemasukanActionPerformed

    private void jButtonBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBackActionPerformed
                new FrameDashboard().setVisible(true);
                this.dispose();
    }//GEN-LAST:event_jButtonBackActionPerformed

    private void jButtonUpdatePemasukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdatePemasukanActionPerformed
    controller.update();    }//GEN-LAST:event_jButtonUpdatePemasukanActionPerformed

    private void jButtonTampilPemasukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonTampilPemasukanActionPerformed
    new MainView().setVisible(true);
    this.dispose();

    }//GEN-LAST:event_jButtonTampilPemasukanActionPerformed

    private void jTextFieldIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldIDActionPerformed

    private void jComboBoxKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxKategoriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxKategoriActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jComboBoxJenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxJenisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxJenisActionPerformed

    private void jTextFieldNominalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNominalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldNominalActionPerformed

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
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JButton jButtonBack;
    private javax.swing.JButton jButtonHapusPemasukan;
    private javax.swing.JButton jButtonTambahPemasukan;
    private javax.swing.JButton jButtonTampilPemasukan;
    private javax.swing.JButton jButtonUpdatePemasukan;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBoxJenis;
    private javax.swing.JComboBox<String> jComboBoxKategori;
    private com.toedter.calendar.JDateChooser jDateChooserTanggal;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollBar jScrollBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextAreaCttPemasukan;
    private javax.swing.JTextField jTextFieldID;
    private javax.swing.JTextField jTextFieldNominal;
    // End of variables declaration//GEN-END:variables

  public javax.swing.JComboBox getjComboBoxKategori() {
    return jComboBoxKategori; 
}

public javax.swing.JComboBox getjComboBoxJenis() {
    return jComboBoxJenis; }

public javax.swing.JTextField getjTextFieldNominal() {
    return jTextFieldNominal;
}

public javax.swing.JTextArea getjTextAreaCatatan() {
    return jTextAreaCttPemasukan;
}
public com.toedter.calendar.JDateChooser getjDateChooserTanggal() {
    return jDateChooserTanggal;
}



public JTable getjTableData() {
    return jTable1;
    
}

public javax.swing.JTextField getjTextFieldID() {
    return jTextFieldID;
}

   

}
