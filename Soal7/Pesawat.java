package Soal7;

public class Pesawat extends Kendaraan {
    private int ketinggianMax; // dalam meter
    private int jarakTempuh; // dalam km
    private String maskapai;
    
    public Pesawat(String nama, int kecepatan, int kapasitasPenumpang, 
                   int ketinggianMax, int jarakTempuh, String maskapai) {
        super(nama, kecepatan, kapasitasPenumpang);
        this.ketinggianMax = ketinggianMax;
        this.jarakTempuh = jarakTempuh;
        this.maskapai = maskapai;
    }
    
    @Override
    public void info() {
        System.out.println("\n=== INFO PESAWAT ===");
        super.info();
        System.out.println("Ketinggian Maks  : " + ketinggianMax + " meter");
        System.out.println("Jarak Tempuh     : " + jarakTempuh + " km");
        System.out.println("Maskapai         : " + maskapai);
        System.out.println("Jenis            : Pesawat Terbang");
        System.out.println("-------------------");
    }
    
    @Override
    public void bergerak() {
        System.out.println(nama + " (Pesawat) terbang di udara");
    }
    
    @Override
    public void berhenti() {
        System.out.println(nama + " mendarat di bandara");
    }
    
    // Method khusus pesawat
    public void takeOff() {
        System.out.println(nama + " lepas landas!");
    }
    
    public void landing() {
        System.out.println(nama + " bersiap mendarat...");
    }
    
    public void terbang() {
        System.out.println(nama + " terbang pada ketinggian " + (ketinggianMax * 0.8) + " meter");
    }
    
    // Getter methods
    public int getKetinggianMax() {
        return ketinggianMax;
    }
    
    public int getJarakTempuh() {
        return jarakTempuh;
    }
    
    public String getMaskapai() {
        return maskapai;
    }
}