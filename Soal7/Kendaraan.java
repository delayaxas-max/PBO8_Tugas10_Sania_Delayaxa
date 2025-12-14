package Soal7;

public class Kendaraan {
    protected String nama;
    protected int kecepatan; // dalam km/jam
    protected int kapasitasPenumpang;
    
    public Kendaraan(String nama, int kecepatan, int kapasitasPenumpang) {
        this.nama = nama;
        this.kecepatan = kecepatan;
        this.kapasitasPenumpang = kapasitasPenumpang;
    }
    
    public void info() {
        System.out.println("Nama Kendaraan     : " + nama);
        System.out.println("Kecepatan          : " + kecepatan + " km/jam");
        System.out.println("Kapasitas Penumpang: " + kapasitasPenumpang + " orang");
    }
    
    public void bergerak() {
        System.out.println(nama + " sedang bergerak dengan kecepatan " + kecepatan + " km/jam");
    }
    
    public void berhenti() {
        System.out.println(nama + " berhenti");
    }
    
    // Getter methods
    public String getNama() {
        return nama;
    }
    
    public int getKecepatan() {
        return kecepatan;
    }
    
    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }
}