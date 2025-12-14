package Soal7;

public class Kapal extends Kendaraan {
    private double tonase; // dalam ton
    private int jumlahDek;
    private String jenisKapal;
    
    public Kapal(String nama, int kecepatan, int kapasitasPenumpang, 
                 double tonase, int jumlahDek, String jenisKapal) {
        super(nama, kecepatan, kapasitasPenumpang);
        this.tonase = tonase;
        this.jumlahDek = jumlahDek;
        this.jenisKapal = jenisKapal;
    }
    
    @Override
    public void info() {
        System.out.println("\n=== INFO KAPAL ===");
        super.info();
        System.out.println("Tonase          : " + tonase + " ton");
        System.out.println("Jumlah Dek      : " + jumlahDek);
        System.out.println("Jenis Kapal     : " + jenisKapal);
        System.out.println("Jenis           : Kapal Laut");
        System.out.println("-------------------");
    }
    
    @Override
    public void bergerak() {
        System.out.println(nama + " (Kapal) berlayar di lautan");
    }
    
    // Method khusus kapal
    public void berlabuh() {
        System.out.println(nama + " berlabuh di pelabuhan");
    }
    
    public void tiupSirene() {
        System.out.println(nama + " membunyikan sirene: Boooom!");
    }
    
    public void layar() {
        System.out.println(nama + " mengembangkan layar");
    }
    
    // Getter methods
    public double getTonase() {
        return tonase;
    }
    
    public int getJumlahDek() {
        return jumlahDek;
    }
    
    public String getJenisKapal() {
        return jenisKapal;
    }
}