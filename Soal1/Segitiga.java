package Soal1;

public class Segitiga extends Bentuk {
    private double alas;
    private double tinggi;
    
    // Constructor
    public Segitiga() {
        this.alas = 0;
        this.tinggi = 0;
    }
    
    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    // Getter dan Setter
    public double getAlas() {
        return alas;
    }
    
    public void setAlas(double alas) {
        this.alas = alas;
    }
    
    public double getTinggi() {
        return tinggi;
    }
    
    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }
    
    // Implementasi method luas dari kelas Bentuk
    @Override
    public double luas() {
        return (alas * tinggi) / 2;
    }
    
    // Override method tampil
    @Override
    public void tampil() {
        System.out.println("=== Segitiga ===");
        System.out.println("Alas: " + alas);
        System.out.println("Tinggi: " + tinggi);
        System.out.println("Luas: " + luas());
        System.out.println("================\n");
    }
}