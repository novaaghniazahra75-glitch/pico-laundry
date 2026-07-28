package DAO;
import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Model.Paket;

public class PaketDAO {

    Connection con = Koneksi.getKoneksi();

    // Simpan Data
    public void simpan(Paket p) {
        try {
            String sql = "INSERT INTO master_paket(id_paket,nama_paket,harga,satuan,status,lama_hari) VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getIdPaket());
            ps.setString(2, p.getNamaPaket());
            ps.setDouble(3, p.getHarga());
            ps.setString(4, p.getSatuan());
            ps.setString(5, p.getStatus());
            ps.setInt(6, p.getLamaHari());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public String tampilData() {

        String hasil = "";

        hasil += String.format(
                "%-8s %-30s %-10s %-8s %-5s\n",
                "ID",
                "NAMA PAKET",
                "HARGA",
                "SATUAN",
                "LAMA");

        hasil += "-------------------------------------------------------------------------------\n";
        int jumlahPaket = 0;
        
        try {

            String sql = "SELECT * FROM master_paket WHERE status='T'";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                hasil += String.format(
                        "%-8s %-30s %-10.0f %-8s %-5d\n",
                        rs.getString("id_paket"),
                        rs.getString("nama_paket"),
                        rs.getDouble("harga"),
                        rs.getString("satuan"),
                        rs.getInt("lama_hari"));
                jumlahPaket++;

            }
            hasil += "-------------------------------------------------------------------------------\n";
            hasil += "Jumlah Paket : " + jumlahPaket;

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;
    }

    // Edit Harga Paket
    public void editHarga(Paket p) {

        try {

            String sql = "UPDATE master_paket SET harga=? WHERE id_paket=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, p.getHarga());
            ps.setString(2, p.getIdPaket());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // Hidden Paket (Soft Delete)
    public void hidden(String idPaket) {

        try {

            String sql = "UPDATE master_paket SET status='H' WHERE id_paket=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPaket);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
    
    // Cek Paket
    public boolean cekPaket(String idPaket) {

        try {

            String sql = "SELECT * FROM master_paket WHERE id_paket=? AND status='T'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPaket);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }

    }
    
    // Mengambil Harga Paket berdasarkan ID Paket
    public double getHarga(String idPaket) {

        double harga = 0;

        try {

            String sql = "SELECT harga FROM master_paket WHERE id_paket=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPaket);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                harga = rs.getDouble("harga");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return harga;

    }
    
    // Mengambil Nama Paket
    public String getNamaPaket(String idPaket){

        String nama="";

        try{

            String sql="SELECT nama_paket FROM master_paket WHERE id_paket=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,idPaket);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                nama=rs.getString("nama_paket");

            }

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

        return nama;

    }
    
    // Mengambil Satuan Paket
    public String getSatuan(String idPaket) {
        String satuan = "";
        try {
            String sql = "SELECT satuan FROM master_paket WHERE id_paket=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, idPaket);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                satuan = rs.getString("satuan");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return satuan;
    }
    
    public int getLamaHari(String idPaket) {
        int lamaHari = 0;
        try {
            String sql = "SELECT lama_hari FROM master_paket WHERE id_paket=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, idPaket);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                lamaHari = rs.getInt("lama_hari");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return lamaHari;
    }
    
    public ResultSet getDataPaket() {

        try {

            String sql = "SELECT * FROM master_paket WHERE status='T'";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return null;
    }
    
    public void tampilkan(String idPaket){

        try{

            String sql =
            "UPDATE master_paket SET status='T' WHERE id_paket=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,idPaket);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }
    
    // Cek apakah paket berstatus Hidden
    public boolean cekPaketHidden(String idPaket) {

        try {

            String sql =
            "SELECT * FROM master_paket "
          + "WHERE id_paket=? AND status='H'";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, idPaket);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }

    }
    
    // Cek apakah ID Paket sudah digunakan
    public boolean cekIdPaket(String idPaket) {

        try {

            String sql = "SELECT * FROM master_paket WHERE id_paket=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idPaket);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            return false;

        }

    }
}