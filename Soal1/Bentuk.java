package Soal1;

public abstract class Bentuk {
    // Method abstrak yang akan di-override oleh kelas turunan
    public abstract double luas();
    
    // Method untuk menampilkan informasi bentuk
    public void tampil() {
        System.out.println("Ini adalah bentuk geometri");
    }
}