-- Tugas 10.2 - Portal Inventaris Lab
-- Jalankan dari tab SQL di halaman HOME phpMyAdmin (jangan saat database lain terpilih).
CREATE DATABASE IF NOT EXISTS db_ft_unigal;
USE db_ft_unigal;

CREATE TABLE IF NOT EXISTS tb_alat_lab (
    kode_alat VARCHAR(15) PRIMARY KEY,
    nama_alat VARCHAR(100) NOT NULL,
    prodi_lab VARCHAR(50) NOT NULL,
    stok INT NOT NULL DEFAULT 0
);

INSERT IGNORE INTO tb_alat_lab (kode_alat, nama_alat, prodi_lab, stok) VALUES
('SI-001', 'Komputer PC Core i5',     'Sistem Informasi', 30),
('SI-002', 'Router Mikrotik RB951',   'Sistem Informasi', 8),
('TI-001', 'Mesin Bubut Mini',        'Teknik Industri',  4),
('TS-001', 'Theodolite Digital',      'Teknik Sipil',     6),
('TM-001', 'Multimeter Digital',      'Teknik Mesin',     15);
