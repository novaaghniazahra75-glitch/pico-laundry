package config;

import java.sql.Connection;

public class TesKoneksi {

    public static void main(String[] args) {

        Connection con = Koneksi.getKoneksi();

        if (con != null) {
            System.out.println("Koneksi database BERHASIL");
        } else {
            System.out.println("Koneksi database GAGAL");
        }

    }
}