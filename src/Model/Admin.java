package Model;

public class Admin {

    private String idAdmin;
    private String namaAdmin;
    private String noHp;
    private String alamat;
    private String status;

    // Constructor kosong
    public Admin() {
    }

    // Constructor berparameter
    public Admin(String idAdmin, String namaAdmin, String noHp, String alamat, String status) {

        this.idAdmin = idAdmin;
        this.namaAdmin = namaAdmin;
        this.noHp = noHp;
        this.alamat = alamat;
        this.status = status;

    }

    // Getter dan Setter
    public String getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(String idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getNamaAdmin() {
        return namaAdmin;
    }

    public void setNamaAdmin(String namaAdmin) {
        this.namaAdmin = namaAdmin;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }

}