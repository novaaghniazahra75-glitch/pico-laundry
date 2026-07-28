package Model;

public class DetailTransaksi {

    private String idDetail;
    private String idTransaksi;
    private String idPaket;
    private double jumlah;
    private double harga;
    private double subtotal;

    // Constructor kosong
    public DetailTransaksi() {
    }

    // Constructor berparameter
    public DetailTransaksi(String idDetail, String idTransaksi, String idPaket,
            double jumlah, double harga, double subtotal) {

        this.idDetail = idDetail;
        this.idTransaksi = idTransaksi;
        this.idPaket = idPaket;
        this.jumlah = jumlah;
        this.harga = harga;
        this.subtotal = subtotal;
    }

    // Getter dan Setter
    public String getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(String idDetail) {
        this.idDetail = idDetail;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public String getIdPaket() {
        return idPaket;
    }

    public void setIdPaket(String idPaket) {
        this.idPaket = idPaket;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
       
}