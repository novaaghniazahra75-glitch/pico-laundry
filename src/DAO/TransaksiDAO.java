package DAO;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Model.Transaksi;

public class TransaksiDAO {

    Connection con = Koneksi.getKoneksi();

    // Simpan Data
    public void simpan(Transaksi t) {

        try {

            String sql = "INSERT INTO transaksi VALUES (?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, t.getIdTransaksi());
            ps.setString(2, t.getTanggalMasuk());
            ps.setString(3, t.getTanggalSelesai());
            ps.setString(4, t.getIdPelanggan());
            ps.setDouble(5, t.getTotal());
            ps.setString(6, t.getStatusBayar());
            ps.setString(7, t.getIdAdmin());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    // Tampilkan Data
    public String tampilData() {

        String hasil = "";

        hasil += String.format("%-10s %-15s %-15s %-15s %-12s %-15s %-10s\n",
                "ID", "TGL MASUK", "TGL SELESAI", "ID PELANGGAN", "TOTAL", "STATUS", "ADMIN");

        hasil += "---------------------------------------------------------------------------------------------------------\n";

        try {

            String sql = "SELECT * FROM transaksi";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

               hasil += String.format(
                "%-10s %-15s %-15s %-15s %-12.0f %-15s %-10s\n",
                rs.getString("id_transaksi"),
                rs.getString("tanggal_masuk"),
                rs.getString("tanggal_selesai"),
                rs.getString("id_pelanggan"),
                rs.getDouble("total"),
                rs.getString("status_bayar"),
                rs.getString("id_admin"));

            }

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;
    }
    
    public String buatIdTransaksi() {

        String id = "TRX001";

        try {

            String sql = "SELECT id_transaksi FROM transaksi ORDER BY id_transaksi DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String terakhir = rs.getString("id_transaksi");

                int nomor = Integer.parseInt(terakhir.substring(3));

                nomor++;

                id = String.format("TRX%03d", nomor);

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return id;

    }
    
    // Laporan Transaksi Lengkap
    public String laporanTransaksi() {

        String hasil = "";

        hasil += String.format(
                "%-4s %-10s %-15s %-15s %-8s %-25s %-8s %-8s %-10s %-12s %-20s %-15s %-15s\n",
                "NO",
                "FAKTUR",
                "TGL MASUK",
                "TGL SELESAI",
                "KODE",
                "NAMA PAKET",
                "SATUAN",
                "JUMLAH",
                "HARGA",
                "TOTAL",
                "PELANGGAN",
                "STATUS",
                "ADMIN");

        hasil += "====================================================================================================================================================================================\n";

        try {

            String sql =
                    "SELECT "
                    + "dt.id_transaksi, "
                    + "t.tanggal_masuk, "
                    + "t.tanggal_selesai, "
                    + "dt.id_paket, "
                    + "mp.nama_paket, "
                    + "mp.satuan, "
                    + "dt.jumlah, "
                    + "dt.harga, "
                    + "dt.subtotal, "
                    + "pl.nama_pelanggan,"
                    + "t.status_bayar,"
                    + "a.nama_admin "
                    + "FROM detail_transaksi dt "
                    + "JOIN transaksi t "
                    + "ON dt.id_transaksi=t.id_transaksi "
                    + "JOIN master_paket mp "
                    + "ON dt.id_paket=mp.id_paket "
                    + "JOIN master_pelanggan pl "
                    + "ON t.id_pelanggan=pl.id_pelanggan "
                    + "JOIN admin a "
                    + "ON t.id_admin=a.id_admin "
                    + "ORDER BY dt.id_transaksi";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            int no = 1;

            while (rs.next()) {

        hasil += String.format(
            "%-4d %-10s %-15s %-15s %-8s %-25s %-8s %-8.0f %-10.0f %-12.0f %-20s %-15s %-15s\n",
            no,
            rs.getString("id_transaksi"),
            rs.getString("tanggal_masuk"),
            rs.getString("tanggal_selesai"),
            rs.getString("id_paket"),
            rs.getString("nama_paket"),
            rs.getString("satuan"),
            rs.getDouble("jumlah"),
            rs.getDouble("harga"),
            rs.getDouble("subtotal"),
            rs.getString("nama_pelanggan"),
            rs.getString("status_bayar"),
            rs.getString("nama_admin"));
         
                no++;

            }

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;

    }
    
    // ===============================
    // Laporan Harian
    // ===============================
    public String laporanHarian(String tanggal) {

        String hasil = "";

        hasil += "=============================================================================================\n";
        hasil += "                 LAPORAN HARIAN PICO LAUNDRY\n";
        hasil += "=============================================================================================\n";
        hasil += "Tanggal : " + tanggal + "\n\n";

       hasil += String.format(
        "%-12s %-20s %-12s %-15s %-15s %-15s\n",
        "NO FAKTUR",
        "NAMA PELANGGAN",
        "TOTAL",
        "STATUS",
        "ADMIN",
        "TGL SELESAI");

        hasil += "-------------------------------------------------------------------------------------------\n";
        double grandTotal = 0;
        int totalTransaksi = 0;

        try {

            String sql =
                    "SELECT t.id_transaksi, "
                    + "p.nama_pelanggan, "
                    + "t.total, "
                    + "t.status_bayar, "
                    + "a.nama_admin, "
                    + "t.tanggal_selesai "
                    + "FROM transaksi t "
                    + "JOIN master_pelanggan p "
                    + "ON t.id_pelanggan=p.id_pelanggan "
                    + "JOIN admin a "
                    + "ON t.id_admin=a.id_admin "
                    + "WHERE t.tanggal_masuk=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, tanggal);

            ResultSet rs = ps.executeQuery();
            boolean adaData = false;

            while (rs.next()) {
                 adaData = true;

                hasil += String.format(
                "%-12s %-20s Rp%-10.0f %-15s %-15s %-15s\n",
                rs.getString("id_transaksi"),
                rs.getString("nama_pelanggan"),
                rs.getDouble("total"),
                rs.getString("status_bayar"),
                rs.getString("nama_admin"),
                rs.getString("tanggal_selesai"));
                grandTotal += rs.getDouble("total");
                totalTransaksi++;

            }
            
            
           if (!adaData) {

                hasil += "\n";
                hasil += "Laporan pada tanggal tersebut tidak ada.";

            } else {

                hasil += "-------------------------------------------------------------------------------------------\n";
                hasil += "Total Transaksi : " + totalTransaksi + "\n";
                hasil += "Grand Total     : Rp " + String.format("%,.0f", grandTotal);

            }

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;

    }
    
    // ===============================
    // Laporan Bulanan
    // ===============================
    public String laporanBulanan(String bulan, int tahun) {

        String hasil = "";

        hasil += "===============================================================\n";
        hasil += "             LAPORAN BULANAN PICO LAUNDRY\n";
        hasil += "===============================================================\n";
        hasil += "Bulan : " + bulan + "\n";
        hasil += "Tahun : " + tahun + "\n\n";

        hasil += String.format(
                "%-15s %-20s %-20s\n",
                "TANGGAL",
                "JUMLAH TRANSAKSI",
                "TOTAL PENDAPATAN");

        hasil += "---------------------------------------------------------------\n";

        boolean adaData = false;

        int totalTransaksi = 0;
        double grandTotal = 0;

        // Konversi nama bulan ke angka
        int noBulan = 0;

        switch (bulan.toLowerCase()) {

            case "januari": noBulan = 1; break;
            case "februari": noBulan = 2; break;
            case "maret": noBulan = 3; break;
            case "april": noBulan = 4; break;
            case "mei": noBulan = 5; break;
            case "juni": noBulan = 6; break;
            case "juli": noBulan = 7; break;
            case "agustus": noBulan = 8; break;
            case "september": noBulan = 9; break;
            case "oktober": noBulan = 10; break;
            case "november": noBulan = 11; break;
            case "desember": noBulan = 12; break;

            default:
                return "Nama bulan tidak valid.";

        }

        try {

            String sql =
                    "SELECT tanggal_masuk, "
                    + "COUNT(id_transaksi) AS jumlah_transaksi, "
                    + "SUM(total) AS total_harian "
                    + "FROM transaksi "
                    + "WHERE MONTH(tanggal_masuk)=? "
                    + "AND YEAR(tanggal_masuk)=? "
                    + "GROUP BY tanggal_masuk "
                    + "ORDER BY tanggal_masuk";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, noBulan);
            ps.setInt(2, tahun);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                adaData = true;

                hasil += String.format(
                        "%-15s %-20d Rp%-15.0f\n",
                        rs.getString("tanggal_masuk"),
                        rs.getInt("jumlah_transaksi"),
                        rs.getDouble("total_harian"));

                totalTransaksi += rs.getInt("jumlah_transaksi");
                grandTotal += rs.getDouble("total_harian");

            }

            if (!adaData) {

                hasil += "\n";
                hasil += "Laporan pada bulan tersebut tidak ada.";

            } else {

                hasil += "---------------------------------------------------------------\n";
                hasil += "Total Transaksi : " + totalTransaksi + "\n";
                hasil += "Grand Total     : Rp " + String.format("%,.0f", grandTotal);

            }

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;

    }
    
    // ===============================
    // Laporan Tahunan
    // ===============================
    public String laporanTahunan(int tahun) {

        String hasil = "";

        hasil += "===============================================================\n";
        hasil += "             LAPORAN TAHUNAN PICO LAUNDRY\n";
        hasil += "===============================================================\n";
        hasil += "Tahun : " + tahun + "\n\n";

        hasil += String.format(
                "%-15s %-20s %-20s\n",
                "BULAN",
                "JUMLAH TRANSAKSI",
                "TOTAL PENDAPATAN");

        hasil += "---------------------------------------------------------------\n";

        boolean adaData = false;

        int totalTransaksi = 0;
        double grandTotal = 0;

        String[] namaBulan = {
            "Januari", "Februari", "Maret", "April",
            "Mei", "Juni", "Juli", "Agustus",
            "September", "Oktober", "November", "Desember"
        };

        try {

            String sql =
                    "SELECT MONTH(tanggal_masuk) AS bulan, "
                    + "COUNT(id_transaksi) AS jumlah_transaksi, "
                    + "SUM(total) AS total_bulanan "
                    + "FROM transaksi "
                    + "WHERE YEAR(tanggal_masuk)=? "
                    + "GROUP BY MONTH(tanggal_masuk) "
                    + "ORDER BY MONTH(tanggal_masuk)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, tahun);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                adaData = true;

                int bulan = rs.getInt("bulan");

                hasil += String.format(
                        "%-15s %-20d Rp%-15.0f\n",
                        namaBulan[bulan - 1],
                        rs.getInt("jumlah_transaksi"),
                        rs.getDouble("total_bulanan"));

                totalTransaksi += rs.getInt("jumlah_transaksi");
                grandTotal += rs.getDouble("total_bulanan");

            }

            if (!adaData) {

                hasil += "\n";
                hasil += "Laporan pada tahun tersebut tidak ada.";

            } else {

                hasil += "---------------------------------------------------------------\n";
                hasil += "Total Transaksi : " + totalTransaksi + "\n";
                hasil += "Grand Total     : Rp " + String.format("%,.0f", grandTotal);

            }

        } catch (Exception e) {

            hasil = e.getMessage();

        }

        return hasil;

    }
    
    public String cekStatusBayar(String idTransaksi) {

        String status = null;

        try {

            String sql = "SELECT status_bayar FROM transaksi WHERE id_transaksi=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idTransaksi);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                status = rs.getString("status_bayar");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

            return status;

        }
    
    // Edit Status Pembayaran
    public void editStatusBayar(String idTransaksi, String statusBaru) {

            try {

                String sql = "UPDATE transaksi SET status_bayar=? WHERE id_transaksi=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, statusBaru);
                ps.setString(2, idTransaksi);

                ps.executeUpdate();

            } catch (Exception e) {

                System.out.println(e.getMessage());

            }

        }
    
     // ===============================
    // Cari Nota Transaksi
    // ===============================
    public String cariNota(String idTransaksi) {

        String nota = "";

        try {

            String sql =
                    "SELECT t.id_transaksi, "
                    + "t.tanggal_masuk, "
                    + "t.tanggal_selesai, "
                    + "t.status_bayar, "
                    + "t.total, "
                    + "p.id_pelanggan, "
                    + "p.nama_pelanggan, "
                    + "p.no_hp, "
                    + "p.alamat, "
                    + "a.id_admin, "
                    + "a.nama_admin, "
                    + "d.id_paket, "
                    + "m.nama_paket, "
                    + "m.satuan, "
                    + "d.jumlah, "
                    + "d.harga, "
                    + "d.subtotal "
                    + "FROM transaksi t "
                    + "JOIN master_pelanggan p "
                    + "ON t.id_pelanggan=p.id_pelanggan "
                    + "JOIN admin a "
                    + "ON t.id_admin=a.id_admin "
                    + "JOIN detail_transaksi d "
                    + "ON t.id_transaksi=d.id_transaksi "
                    + "JOIN master_paket m "
                    + "ON d.id_paket=m.id_paket "
                    + "WHERE t.id_transaksi=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, idTransaksi);

            ResultSet rs = ps.executeQuery();

            boolean ada = false;
            double grandTotal = 0;

            while (rs.next()) {

                if (!ada) {

                    nota += "==============================================================\n";
                    nota += "                     PICO LAUNDRY\n";
                    nota += "==============================================================\n\n";

                    nota += "ID Transaksi      : " + rs.getString("id_transaksi") + "\n";
                    nota += "ID Pelanggan      : " + rs.getString("id_pelanggan") + "\n";
                    nota += "Nama Pelanggan    : " + rs.getString("nama_pelanggan") + "\n";
                    nota += "No HP             : " + rs.getString("no_hp") + "\n";
                    nota += "Alamat            : " + rs.getString("alamat") + "\n\n";

                    nota += "ID Admin          : " + rs.getString("id_admin") + "\n";
                    nota += "Nama Admin        : " + rs.getString("nama_admin") + "\n";
                    nota += "Status Bayar      : " + rs.getString("status_bayar") + "\n\n";

                    nota += "Tanggal Masuk     : " + rs.getString("tanggal_masuk") + "\n";
                    nota += "Tanggal Selesai   : " + rs.getString("tanggal_selesai") + "\n\n";

                    nota += String.format(
                            "%-6s %-22s %-8s %-8s %-12s %-12s\n",
                            "Kode",
                            "Nama Paket",
                            "Jumlah",
                            "Satuan",
                            "Harga",
                            "Subtotal");

                    nota += "--------------------------------------------------------------------------------------\n";

                    ada = true;

                }

                nota += String.format(
                        "%-6s %-22s %-8.0f %-8s Rp%-10.0f Rp%-10.0f\n",
                        rs.getString("id_paket"),
                        rs.getString("nama_paket"),
                        rs.getDouble("jumlah"),
                        rs.getString("satuan"),
                        rs.getDouble("harga"),
                        rs.getDouble("subtotal"));
                
                grandTotal += rs.getDouble("subtotal");

            }

            if (ada) {

                nota += "--------------------------------------------------------------------------------------\n";
                nota += "Grand Total : Rp "
                        + String.format("%,.0f", grandTotal);

            } else {

                nota = "Nota transaksi tidak ditemukan.";

            }

        } catch (Exception e) {

            nota = e.getMessage();

        }

        return nota;

    }

}