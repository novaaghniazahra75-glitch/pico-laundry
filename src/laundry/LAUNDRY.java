package laundry;

import DAO.DetailTransaksiDAO;
import DAO.PaketDAO;
import DAO.PelangganDAO;
import DAO.TransaksiDAO;
import DAO.AdminDAO;
import Model.Admin;
import Model.DetailTransaksi;
import Model.Paket;
import Model.Pelanggan;
import Model.Transaksi;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.time.LocalDate;

public class LAUNDRY {

    public static void main(String[] args) {

        PelangganDAO pelangganDAO = new PelangganDAO();
        PaketDAO paketDAO = new PaketDAO();
        TransaksiDAO transaksiDAO = new TransaksiDAO();
        DetailTransaksiDAO detailDAO = new DetailTransaksiDAO();
        AdminDAO adminDAO = new AdminDAO();

        int pilih;

        do {

            pilih = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "=====================================\n"
                            + "          PICO LAUNDRY\n"
                            + "=====================================\n"
                            + "1. Input Pelanggan\n"
                            + "2. Input Paket Laundry\n"
                            + "3. Input Admin\n"
                            + "4. Input Transaksi\n"
                            + "5. Edit Harga Paket\n"
                            + "6. Hidden Paket\n"
                            + "7. Tampilkan kembali Paket\n"       
                            + "8. Hidden Admin\n"  
                            + "9. Tampilkan Kembali Admin\n" 
                            + "10. Edit Status Pembayaran\n" 
                            + "11. Cari Nota\n"
                            + "12. Laporan Pelanggan\n"
                            + "13. Laporan Paket\n"
                            + "14. Laporan Admin\n"
                            + "15. Laporan Transaksi\n"
                            + "16. Laporan Harian\n"   
                            + "17. Laporan Bulanan\n"
                            + "18. Laporan Tahunan\n"
                            + "19. Keluar\n\n"
                            + "Pilihan : "));

            switch (pilih) {

                case 1: {
                    
                    String idTerakhir = pelangganDAO.getIdTerakhir();

                    Pelanggan p = new Pelanggan();
                    
                    String idBaru;

                    do {

                        idBaru = JOptionPane.showInputDialog(
                                "ID Pelanggan Terakhir : " + idTerakhir
                              + "\n\nMasukkan ID Pelanggan Baru");

                        if (pelangganDAO.cekIdPelanggan(idBaru)) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "ID Pelanggan sudah digunakan!\nMasukkan ID yang lain.");

                        }

                    } while (pelangganDAO.cekIdPelanggan(idBaru));

                    p.setIdPelanggan(idBaru);
           

                    p.setNamaPelanggan(
                            JOptionPane.showInputDialog(
                                    "Nama Pelanggan"));

                    p.setNoHp(
                            JOptionPane.showInputDialog(
                                    "No HP"));

                    p.setAlamat(
                            JOptionPane.showInputDialog(
                                    "Alamat"));

                    pelangganDAO.simpan(p);

                    JOptionPane.showMessageDialog(
                            null,
                            "Data pelanggan berhasil disimpan.");

