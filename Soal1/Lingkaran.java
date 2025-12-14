package Soal1;

public class Lingkaran extends Bentuk {
    private double jariJari;
    
    // Constructor
    public Lingkaran() {
        this.jariJari = 0;
    }
    
    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }
    
    // Getter dan Setter
    public double getJariJari() {
        return jariJari;
    }
    
    public void setJariJari(double jariJari) {
        this.jariJari = jariJari;
    }
    
    // Implementasi method luas dari kelas Bentuk
    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
    
    // Method untuk mendapatkan diameter
    public double getDiameter() {
        return 2 * jariJari;
    }
    
    // Override method tampil
    @Override
    public void tampil() {
        System.out.println("=== Lingkaran ===");
        System.out.println("Jari-jari: " + jariJari);
        System.out.println("Diameter: " + getDiameter());
        System.out.printf("Luas: %.2f\n", luas());
        System.out.println("=================\n");
    }
}