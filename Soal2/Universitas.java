package Soal2;

public class Universitas implements DataTampil {
    private String namaUniversitas;
    private String alamat;
    private String telepon;
    private String provinsi;
    private String negara;
    
    public Universitas(String namaUniversitas, String alamat, String telepon, String provinsi, String negara) {
        this.namaUniversitas = namaUniversitas;
        this.alamat = alamat;
        this.telepon = telepon;
        this.provinsi = provinsi;
        this.negara = negara;
    }
    
    @Override
    public String getHeader() {
        return "| Data Universitas Ciyiliur |";
    }
    
    @Override
    public void tampilData() {
        System.out.println(getGarisPemisah());
        System.out.println(getHeader());
        System.out.println(getGarisPemisah());
        System.out.println(String.format("| %-20s | :   %-20s |", "Nama Universitas", namaUniversitas));
        System.out.println(String.format("| %-20s | :   %-20s |", "Alamat", alamat));
        System.out.println(String.format("| %-20s | :   %-20s |", "Telepon", telepon));
        System.out.println(String.format("| %-20s | :   %-20s |", "Provinsi", provinsi));
        System.out.println(String.format("| %-20s | :   %-20s |", "Negara", negara));
        System.out.println(getGarisPemisah());
    }
    
    // Getter methods
    public String getNamaUniversitas() {
        return namaUniversitas;
    }
    
    public String getAlamat() {
        return alamat;
    }
    
    public String getTelepon() {
        return telepon;
    }
    
    public String getProvinsi() {
        return provinsi;
    }
    
    public String getNegara() {
        return negara;
    }
}