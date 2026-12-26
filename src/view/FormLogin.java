package view;

import javax.swing.JOptionPane;
import model.UserSession;

/**
 * Form Login (JFrame) Portal Inventaris Lab
 */
public class FormLogin extends javax.swing.JFrame {

    public FormLogin() {
        initComponents();
        aturTampilan();
        getRootPane().setDefaultButton(btnMasuk);
        setSize(440, 460);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void aturTampilan() {
        lblTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblSubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblMasuk.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        lblUsername.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblPassword.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblHint.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));

        javax.swing.border.Border isian = javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(170, 200, 205)),
            javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8));
        txtUsername.setBorder(isian);
        txtPassword.setBorder(isian);
        txtUsername.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        txtPassword.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        for (javax.swing.JButton b : new javax.swing.JButton[]{btnMasuk, btnBatal}) {
            b.setUI(new javax.swing.plaf.basic.BasicButtonUI()); // agar warna latar dihormati semua tema
            b.setOpaque(true);
            b.setFocusPainted(false);
            b.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
            b.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
            b.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlHeader = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblMasuk = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnMasuk = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        lblHint = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login - Portal Inventaris Lab");
        getContentPane().setLayout(new java.awt.GridBagLayout());

        pnlHeader.setBackground(new java.awt.Color(14, 92, 102));
        pnlHeader.setLayout(new java.awt.GridBagLayout());

        lblTitle.setText("Inventaris Lab");
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(28, 32, 0, 32);
        pnlHeader.add(lblTitle, gridBagConstraints);

        lblSubtitle.setText("Fakultas Teknik UNIGAL - Portal Inventaris Laboratorium");
        lblSubtitle.setForeground(new java.awt.Color(212, 236, 236));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 32, 26, 32);
        pnlHeader.add(lblSubtitle, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        getContentPane().add(pnlHeader, gridBagConstraints);

        pnlForm.setBackground(new java.awt.Color(240, 247, 247));
        pnlForm.setLayout(new java.awt.GridBagLayout());

        lblMasuk.setText("Masuk ke akun Anda");
        lblMasuk.setForeground(new java.awt.Color(20, 50, 60));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(28, 32, 4, 32);
        pnlForm.add(lblMasuk, gridBagConstraints);

        lblUsername.setText("Username");
        lblUsername.setForeground(new java.awt.Color(90, 110, 115));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(14, 32, 0, 32);
        pnlForm.add(lblUsername, gridBagConstraints);

        txtUsername.setColumns(20);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 32, 0, 32);
        gridBagConstraints.ipady = 8;
        pnlForm.add(txtUsername, gridBagConstraints);

        lblPassword.setText("Password");
        lblPassword.setForeground(new java.awt.Color(90, 110, 115));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(12, 32, 0, 32);
        pnlForm.add(lblPassword, gridBagConstraints);

        txtPassword.setColumns(20);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 32, 0, 32);
        gridBagConstraints.ipady = 8;
        pnlForm.add(txtPassword, gridBagConstraints);

        btnMasuk.setText("Masuk");
        btnMasuk.setBackground(new java.awt.Color(14, 92, 102));
        btnMasuk.setForeground(new java.awt.Color(255, 255, 255));
        btnMasuk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMasukActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(26, 32, 0, 6);
        gridBagConstraints.ipady = 10;
        pnlForm.add(btnMasuk, gridBagConstraints);

        btnBatal.setText("Batal");
        btnBatal.setBackground(new java.awt.Color(195, 210, 212));
        btnBatal.setForeground(new java.awt.Color(20, 50, 60));
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(26, 6, 0, 32);
        gridBagConstraints.ipady = 10;
        pnlForm.add(btnBatal, gridBagConstraints);

        lblHint.setText("Akun uji:  admin/admin123  |  pengunjung/pengunjung123");
        lblHint.setForeground(new java.awt.Color(90, 110, 115));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(16, 32, 24, 32);
        pnlForm.add(lblHint, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        getContentPane().add(pnlForm, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMasukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMasukActionPerformed
        // TODO add your handling code here:
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password wajib diisi!",
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserSession session = null;
        if (user.equals("admin") && pass.equals("admin123")) {
            session = new UserSession("admin", "Admin Laboratorium FT UNIGAL", "Admin Lab");
        } else if (user.equals("pengunjung") && pass.equals("pengunjung123")) {
            session = new UserSession("pengunjung", "Pengunjung Laboratorium", "Pengunjung");
        }

        if (session != null) {
            FormUtama utama = new FormUtama(session);
            utama.setLocationRelativeTo(null);
            utama.setVisible(true);
            this.dispose(); // Tutup FormLogin tanpa mematikan aplikasi
        } else {
            JOptionPane.showMessageDialog(this, "Username atau Password salah!",
                "Login Gagal", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }//GEN-LAST:event_btnMasukActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Keluar dari aplikasi Inventaris Lab?",
            "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_btnBatalActionPerformed

    public static void main(String args[]) {
        try {
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // gunakan tampilan bawaan
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnMasuk;
    private javax.swing.JLabel lblHint;
    private javax.swing.JLabel lblMasuk;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
