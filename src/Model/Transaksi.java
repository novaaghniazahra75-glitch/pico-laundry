package Model;

public class Transaksi {

    private String idTransaksi;
    private String tanggalMasuk;
    private String tanggalSelesai;
    private String idPelanggan;
    private double total;
    private String statusBayar;
    private String idAdmin;

    // Constructor kosong
    public Transaksi() {
    }

    // Constructor berparameter
    public Transaksi(String idTransaksi,
            String tanggalMasuk,
            String tanggalSelesai,
            String idPelanggan,
            double total,
            String statusBayar,
            String idAdmin) {

        this.idTransaksi = idTransaksi;
        this.tanggalMasuk = tanggalMasuk;
        this.tanggalSelesai = tanggalSelesai;
        this.idPelanggan = idPelanggan;
        this.total = total;
        this.statusBayar = statusBayar;
        this.idAdmin = idAdmin;

    }

    // Getter Setter
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public String getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(String tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getTanggalSelesai() {
        return tanggalSelesai;
    }

    public void setTanggalSelesai(String tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(String idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatusBayar() {
        return statusBayar;
    }

    public void setStatusBayar(String statusBayar) {
        this.statusBayar = statusBayar;
    }

    public String getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(String idAdmin) {
        this.idAdmin = idAdmin;
    }

}