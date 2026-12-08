CREATE DATABASE IF NOT EXISTS db_tiket_konser;
USE db_tiket_konser;

CREATE TABLE IF NOT EXISTS transaksi_tiket (
                                               id_transaksi INT AUTO_INCREMENT PRIMARY KEY,
                                               kode_tiket VARCHAR(20) NOT NULL,
    nama_pembeli VARCHAR(100) NOT NULL,
    nama_konser VARCHAR(100) NOT NULL,
    jenis_tiket VARCHAR(20) NOT NULL,
    keterangan_tambahan VARCHAR(100),
    jumlah_beli INT NOT NULL,
    total_bayar BIGINT NOT NULL
    );

INSERT INTO transaksi_tiket
(kode_tiket, nama_pembeli, nama_konser, jenis_tiket, keterangan_tambahan, jumlah_beli, total_bayar)
VALUES
    ('TKT-001', 'Andi Pratama', 'Konser Dewa 19', 'Reguler', 'Zona Festival', 2, 1100000),
    ('TKT-002', 'Siti Aminah', 'Konser Tulus', 'VIP', 'Bonus Merchandise', 1, 1800000);