                    break;
                }

                case 2: {
                    Paket p = new Paket();

                    String idPaket;

                    do {

                        idPaket = JOptionPane.showInputDialog(
                                "Masukkan ID Paket");

                        if (paketDAO.cekIdPaket(idPaket)) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "ID Paket sudah digunakan!\nMasukkan ID Paket yang lain.");

                        }

                    } while (paketDAO.cekIdPaket(idPaket));

                    p.setIdPaket(idPaket);

                    p.setNamaPaket(
                            JOptionPane.showInputDialog("Nama Paket"));

                    p.setHarga(Double.parseDouble(
                            JOptionPane.showInputDialog("Harga")));

                    p.setSatuan(
                            JOptionPane.showInputDialog("Satuan"));

                    p.setStatus("T");
                    
                    p.setLamaHari(Integer.parseInt(
                            JOptionPane.showInputDialog("Lama Pengerjaan (Hari)")));

                    paketDAO.simpan(p);

                    JOptionPane.showMessageDialog(
                            null,
                            "Data Paket Berhasil Disimpan");

                    break;
                }
                
                case 3: {

                    String idTerakhir = adminDAO.getIdTerakhir();

                    JOptionPane.showMessageDialog(
                            null,
                            "ID Admin Terakhir : " + idTerakhir);

                    Admin a = new Admin();

                    String idAdmin;

                    do {

                        idAdmin = JOptionPane.showInputDialog(
                                "ID Admin Terakhir : " + idTerakhir
                              + "\n\nMasukkan ID Admin Baru");

                        if (adminDAO.cekIdAdmin(idAdmin)) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "ID Admin sudah digunakan!\nMasukkan ID Admin yang lain.");

                        }

                    } while (adminDAO.cekIdAdmin(idAdmin));

                    a.setIdAdmin(idAdmin);
            
                    a.setNamaAdmin(
                            JOptionPane.showInputDialog("Nama Admin"));

                    a.setNoHp(
                            JOptionPane.showInputDialog("No HP"));

                    a.setAlamat(
                            JOptionPane.showInputDialog("Alamat"));
                    a.setStatus("T");

                    adminDAO.simpan(a);

                    JOptionPane.showMessageDialog(
                            null,
                            "Data Admin Berhasil Disimpan.");

                    break;
                }

                case 4: {
                    String idTransaksi = transaksiDAO.buatIdTransaksi();

                    JOptionPane.showMessageDialog(
                            null,
                            "ID Transaksi : " + idTransaksi);

                    String tglMasuk = JOptionPane.showInputDialog(
                            "Tanggal Masuk (yyyy-mm-dd)");

                    String idPelanggan = JOptionPane.showInputDialog(
                            "ID Pelanggan");
                    
                    if (!pelangganDAO.cekPelanggan(idPelanggan)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Pelanggan tidak ditemukan!");

                        break;
                    }
                    
                    String namaPelanggan = pelangganDAO.getNamaPelanggan(idPelanggan);
                    
                    
                    String idAdmin = JOptionPane.showInputDialog(
                        "ID Admin");

                    if (!adminDAO.cekAdmin(idAdmin)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Admin tidak ditemukan atau admin sudah tidak aktif.");

                        break;
                    }
                    
                    String namaAdmin = adminDAO.getNamaAdmin(idAdmin);
                    
                    
                    
                    // Objek transaksi
                    Transaksi trx = new Transaksi();
                    trx.setIdTransaksi(idTransaksi);
                    trx.setTanggalMasuk(tglMasuk);
                    trx.setIdPelanggan(idPelanggan);

                    // Variabel untuk total transaksi
                    double grandTotal = 0;
                    int maxLamaHari = 0;

                    // Ambil data pelanggan
                    String noHp = pelangganDAO.getNoHp(idPelanggan);
                    String alamat = pelangganDAO.getAlamat(idPelanggan);

                    // Menyimpan detail paket untuk nota
                    StringBuilder detailNota = new StringBuilder();
                    java.util.ArrayList<DetailTransaksi> listDetail = new java.util.ArrayList<>();

                    // Untuk mengulang input paket
                    String lagi = "Y";
                    String idDetailAwal = detailDAO.buatIdDetail();
                    int nomorDetail = Integer.parseInt(idDetailAwal.substring(2));
                    
                     do {
                        
                        tampilkanLaporan(
                            paketDAO.tampilData(),
                            "DAFTAR PAKET");

                        // Setelah lihat tabel, baru input kode paket
                        String idPaket = JOptionPane.showInputDialog(
                                "Masukkan Kode Paket");
                        
                        if (!paketDAO.cekPaket(idPaket)) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Kode Paket tidak ditemukan atau sudah tidak aktif!");

                            continue;
                        }
                        
                         // Ambil data paket dari database
                        String namaPaket = paketDAO.getNamaPaket(idPaket);
                        double harga = paketDAO.getHarga(idPaket);
                        String satuan = paketDAO.getSatuan(idPaket);
                        
                        int lamaHari = paketDAO.getLamaHari(idPaket);
                        
                        if (lamaHari > maxLamaHari) {
                            maxLamaHari = lamaHari;
                        }

                        // Jika kode paket salah
                        if (namaPaket.equals("")) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Kode Paket tidak ditemukan!");

                            continue;
                        }
                        
                        JTextArea area = new JTextArea();

                        area.setEditable(false);
                        area.setFont(new Font("Monospaced", Font.PLAIN, 12));

                        area.setText(String.format(
                                "Kode Paket       : %s\n"
                              + "Nama Paket       : %s\n"
                              + "Harga            : Rp %,.0f\n"
                              + "Satuan           : %s\n"
                              + "Lama Pengerjaan  : %d Hari",
                                idPaket,
                                namaPaket,
                                harga,
                                satuan,
                                lamaHari));

                        JOptionPane.showMessageDialog(
                                null,
                                area,
                                "Informasi Paket",
                                JOptionPane.INFORMATION_MESSAGE);

                    double jumlah = Double.parseDouble(
                            JOptionPane.showInputDialog(
                                    "Masukkan Jumlah (" + satuan + ")"));
                    
                            // ============================
                            // HITUNG SUBTOTAL
                            // ============================

                            double subtotal;

                            if (satuan.equalsIgnoreCase("Kg")) {

                                
                                if (jumlah < 3) {

                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Minimal laundry untuk paket Kg adalah 3 Kg.\n"
                                            + "Total tetap dihitung 3 Kg.");

                                    subtotal = harga * 3;

                                } else {

                                    subtotal = harga * jumlah;

                                }

                            } else {

                                subtotal = harga * jumlah;

                            }
                            grandTotal += subtotal;

                            detailNota.append(
                                String.format(
                                    "%-6s %-22s %-8.0f %-8s Rp%-10.0f Rp%-10.0f\n",
                                    idPaket,
                                    namaPaket,
                                    jumlah,
                                    satuan,
                                    harga,
                                    subtotal
                                )
                            );

                            // ============================
                            // SIMPAN DETAIL TRANSAKSI
                            // ============================

                            DetailTransaksi dt = new DetailTransaksi();

                            dt.setIdDetail(String.format("DT%03d", nomorDetail));
                            nomorDetail++;
                            dt.setIdTransaksi(idTransaksi);
                            dt.setIdPaket(idPaket);
                            dt.setJumlah(jumlah);
                            dt.setHarga(harga);
                            dt.setSubtotal(subtotal);
                            
                            listDetail.add(dt);

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Detail berhasil ditambahkan."
                                    + "\nSubtotal : Rp " + subtotal);

                            // Tanya apakah ingin menambah paket lagi
                            lagi = JOptionPane.showInputDialog(
                                    "Tambah paket lagi? (Y/T)");

                        } while (lagi.equalsIgnoreCase("Y"));
                     
                         // ============================
                        // SIMPAN TRANSAKSI
                        // ============================
                        
                        LocalDate tanggalMasuk = LocalDate.parse(tglMasuk);
                        LocalDate tanggalSelesai = tanggalMasuk.plusDays(maxLamaHari);
                        trx.setTanggalSelesai(tanggalSelesai.toString());
                        
                       String statusBayar = JOptionPane.showInputDialog(
                                "Status Pembayaran\n"
                              + "(Lunas / Belum Lunas)");

                        if (!statusBayar.equalsIgnoreCase("Lunas")
                                && !statusBayar.equalsIgnoreCase("Belum Lunas")) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Status hanya boleh:\nLunas atau Belum Lunas");

                            break;
                        }

                        // Normalisasi penulisan
                        if (statusBayar.equalsIgnoreCase("Lunas")) {
                            statusBayar = "Lunas";
                        } else {
                            statusBayar = "Belum Lunas";
                        }

                        trx.setTotal(grandTotal);
                        trx.setStatusBayar(statusBayar);
                        trx.setIdAdmin(idAdmin);

                        transaksiDAO.simpan(trx);
                        for (DetailTransaksi dt : listDetail) {

                            detailDAO.simpan(dt);

                        }
                        JTextArea nota = new JTextArea();

                        nota.setEditable(false);
                        nota.setFont(new Font("Monospaced", Font.PLAIN, 12));

                        nota.setText(
                                "============================================================\n"
                              + "                    PICO LAUNDRY\n"
                              + "============================================================\n\n"
                              + "ID Transaksi       : " + idTransaksi + "\n"
                              + "ID Pelanggan       : " + idPelanggan + "\n"
                              + "Nama Pelanggan     : " + namaPelanggan + "\n"
                              + "No. HP             : " + noHp + "\n"
                              + "Alamat             : " + alamat + "\n\n"
                              + "ID Admin          : " + idAdmin + "\n"
                              + "Admin              : " + namaAdmin + "\n"
                              + "Status Bayar       : " + statusBayar + "\n\n"
                              + "Tanggal Masuk      : " + tglMasuk + "\n"
                              + "Tanggal Selesai    : " + tanggalSelesai + "\n\n"
                              + "--------------------------------------------------------------------------------------\n"
                              + String.format("%-6s %-22s %-8s %-8s %-12s %-12s\n",
                                    "Kode", "Nama Paket", "Jumlah", "Satuan", "Harga", "Subtotal")
                              + "--------------------------------------------------------------------------------------\n"
                              + detailNota.toString()
                              + "--------------------------------------------------------------------------------------\n"
                              + "Grand Total : Rp " + String.format("%,.0f", grandTotal)
                              + "\n\n"
                              + "        Terima Kasih Telah Menggunakan\n"
                              + "               PICO LAUNDRY\n"
                              + "============================================================"
                        );

                        JScrollPane scroll = new JScrollPane(nota);
                        scroll.setPreferredSize(new Dimension(700, 450));

                        JOptionPane.showMessageDialog(
                                null,
                                scroll,
                                "Nota Transaksi",
                                JOptionPane.INFORMATION_MESSAGE);

                        break;
                    }
                       
  
                case 5: {

                    String idPaket = JOptionPane.showInputDialog(
                            "Masukkan ID Paket");

                    // Validasi ID Paket
                    if (!paketDAO.cekPaket(idPaket)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Paket tidak ditemukan atau sudah tidak aktif!");

                        break;
                    }

                    // Ambil nama paket dan harga lama
                    String namaPaket = paketDAO.getNamaPaket(idPaket);
                    double hargaLama = paketDAO.getHarga(idPaket);

                    // Input harga baru
                    double hargaBaru = Double.parseDouble(
                            JOptionPane.showInputDialog(
                                    "Nama Paket : " + namaPaket
                                  + "\nHarga Lama : Rp " + String.format("%,.0f", hargaLama)
                                  + "\n\nMasukkan Harga Baru"));

                    Paket p = new Paket();

                    p.setIdPaket(idPaket);
                    p.setHarga(hargaBaru);

                    paketDAO.editHarga(p);

                    JOptionPane.showMessageDialog(
                            null,
                            "Harga paket berhasil diubah.");

                    break;
                }

                case 6: {

                    String id = JOptionPane.showInputDialog(
                            "Masukkan ID Paket");

                    if (paketDAO.cekPaket(id)) {

                        paketDAO.hidden(id);

                        JOptionPane.showMessageDialog(
                                null,
                                "Paket berhasil dihidden.");

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Paket tidak ditemukan.");

                    }

                    break;
                }
                
                case 7: {

                    String id = JOptionPane.showInputDialog(
                            "Masukkan ID Paket");

                    if (paketDAO.cekPaketHidden(id)) {

                        paketDAO.tampilkan(id);

                        JOptionPane.showMessageDialog(
                                null,
                                "Paket berhasil ditampilkan kembali.");

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Paket tidak ditemukan atau paket sudah aktif.");

                    }

                    break;
                }
                
                case 8: {

                    String id = JOptionPane.showInputDialog(
                            "Masukkan ID Admin");

                    if (adminDAO.cekAdmin(id)) {

                        adminDAO.hidden(id);

                        JOptionPane.showMessageDialog(
                                null,
                                "Admin berhasil dihidden.");

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Admin tidak ditemukan.");

                    }

                    break;
                }
                
                case 9: {

                    String id = JOptionPane.showInputDialog(
                            "Masukkan ID Admin");

                    if (adminDAO.cekAdminHidden(id)) {

                        adminDAO.tampilkan(id);

                        JOptionPane.showMessageDialog(
                                null,
                                "Admin berhasil ditampilkan kembali.");

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Admin tidak ditemukan atau admin sudah aktif.");

                    }

                    break;
                }
                
                case 10:

                    String idTransaksi = JOptionPane.showInputDialog(
                            "Masukkan ID Transaksi");

                    String status = transaksiDAO.cekStatusBayar(idTransaksi);

                    // Jika ID tidak ditemukan
                    if (status == null) {

                        JOptionPane.showMessageDialog(
                                null,
                                "ID Transaksi tidak ditemukan.");

                    }

                    // Jika sudah lunas
                    else if (status.equalsIgnoreCase("Lunas")) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Transaksi ini sudah lunas.");

                    }

                    // Jika masih belum lunas
                    else {

                        int jawab = JOptionPane.showConfirmDialog(
                                null,
                                "Status saat ini : Belum Lunas\n\n"
                                + "Ubah status menjadi Lunas?",
                                "Konfirmasi",
                                JOptionPane.YES_NO_OPTION);

                        if (jawab == JOptionPane.YES_OPTION) {

                            transaksiDAO.editStatusBayar(
                                    idTransaksi,
                                    "Lunas");

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Status pembayaran berhasil diubah.");

                        }

                    }

                break;
                    
                case 11:

                    String id = JOptionPane.showInputDialog(
                            "Masukkan ID Transaksi");

                    tampilkanLaporan(
                            transaksiDAO.cariNota(id),
                            "Cari Nota");

                    break; 

                case 12: {

                    tampilkanLaporan(
                            pelangganDAO.tampilData(),
                            "Laporan Pelanggan");

                    break;
                }
                
                case 13: {

                    tampilkanLaporan(
                            paketDAO.tampilData(),
                            "Laporan Paket");

                    break;
                }
                
                case 14:

                    tampilkanLaporan(
                            adminDAO.laporanAdmin(),
                            "Laporan Admin");

                    break;

                
               case 15: {

                    tampilkanLaporan(
                            transaksiDAO.laporanTransaksi(),
                            "Laporan Transaksi");

                    break;
                }
               
                case 16: {

                    String tanggal = JOptionPane.showInputDialog(
                            "Masukkan Tanggal\n(yyyy-mm-dd)");

                    tampilkanLaporan(
                            transaksiDAO.laporanHarian(tanggal),
                            "Laporan Harian");

                    break;
                }
                
                case 17: {

                    String bulan = JOptionPane.showInputDialog(
                            "Masukkan Nama Bulan");

                    int tahun = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Masukkan Tahun"));

                    tampilkanLaporan(
                            transaksiDAO.laporanBulanan(bulan, tahun),
                            "Laporan Bulanan");

                    break;
                }
                
                case 18: {

                    int tahun = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Masukkan Tahun"));

                    tampilkanLaporan(
                            transaksiDAO.laporanTahunan(tahun),
                            "Laporan Tahunan");

                    break;
                }


                case 19: {

                    JOptionPane.showMessageDialog(
                            null,
                            "Terima kasih.");

                    break;
                }

                default: {

                    JOptionPane.showMessageDialog(
                            null,
                            "Pilihan tidak tersedia.");

                }

            }

        } while (pilih != 19);

    }

    public static void tampilkanLaporan(String isi, String judul) {

        JTextArea area = new JTextArea(isi);

        area.setEditable(false);

        area.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        12));

        JScrollPane scroll = new JScrollPane(area);

        scroll.setPreferredSize(
                new Dimension(
                        700,
                        350));

        JOptionPane.showMessageDialog(
                null,
                scroll,
                judul,
                JOptionPane.INFORMATION_MESSAGE);

    }

}