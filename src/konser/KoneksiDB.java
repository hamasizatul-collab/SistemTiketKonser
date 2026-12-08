package konser;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/db_tiket_konser";
    private static final String USER = "root";
    private static final String PASS = ""; // Kosongkan jika pakai XAMPP default

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Method main sementara untuk mengetes apakah koneksi sukses
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("BERHASIL KONEK KE DATABASE MYSQL!");
            }
        } catch (SQLException e) {
            System.out.println("GAGAL KONEK: " + e.getMessage());
        }
    }
}