package Soal1;

public class PersegiPanjang extends Bentuk {
    private double panjang;
    private double lebar;
    
    // Constructor
    public PersegiPanjang() {
        this.panjang = 0;
        this.lebar = 0;
    }
    
    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    // Getter dan Setter
    public double getPanjang() {
        return panjang;
    }
    
    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }
    
    public double getLebar() {
        return lebar;
    }
    
    public void setLebar(double lebar) {
        this.lebar = lebar;
    }
    
    // Implementasi method luas dari kelas Bentuk
    @Override
    public double luas() {
        return panjang * lebar;
    }
    
    // Override method tampil
    @Override
    public void tampil() {
        System.out.println("=== Persegi Panjang ===");
        System.out.println("Panjang: " + panjang);
        System.out.println("Lebar: " + lebar);
        System.out.println("Luas: " + luas());
        System.out.println("=====================\n");
    }
}