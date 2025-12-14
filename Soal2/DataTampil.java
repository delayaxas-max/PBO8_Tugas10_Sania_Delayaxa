package Soal2;

public interface DataTampil {
    // Method untuk menampilkan data
    void tampilData();
    
    // Method untuk mendapatkan header tabel
    String getHeader();
    
    // Method untuk mendapatkan garis pemisah
    default String getGarisPemisah() {
        return "============================================";
    }
}