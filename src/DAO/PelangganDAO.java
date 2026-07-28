package DAO;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Model.Pelanggan;

public class PelangganDAO {

    Connection con = Koneksi.getKoneksi();

    // Simpan Data
    public void simpan(Pelanggan p) {

        try {

            String sql = "INSERT INTO master_pelanggan VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getIdPelanggan());
            ps.setString(2, p.getNamaPelanggan());
            ps.setString(3, p.getNoHp());
            ps.setString(4, p.getAlamat());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    // Tampilkan Data
    public String tampilData() {

        String hasil = "";

        hasil += String.format("%-8s %-20s %-18s %-20s\n",
                "ID", "NAMA", "NO HP", "ALAMAT");

        hasil += "--------------------------------------------------------------------------\n";
        int jumlahPelanggan = 0;

        try {

            String sql = "SELECT * FROM master_pelanggan";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                hasil += String.format(
                        "%-8s %-20s %-18s %-20s\n",
                        rs.getString("id_pelanggan"),
                        rs.getString("nama_pelanggan"),
                        rs.getString("no_hp"),
                        rs.getString("alamat"));
                jumlahPelanggan++;

            }
            hasil += "--------------------------------------------------------------------------\n";
            hasil += "Jumlah Pelanggan : " + jumlahPelanggan;

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;
    }

    // Mengambil ID terakhir
    public String getIdTerakhir() {

        String id = "Belum Ada";

        try {

            String sql = "SELECT id_pelanggan FROM master_pelanggan ORDER BY id_pelanggan DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                id = rs.getString("id_pelanggan");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return id;

    }
    
    public boolean cekPelanggan(String idPelanggan) {

        try {

            String sql = "SELECT * FROM master_pelanggan WHERE id_pelanggan=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPelanggan);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }

    }

    // ============================
    // Mengambil Nama Pelanggan
    // ============================
    public String getNamaPelanggan(String idPelanggan) {

        String nama = "";

        try {

            String sql = "SELECT nama_pelanggan FROM master_pelanggan WHERE id_pelanggan=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPelanggan);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                nama = rs.getString("nama_pelanggan");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return nama;
    }
    
    // ============================
    // Mengambil No HP
    // ============================
    public String getNoHp(String idPelanggan) {

        String noHp = "";

        try {

            String sql = "SELECT no_hp FROM master_pelanggan WHERE id_pelanggan=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPelanggan);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                noHp = rs.getString("no_hp");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return noHp;
    }
    
    // ============================
    // Mengambil Alamat
    // ============================
    public String getAlamat(String idPelanggan) {

        String alamat = "";

        try {

            String sql = "SELECT alamat FROM master_pelanggan WHERE id_pelanggan=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPelanggan);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                alamat = rs.getString("alamat");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return alamat;
    }
    
    // Cek apakah ID pelanggan sudah digunakan
    public boolean cekIdPelanggan(String idPelanggan) {

        try {

            String sql = "SELECT * FROM master_pelanggan WHERE id_pelanggan=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPelanggan);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }
    }

}