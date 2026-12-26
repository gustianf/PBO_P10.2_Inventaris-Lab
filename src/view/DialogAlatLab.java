package view;

import config.KoneksiDB;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
Data Alat Lab (Create & Read)
 */
public class DialogAlatLab extends javax.swing.JDialog {

    private DefaultTableModel tableModel;

    public DialogAlatLab(java.awt.Frame parent, boolean modal, boolean isAdminLab) {
        super(parent, modal);
        initComponents();
        String[] kolom = {"Kode Alat", "Nama Alat", "Prodi Lab", "Stok"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; } // tabel hanya tampilan
        };
        tblAlat.setModel(tableModel);
        int[] lebar = {100, 280, 150, 60};
        for (int i = 0; i < lebar.length; i++) tblAlat.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);

        // Hanya Admin Lab yang dapat menambah data; Pengunjung: read-only
        btnSimpan.setEnabled(isAdminLab);
        btnReset.setEnabled(isAdminLab);
        txtKode.setEnabled(isAdminLab);
        txtNamaAlat.setEnabled(isAdminLab);
        cmbProdi.setEnabled(isAdminLab);
        txtStok.setEnabled(isAdminLab);
        if (!isAdminLab) setTitle("Data Alat Laboratorium (Hanya Baca)");

        setSize(760, 500);
        tampilData();
    }

    private String pesanDb(SQLException e) {
        String state = e.getSQLState();
        if (state != null && state.startsWith("08")) {
            return "Server MySQL tidak dapat dihubungi.\nPastikan Laragon sudah dinyalakan (Start All).";
        }
        return e.getMessage();
    }

    private void tampilData() {
        tableModel.setRowCount(0);
        String filter = String.valueOf(cmbFilter.getSelectedItem());
        boolean semua = filter.equals("Semua Prodi");
        String sql = "SELECT kode_alat, nama_alat, prodi_lab, stok FROM tb_alat_lab"
                   + (semua ? "" : " WHERE prodi_lab = ?") + " ORDER BY kode_alat ASC";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (!semua) ps.setString(1, filter);

            long total = 0;
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] baris = {
                        rs.getString("kode_alat"),
                        rs.getString("nama_alat"),
                        rs.getString("prodi_lab"),
                        rs.getInt("stok")
                    };
                    total += rs.getInt("stok");
                    tableModel.addRow(baris);
                }
            }
            lblTotalStok.setText("Total stok: " + total);
            lblStatusDB.setText("Terhubung ke db_ft_unigal (" + tableModel.getRowCount() + " jenis alat)");
        } catch (SQLException e) {
            lblTotalStok.setText("Total stok: -");
            lblStatusDB.setText("Koneksi Gagal!");
            JOptionPane.showMessageDialog(this,
                "Gagal memuat data:\n" + pesanDb(e),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtKode.setText("");
        txtNamaAlat.setText("");
        cmbProdi.setSelectedIndex(0);
        txtStok.setText("0");
        txtKode.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        lblKode = new javax.swing.JLabel();
        txtKode = new javax.swing.JTextField();
        lblNamaAlat = new javax.swing.JLabel();
        txtNamaAlat = new javax.swing.JTextField();
        lblProdi = new javax.swing.JLabel();
        cmbProdi = new javax.swing.JComboBox<>();
        lblStok = new javax.swing.JLabel();
        txtStok = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnTutup = new javax.swing.JButton();
        lblFilter = new javax.swing.JLabel();
        cmbFilter = new javax.swing.JComboBox<>();
        lblTotalStok = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAlat = new javax.swing.JTable();
        lblStatusDB = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Alat Laboratorium");
        getContentPane().setLayout(new java.awt.GridBagLayout());

        lblKode.setText("Kode Alat");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblKode, gridBagConstraints);

        txtKode.setColumns(12);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(txtKode, gridBagConstraints);

        lblNamaAlat.setText("Nama Alat");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblNamaAlat, gridBagConstraints);

        txtNamaAlat.setColumns(20);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(txtNamaAlat, gridBagConstraints);

        lblProdi.setText("Prodi Lab");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblProdi, gridBagConstraints);

        cmbProdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sistem Informasi", "Teknik Industri", "Teknik Sipil", "Teknik Mesin" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(cmbProdi, gridBagConstraints);

        lblStok.setText("Stok");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblStok, gridBagConstraints);

        txtStok.setText("0");
        txtStok.setColumns(8);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(txtStok, gridBagConstraints);

        btnSimpan.setText("Simpan (INSERT)");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnSimpan, gridBagConstraints);

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnReset, gridBagConstraints);

        btnRefresh.setText("Refresh (SELECT)");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnRefresh, gridBagConstraints);

        btnTutup.setText("Tutup");
        btnTutup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTutupActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnTutup, gridBagConstraints);

        lblFilter.setText("Filter Prodi");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblFilter, gridBagConstraints);

        cmbFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua Prodi", "Sistem Informasi", "Teknik Industri", "Teknik Sipil", "Teknik Mesin" }));
        cmbFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFilterActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(cmbFilter, gridBagConstraints);

        lblTotalStok.setText("Total stok: 0");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblTotalStok, gridBagConstraints);

        jScrollPane1.setViewportView(tblAlat);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(jScrollPane1, gridBagConstraints);

        lblStatusDB.setText("Status DB: -");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 8, 6, 8);
        getContentPane().add(lblStatusDB, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        String kode    = txtKode.getText().trim();
        String nama    = txtNamaAlat.getText().trim();
        String prodi   = String.valueOf(cmbProdi.getSelectedItem());
        String rawStok = txtStok.getText().trim();

        if (kode.isEmpty() || nama.isEmpty() || rawStok.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!",
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (kode.length() > 15 || nama.length() > 100) {
            JOptionPane.showMessageDialog(this,
                "Kode alat maksimal 15 karakter dan nama alat maksimal 100 karakter!",
                "Input Terlalu Panjang", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "INSERT INTO tb_alat_lab (kode_alat, nama_alat, prodi_lab, stok) VALUES (?, ?, ?, ?)";
        try {
            int stok = Integer.parseInt(rawStok);   // NumberFormatException bila bukan angka
            if (stok < 0) {
                JOptionPane.showMessageDialog(this, "Stok tidak boleh negatif!",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (Connection conn = KoneksiDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, kode);
                ps.setString(2, nama);
                ps.setString(3, prodi);
                ps.setInt(4, stok);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Data alat berhasil disimpan ke MySQL!");
            tampilData();
            resetForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stok harus berupa angka bulat (contoh: 10)!",
                "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Kode alat " + kode + " sudah terdaftar di database!",
                "Kode Duplikat", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan:\n" + pesanDb(e),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // TODO add your handling code here:
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // TODO add your handling code here:
        tampilData();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    private void cmbFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFilterActionPerformed
        // TODO add your handling code here:
        tampilData();
    }//GEN-LAST:event_cmbFilterActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTutup;
    private javax.swing.JComboBox<String> cmbFilter;
    private javax.swing.JComboBox<String> cmbProdi;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblKode;
    private javax.swing.JLabel lblNamaAlat;
    private javax.swing.JLabel lblProdi;
    private javax.swing.JLabel lblStatusDB;
    private javax.swing.JLabel lblStok;
    private javax.swing.JLabel lblTotalStok;
    private javax.swing.JTable tblAlat;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtNamaAlat;
    private javax.swing.JTextField txtStok;
    // End of variables declaration//GEN-END:variables
}
