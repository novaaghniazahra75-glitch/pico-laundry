package Model;

public class Paket {

    private String idPaket;
    private String namaPaket;
    private double harga;
    private String satuan;
    private String status;
    private int lamaHari;

    // Constructor kosong
    public Paket() {
    }

    // Constructor berparameter
    public Paket(String idPaket, String namaPaket, double harga, String satuan, int lamaHari, String status) {
        this.idPaket = idPaket;
        this.namaPaket = namaPaket;
        this.harga = harga;
        this.satuan = satuan;
        this.lamaHari= lamaHari;
        this.status = status;
    }

    // Getter dan Setter
    public String getIdPaket() {
        return idPaket;
    }

    public void setIdPaket(String idPaket) {
        this.idPaket = idPaket;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public int getLamaHari() {
    return lamaHari;
    }

    public void setLamaHari(int lamaHari) {
        this.lamaHari = lamaHari;
    }
}