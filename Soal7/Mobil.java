package Soal7;

public class Mobil extends Kendaraan {
    private int jumlahPintu;
    private String bahanBakar;
    private boolean ac;
    
    public Mobil(String nama, int kecepatan, int kapasitasPenumpang, 
                 int jumlahPintu, String bahanBakar, boolean ac) {
        super(nama, kecepatan, kapasitasPenumpang);
        this.jumlahPintu = jumlahPintu;
        this.bahanBakar = bahanBakar;
        this.ac = ac;
    }
    
    @Override
    public void info() {
        System.out.println("\n=== INFO MOBIL ===");
        super.info();
        System.out.println("Jumlah Pintu     : " + jumlahPintu);
        System.out.println("Bahan Bakar      : " + bahanBakar);
        System.out.println("AC               : " + (ac ? "Tersedia" : "Tidak Tersedia"));
        System.out.println("Jenis            : Mobil Pribadi");
        System.out.println("-------------------");
    }
    
    @Override
    public void bergerak() {
        System.out.println(nama + " (Mobil) melaju di jalan raya");
    }
    
    // Method khusus mobil
    public void klakson() {
        System.out.println(nama + " membunyikan klakson: Tiiiin!");
    }
    
    public void nyalakanAC() {
        if (ac) {
            System.out.println("AC dinyalakan. Suhu dingin...");
        } else {
            System.out.println("Mobil ini tidak memiliki AC");
        }
    }
    
    // Getter methods
    public int getJumlahPintu() {
        return jumlahPintu;
    }
    
    public String getBahanBakar() {
        return bahanBakar;
    }
    
    public boolean isAc() {
        return ac;
    }
}