package view;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JOptionPane;
import model.UserSession;

/**
 * Dashboard (JFrame + JMenuBar) Portal Inventaris Lab
 */
public class FormUtama extends javax.swing.JFrame {

    private final UserSession currentUser;
    private javax.swing.Timer jamTimer;

    public FormUtama(UserSession user) {
        initComponents();
        this.currentUser = user;
        aturTampilan();
        isiInfoPengguna();
        mulaiJam();
        setSize(780, 500);
        setMinimumSize(new java.awt.Dimension(640, 420));
    }

    private void aturTampilan() {
        lblTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        lblSubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblWelcome.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        lblTanggal.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblStatusUser.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblJam.setFont(new java.awt.Font("Consolas", java.awt.Font.BOLD, 13));
        lblRole.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));

        javax.swing.JButton[] kartu = {btnDataAlat, btnLogout, btnKeluar};
        for (javax.swing.JButton b : kartu) {
            b.setUI(new javax.swing.plaf.basic.BasicButtonUI()); // agar warna latar dihormati semua tema
            b.setOpaque(true);
            b.setPreferredSize(new java.awt.Dimension(220, 140)); // lebar kartu sama rata
            b.setFocusPainted(false);
            b.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
            b.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
            b.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        }
    }

    private void isiInfoPengguna() {
        lblWelcome.setText("Selamat Datang, " + currentUser.getNamaLengkap());
        lblRole.setText("Hak Akses: " + currentUser.getRole());
        lblRole.setBackground(currentUser.getRole().equals("Admin Lab")
            ? new java.awt.Color(39, 174, 96) : new java.awt.Color(41, 128, 185));
        lblRole.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12));
        lblTanggal.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", new Locale("id", "ID"))));
        lblStatusUser.setText("Pengguna: " + currentUser.getUsername()
            + "   |   MySQL: localhost:3306/db_ft_unigal");
    }

    private void mulaiJam() {
        final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
        lblJam.setText(LocalTime.now().format(fmt));
        jamTimer = new javax.swing.Timer(1000, e -> lblJam.setText(LocalTime.now().format(fmt)));
        jamTimer.start();
    }

    @Override
    public void dispose() {
        if (jamTimer != null) jamTimer.stop();
        super.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        menuBar = new javax.swing.JMenuBar();
        mnuFile = new javax.swing.JMenu();
        mnuLogout = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mnuKeluar = new javax.swing.JMenuItem();
        mnuInventaris = new javax.swing.JMenu();
        mnuDataAlat = new javax.swing.JMenuItem();
        mnuBantuan = new javax.swing.JMenu();
        mnuTentang = new javax.swing.JMenuItem();
        pnlHeader = new javax.swing.JPanel();
        pnlInfo = new javax.swing.JPanel();
        pnlMenu = new javax.swing.JPanel();
        pnlStatus = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        lblTanggal = new javax.swing.JLabel();
        btnDataAlat = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        lblStatusUser = new javax.swing.JLabel();
        lblJam = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard - Portal Inventaris Lab");
        getContentPane().setLayout(new java.awt.GridBagLayout());

        mnuFile.setText("File");

        mnuLogout.setText("Logout");
        mnuLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuLogoutActionPerformed(evt);
            }
        });
        mnuFile.add(mnuLogout);
        mnuFile.add(jSeparator1);
        mnuKeluar.setText("Keluar");
        mnuKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuKeluarActionPerformed(evt);
            }
        });
        mnuFile.add(mnuKeluar);

        menuBar.add(mnuFile);

        mnuInventaris.setText("Inventaris");

        mnuDataAlat.setText("Data Alat Lab");
        mnuDataAlat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuDataAlatActionPerformed(evt);
            }
        });
        mnuInventaris.add(mnuDataAlat);

        menuBar.add(mnuInventaris);

        mnuBantuan.setText("Bantuan");

        mnuTentang.setText("Tentang Aplikasi");
        mnuTentang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuTentangActionPerformed(evt);
            }
        });
        mnuBantuan.add(mnuTentang);

        menuBar.add(mnuBantuan);

        setJMenuBar(menuBar);

        pnlHeader.setBackground(new java.awt.Color(14, 92, 102));
        pnlHeader.setLayout(new java.awt.GridBagLayout());

        lblTitle.setText("Inventaris Laboratorium FT UNIGAL");
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(18, 24, 0, 24);
        pnlHeader.add(lblTitle, gridBagConstraints);

        lblSubtitle.setText("Pemrograman Berbasis Objek - Sistem Informasi UNIGAL 2026");
        lblSubtitle.setForeground(new java.awt.Color(212, 236, 236));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 24, 18, 24);
        pnlHeader.add(lblSubtitle, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        getContentPane().add(pnlHeader, gridBagConstraints);

        pnlInfo.setBackground(new java.awt.Color(255, 255, 255));
        pnlInfo.setLayout(new java.awt.GridBagLayout());

        lblWelcome.setText("Selamat Datang");
        lblWelcome.setForeground(new java.awt.Color(20, 50, 60));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(16, 24, 0, 12);
        pnlInfo.add(lblWelcome, gridBagConstraints);

        lblRole.setText("Hak Akses");
        lblRole.setForeground(new java.awt.Color(255, 255, 255));
        lblRole.setOpaque(true);
        lblRole.setHorizontalAlignment(0);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(16, 0, 0, 24);
        gridBagConstraints.ipadx = 16;
        gridBagConstraints.ipady = 6;
        pnlInfo.add(lblRole, gridBagConstraints);

        lblTanggal.setText("Tanggal");
        lblTanggal.setForeground(new java.awt.Color(90, 110, 115));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 24, 14, 24);
        pnlInfo.add(lblTanggal, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        getContentPane().add(pnlInfo, gridBagConstraints);

        pnlMenu.setBackground(new java.awt.Color(240, 247, 247));
        pnlMenu.setLayout(new java.awt.GridBagLayout());

        btnDataAlat.setText("Data Alat Lab");
        btnDataAlat.setBackground(new java.awt.Color(14, 92, 102));
        btnDataAlat.setForeground(new java.awt.Color(255, 255, 255));
        btnDataAlat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDataAlatActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(24, 24, 24, 8);
        gridBagConstraints.ipady = 30;
        pnlMenu.add(btnDataAlat, gridBagConstraints);

        btnLogout.setText("Logout");
        btnLogout.setBackground(new java.awt.Color(230, 126, 34));
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(24, 8, 24, 8);
        gridBagConstraints.ipady = 30;
        pnlMenu.add(btnLogout, gridBagConstraints);

        btnKeluar.setText("Keluar");
        btnKeluar.setBackground(new java.awt.Color(192, 57, 43));
        btnKeluar.setForeground(new java.awt.Color(255, 255, 255));
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(24, 8, 24, 24);
        gridBagConstraints.ipady = 30;
        pnlMenu.add(btnKeluar, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        getContentPane().add(pnlMenu, gridBagConstraints);

        pnlStatus.setBackground(new java.awt.Color(212, 236, 236));
        pnlStatus.setLayout(new java.awt.GridBagLayout());

        lblStatusUser.setText("Pengguna");
        lblStatusUser.setForeground(new java.awt.Color(20, 50, 60));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 24, 6, 0);
        pnlStatus.add(lblStatusUser, gridBagConstraints);

        lblJam.setText("00:00:00");
        lblJam.setForeground(new java.awt.Color(20, 50, 60));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 24);
        pnlStatus.add(lblJam, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        getContentPane().add(pnlStatus, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mnuLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuLogoutActionPerformed
        // TODO add your handling code here:
        int jawab = JOptionPane.showConfirmDialog(this,
            "Logout dari akun " + currentUser.getUsername() + "?",
            "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            FormLogin login = new FormLogin();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_mnuLogoutActionPerformed

    private void mnuKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuKeluarActionPerformed
        // TODO add your handling code here:
        int jawab = JOptionPane.showConfirmDialog(this,
            "Tutup seluruh aplikasi sekarang?",
            "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_mnuKeluarActionPerformed

    private void mnuDataAlatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuDataAlatActionPerformed
        // TODO add your handling code here:
        boolean isAdminLab = currentUser.getRole().equals("Admin Lab"); // Pengunjung: read-only
        DialogAlatLab dlg = new DialogAlatLab(this, true, isAdminLab);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
    }//GEN-LAST:event_mnuDataAlatActionPerformed

    private void mnuTentangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuTentangActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this,
            "Portal Inventaris Lab FT UNIGAL v1.0\n" +
            "Pemrograman Berbasis Objek - Sistem Informasi UNIGAL 2026\n" +
            "Pengguna Aktif: " + currentUser.getNamaLengkap() + " (" + currentUser.getRole() + ")",
            "Tentang Aplikasi", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_mnuTentangActionPerformed

    private void btnDataAlatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataAlatActionPerformed
        // TODO add your handling code here:
        mnuDataAlat.doClick();
    }//GEN-LAST:event_btnDataAlatActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        mnuLogout.doClick();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        mnuKeluar.doClick();
    }//GEN-LAST:event_btnKeluarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDataAlat;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnLogout;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblJam;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblStatusUser;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu mnuBantuan;
    private javax.swing.JMenuItem mnuDataAlat;
    private javax.swing.JMenu mnuFile;
    private javax.swing.JMenu mnuInventaris;
    private javax.swing.JMenuItem mnuKeluar;
    private javax.swing.JMenuItem mnuLogout;
    private javax.swing.JMenuItem mnuTentang;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlInfo;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JPanel pnlStatus;
    // End of variables declaration//GEN-END:variables
}
