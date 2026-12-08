package konser;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class FormBookingTiket extends JFrame {
    // Komponen Input Form
    private JTextField txtKodeTiket, txtNamaPembeli, txtHargaDasar, txtJumlahBeli;
    private JComboBox<String> cbKonser, cbJenisTiket, cbZonaKursi;
    private JCheckBox chkMerchandise;
    private JLabel lblTotalBayar, lblOpsiTambahan;
    private JButton btnHitung, btnSimpan, btnHapus, btnReset;

    // Komponen Tabel Data
    private JTable tabelTransaksi;
    private DefaultTableModel tableModel;

    public FormBookingTiket() {
        setTitle("Sistem Booking Tiket Konser - Tugas PBO");
        setSize(950, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- PANEL HEADER ---
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(30, 58, 138));
        JLabel lblJudul = new JLabel("SISTEM PEMESANAN TIKET KONSER");
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 18));
        panelHeader.add(lblJudul);
        add(panelHeader, BorderLayout.NORTH);

        // --- PANEL INPUT (KIRI) ---
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Pemesanan Tiket"));
        panelForm.setPreferredSize(new Dimension(370, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Baris 0: Kode Tiket
        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("Kode Tiket:"), gbc);
        gbc.gridx = 1;
        txtKodeTiket = new JTextField();
        panelForm.add(txtKodeTiket, gbc);

        // Baris 1: Nama Pembeli
        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(new JLabel("Nama Pembeli:"), gbc);
        gbc.gridx = 1;
        txtNamaPembeli = new JTextField();
        panelForm.add(txtNamaPembeli, gbc);

        // Baris 2: Pilih Konser
        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(new JLabel("Nama Konser:"), gbc);
        gbc.gridx = 1;
        String[] daftarKonser = {"Konser Dewa 19", "Konser Tulus", "Konser Sheila On 7", "Konser Hindia"};
        cbKonser = new JComboBox<>(daftarKonser);
        panelForm.add(cbKonser, gbc);

        // Baris 3: Jenis Tiket (Polymorphism Trigger)
        gbc.gridx = 0; gbc.gridy = 3;
        panelForm.add(new JLabel("Jenis Tiket:"), gbc);
        gbc.gridx = 1;
        String[] jenisTiket = {"Reguler", "VIP"};
        cbJenisTiket = new JComboBox<>(jenisTiket);
        panelForm.add(cbJenisTiket, gbc);

        // Baris 4: Opsi Tambahan Dinamis (Zona Kursi untuk Reguler / Merchandise untuk VIP)
        gbc.gridx = 0; gbc.gridy = 4;
        lblOpsiTambahan = new JLabel("Zona Kursi:");
        panelForm.add(lblOpsiTambahan, gbc);
        gbc.gridx = 1;
        JPanel panelDinamis = new JPanel(new CardLayout());
        cbZonaKursi = new JComboBox<>(new String[]{"Festival", "Tribune A", "Tribune B"});
        chkMerchandise = new JCheckBox("Tambah Merchandise (+Rp 150.000/tiket)");
        panelDinamis.add(cbZonaKursi, "Reguler");
        panelDinamis.add(chkMerchandise, "VIP");
        panelForm.add(panelDinamis, gbc);

        // Baris 5: Harga Dasar
        gbc.gridx = 0; gbc.gridy = 5;
        panelForm.add(new JLabel("Harga Dasar (Rp):"), gbc);
        gbc.gridx = 1;
        txtHargaDasar = new JTextField("500000");
        panelForm.add(txtHargaDasar, gbc);

        // Baris 6: Jumlah Beli
        gbc.gridx = 0; gbc.gridy = 6;
        panelForm.add(new JLabel("Jumlah Tiket:"), gbc);
        gbc.gridx = 1;
        txtJumlahBeli = new JTextField("1");
        panelForm.add(txtJumlahBeli, gbc);

        // Baris 7: Total Bayar Preview
        gbc.gridx = 0; gbc.gridy = 7;
        panelForm.add(new JLabel("Total (+Pajak 10%):"), gbc);
        gbc.gridx = 1;
        lblTotalBayar = new JLabel("Rp 0");
        lblTotalBayar.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTotalBayar.setForeground(new Color(22, 101, 52));
        panelForm.add(lblTotalBayar, gbc);

        // Baris 8: Tombol Aksi Form
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2;
        JPanel panelTombolForm = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        btnHitung = new JButton("Hitung Total");
        btnSimpan = new JButton("Simpan ke DB");
        btnReset = new JButton("Reset");
        panelTombolForm.add(btnHitung);
        panelTombolForm.add(btnSimpan);
        panelTombolForm.add(btnReset);
        panelForm.add(panelTombolForm, gbc);

        add(panelForm, BorderLayout.WEST);

        // --- PANEL TABEL (KANAN) ---
        JPanel panelTabel = new JPanel(new BorderLayout(5, 5));
        panelTabel.setBorder(BorderFactory.createTitledBorder("Riwayat Transaksi (Database MySQL)"));

        String[] kolom = {"ID", "Kode", "Pembeli", "Konser", "Jenis", "Keterangan", "Qty", "Total Bayar"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelTransaksi = new JTable(tableModel);
        panelTabel.add(new JScrollPane(tabelTransaksi), BorderLayout.CENTER);

        JPanel panelBawahTabel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnHapus = new JButton("Hapus Data Terpilih");
        panelBawahTabel.add(btnHapus);
        panelTabel.add(panelBawahTabel, BorderLayout.SOUTH);

        add(panelTabel, BorderLayout.CENTER);

        // --- EVENT LISTENERS ---

        // 1. Ganti tampilan input tambahan saat jenis tiket diubah
        cbJenisTiket.addActionListener(e -> {
            CardLayout cl = (CardLayout) (panelDinamis.getLayout());
            String pilihan = (String) cbJenisTiket.getSelectedItem();
            cl.show(panelDinamis, pilihan);
            if ("Reguler".equals(pilihan)) {
                lblOpsiTambahan.setText("Zona Kursi:");
                txtHargaDasar.setText("500000");
            } else {
                lblOpsiTambahan.setText("Fasilitas VIP:");
                txtHargaDasar.setText("1500000");
            }
        });

        // 2. Tombol Hitung Total (Menerapkan Polymorphism)
        btnHitung.addActionListener(e -> {
            Tiket tiket = buatObjekTiketDariForm();
            if (tiket != null) {
                lblTotalBayar.setText("Rp " + String.format("%,d", tiket.hitungTotalBayar()));
            }
        });

        // 3. Tombol Simpan ke Database MySQL
        btnSimpan.addActionListener(e -> simpanTransaksi());

        // 4. Tombol Hapus Data dari MySQL
        btnHapus.addActionListener(e -> hapusTransaksi());

        // 5. Tombol Reset Form
        btnReset.addActionListener(e -> resetForm());

        // Load data awal dari MySQL saat aplikasi dibuka
        tampilkanDataDariDB();
        generateKodeOtomatis();
    }

    // Method Polymorphism: Mengembalikan objek TiketReguler atau TiketVIP sebagai tipe Tiket
    private Tiket buatObjekTiketDariForm() {
        try {
            String kode = txtKodeTiket.getText().trim();
            String pembeli = txtNamaPembeli.getText().trim();
            String konser = (String) cbKonser.getSelectedItem();
            String jenis = (String) cbJenisTiket.getSelectedItem();
            long harga = Long.parseLong(txtHargaDasar.getText().trim());
            int qty = Integer.parseInt(txtJumlahBeli.getText().trim());

            if (kode.isEmpty() || pembeli.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kode Tiket dan Nama Pembeli wajib diisi!");
                return null;
            }
            if (qty <= 0 || harga <= 0) {
                JOptionPane.showMessageDialog(this, "Harga dan Jumlah tiket harus lebih dari 0!");
                return null;
            }

            if ("Reguler".equals(jenis)) {
                String zona = (String) cbZonaKursi.getSelectedItem();
                return new TiketReguler(kode, pembeli, konser, harga, qty, zona);
            } else {
                boolean merch = chkMerchandise.isSelected();
                return new TiketVIP(kode, pembeli, konser, harga, qty, merch);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga Dasar dan Jumlah Tiket harus berupa angka!");
            return null;
        }
    }

    private void simpanTransaksi() {
        Tiket tiket = buatObjekTiketDariForm();
        if (tiket == null) return;

        String sql = "INSERT INTO transaksi_tiket (kode_tiket, nama_pembeli, nama_konser, jenis_tiket, keterangan_tambahan, jumlah_beli, total_bayar) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tiket.getKodeTiket());
            pstmt.setString(2, tiket.getNamaPembeli());
            pstmt.setString(3, tiket.getNamaKonser());
            pstmt.setString(4, tiket.getJenisTiket());
            pstmt.setString(5, tiket.getKeteranganTambahan());
            pstmt.setInt(6, tiket.getJumlahBeli());
            pstmt.setLong(7, tiket.hitungTotalBayar());

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Transaksi berhasil disimpan!\nTotal Bayar: Rp " + String.format("%,d", tiket.hitungTotalBayar()));
            tampilkanDataDariDB();
            resetForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan ke database: " + ex.getMessage());
        }
    }

    private void tampilkanDataDariDB() {
        tableModel.setRowCount(0);
        String sql = "SELECT * FROM transaksi_tiket ORDER BY id_transaksi DESC";

        try (Connection conn = KoneksiDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("id_transaksi"),
                        rs.getString("kode_tiket"),
                        rs.getString("nama_pembeli"),
                        rs.getString("nama_konser"),
                        rs.getString("jenis_tiket"),
                        rs.getString("keterangan_tambahan"),
                        rs.getInt("jumlah_beli"),
                        "Rp " + String.format("%,d", rs.getLong("total_bayar"))
                };
                tableModel.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    private void hapusTransaksi() {
        int selectedRow = tabelTransaksi.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris transaksi di tabel yang ingin dihapus terlebih dahulu!");
            return;
        }

        int idTransaksi = (int) tableModel.getValueAt(selectedRow, 0);
        int konfirmasi = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ID " + idTransaksi + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM transaksi_tiket WHERE id_transaksi = ?";
            try (Connection conn = KoneksiDB.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, idTransaksi);
                pstmt.executeUpdate();
                tampilkanDataDariDB();
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + ex.getMessage());
            }
        }
    }

    private void resetForm() {
        txtNamaPembeli.setText("");
        cbKonser.setSelectedIndex(0);
        cbJenisTiket.setSelectedIndex(0);
        cbZonaKursi.setSelectedIndex(0);
        chkMerchandise.setSelected(false);
        txtHargaDasar.setText("500000");
        txtJumlahBeli.setText("1");
        lblTotalBayar.setText("Rp 0");
        generateKodeOtomatis();
    }

    private void generateKodeOtomatis() {
        int angkaAcak = (int) (Math.random() * 900) + 100;
        txtKodeTiket.setText("TKT-" + angkaAcak);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormBookingTiket().setVisible(true);
        });
    }
}