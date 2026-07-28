package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Koneksi {
    protected Connection konek;
    protected Statement stmt;

    public static Connection getKoneksi() {
        try {
            Class.forName("com.mysql.jdbc.Driver");

            Connection konek = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/pico_laundry",
                    "root",
                    "");

            return konek;

        } catch (Exception e) {
            System.out.println("Koneksi gagal : " + e.getMessage());
            return null;
        }
    }
}