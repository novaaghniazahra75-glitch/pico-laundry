package DAO;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Model.DetailTransaksi;

public class DetailTransaksiDAO {

    Connection con = Koneksi.getKoneksi();

    // Simpan Data
    public void simpan(DetailTransaksi d) {

        try {

            String sql = "INSERT INTO detail_transaksi VALUES (?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getIdDetail());
            ps.setString(2, d.getIdTransaksi());
            ps.setString(3, d.getIdPaket());
            ps.setDouble(4, d.getJumlah());
            ps.setDouble(5, d.getHarga());
            ps.setDouble(6, d.getSubtotal());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    // Tampilkan Data
    public String tampilData() {

        String hasil = "";
        hasil += "ID DETAIL\tID TRX\tID PAKET\tJUMLAH\tHARGA\tSUBTOTAL\n";
        hasil += "====================================================================================\n";

        try {

            String sql = "SELECT * FROM detail_transaksi";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                hasil += rs.getString("id_detail") + "\t";
                hasil += rs.getString("id_transaksi") + "\t";
                hasil += rs.getString("id_paket") + "\t";
                hasil += rs.getDouble("jumlah") + "\t";
                hasil += rs.getDouble("harga") + "\t";
                hasil += rs.getDouble("subtotal") + "\n";

            }

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;

    }

    // Mengambil ID terakhir
    public String getIdTerakhir() {

        String id = "Belum Ada";

        try {

            String sql = "SELECT id_detail FROM detail_transaksi ORDER BY id_detail DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                id = rs.getString("id_detail");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return id;

    }
    
    public String buatIdDetail() {

        String id = "DT001";

        try {

            String sql = "SELECT id_detail FROM detail_transaksi ORDER BY id_detail DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String terakhir = rs.getString("id_detail");

                int nomor = Integer.parseInt(terakhir.substring(2));

                nomor++;

                id = String.format("DT%03d", nomor);

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return id;

    }

}