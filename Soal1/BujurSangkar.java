package Soal1;

public class BujurSangkar extends Bentuk {
    private double sisi;
    
    // Constructor
    public BujurSangkar() {
        this.sisi = 0;
    }
    
    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }
    
    // Getter dan Setter
    public double getSisi() {
        return sisi;
    }
    
    public void setSisi(double sisi) {
        this.sisi = sisi;
    }
    
    // Implementasi method luas dari kelas Bentuk
    @Override
    public double luas() {
        return sisi * sisi;
    }
    
    // Override method tampil
    @Override
    public void tampil() {
        System.out.println("=== Bujur Sangkar ===");
        System.out.println("Sisi: " + sisi);
        System.out.println("Luas: " + luas());
        System.out.println("====================\n");
    }
}