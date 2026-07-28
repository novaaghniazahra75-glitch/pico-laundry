package DAO;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Model.Admin;

public class AdminDAO {

    Connection con = Koneksi.getKoneksi();

    // Simpan Data
    public void simpan(Admin a) {

        try {

            String sql = "INSERT INTO admin(id_admin,nama_admin,no_hp,alamat,status) VALUES (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, a.getIdAdmin());
            ps.setString(2, a.getNamaAdmin());
            ps.setString(3, a.getNoHp());
            ps.setString(4, a.getAlamat());
            ps.setString(5, a.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // Tampilkan Data
    public String tampilData() {

        String hasil = "";

        hasil += String.format("%-10s %-20s %-18s %-20s\n",
                "ID", "NAMA", "NO HP", "ALAMAT");

        hasil += "--------------------------------------------------------------------------\n";

        try {

            String sql = "SELECT * FROM admin WHERE status='T'";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                hasil += String.format(
                        "%-10s %-20s %-18s %-20s\n",
                        rs.getString("id_admin"),
                        rs.getString("nama_admin"),
                        rs.getString("no_hp"),
                        rs.getString("alamat"));

            }

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;

    }
    
    // Laporan Admin
    public String laporanAdmin() {

        String hasil = "";

        hasil += "===================================================================================\n";
        hasil += "                  LAPORAN DATA ADMIN\n";
        hasil += "===================================================================================\n";

        hasil += String.format(
                "%-10s %-20s %-15s %-25s\n",
                "ID",
                "NAMA ADMIN",
                "NO HP",
                "ALAMAT");

        hasil += "-----------------------------------------------------------------------------------\n";

        int jumlahAdmin = 0;

        try {

            String sql = "SELECT * FROM admin WHERE status='T'";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                hasil += String.format(
                        "%-10s %-20s %-15s %-25s\n",
                        rs.getString("id_admin"),
                        rs.getString("nama_admin"),
                        rs.getString("no_hp"),
                        rs.getString("alamat"));

                jumlahAdmin++;

            }

            hasil += "-----------------------------------------------------------------------------------\n";
            hasil += "Jumlah Admin : " + jumlahAdmin;

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;

    }

    // Mengambil ID terakhir
    public String getIdTerakhir() {

        String id = "Belum Ada";

        try {

            String sql = "SELECT id_admin FROM admin ORDER BY id_admin DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                id = rs.getString("id_admin");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return id;

    }

    // Membuat ID Admin Otomatis
    public String buatIdAdmin() {

        String id = "ADM001";

        try {

            String sql = "SELECT id_admin FROM admin ORDER BY id_admin DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String terakhir = rs.getString("id_admin");

                int nomor = Integer.parseInt(terakhir.substring(3));

                nomor++;

                id = String.format("ADM%03d", nomor);

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return id;

    }

    // Cek Admin
    public boolean cekAdmin(String idAdmin) {

        try {

            String sql = "SELECT * FROM admin WHERE id_admin=? AND status='T'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idAdmin);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }

    }

    // Mengambil Nama Admin
    public String getNamaAdmin(String idAdmin) {

        String nama = "";

        try {

            String sql = "SELECT nama_admin FROM admin WHERE id_admin=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idAdmin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                nama = rs.getString("nama_admin");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return nama;

    }

    // Mengambil No HP Admin
    public String getNoHp(String idAdmin) {

        String noHp = "";

        try {

            String sql = "SELECT no_hp FROM admin WHERE id_admin=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idAdmin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                noHp = rs.getString("no_hp");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return noHp;

    }

    // Mengambil Alamat Admin
    public String getAlamat(String idAdmin) {

        String alamat = "";

        try {

            String sql = "SELECT alamat FROM admin WHERE id_admin=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idAdmin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                alamat = rs.getString("alamat");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return alamat;

    }
    
    // Hidden Admin (Soft Delete)
    public void hidden(String idAdmin) {

        try {

            String sql = "UPDATE admin SET status='H' WHERE id_admin=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idAdmin);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }
    
    // Cek Admin Hidden
    public boolean cekAdminHidden(String idAdmin) {

        try {

            String sql = "SELECT * FROM admin WHERE id_admin=? AND status='H'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idAdmin);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }

    }
    
    public void tampilkan(String idAdmin){

        try{

            String sql =
            "UPDATE admin SET status='T' WHERE id_admin=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,idAdmin);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }
    
    // Cek apakah ID Admin sudah digunakan
    public boolean cekIdAdmin(String idAdmin) {

        try {

            String sql = "SELECT * FROM admin WHERE id_admin=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idAdmin);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }

    }

}