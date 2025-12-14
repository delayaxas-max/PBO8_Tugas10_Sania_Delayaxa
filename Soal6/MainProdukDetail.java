package Soal6;

import java.util.ArrayList;

public class MainProdukDetail {
    public static void main(String[] args) {

        System.out.println("=== PROGRAM PRODUK DETAIL (ABSTRACT CLASS) ===");

        // Membuat objek subclass
        KomikDetail komik1 = new KomikDetail("One Piece", "Eiichiro Oda", 1085);
        GamesDetail game1 = new GamesDetail("The Witcher 3", "CD Projekt Red", 120);

        // Polimorfisme
        ProdukDetail produk1 = komik1;
        ProdukDetail produk2 = game1;

        produk1.displayInfo();
        produk2.displayInfo();

        System.out.println("\n=== ARRAYLIST + POLIMORFISME ===");

        ArrayList<ProdukDetail> daftarProduk = new ArrayList<>();
        daftarProduk.add(komik1);
        daftarProduk.add(game1);

        for (ProdukDetail produk : daftarProduk) {
            produk.displayInfo();
        }

        System.out.println("\n=== METHOD KHUSUS SUBCLASS ===");

        komik1.bacaKomik();
        game1.mainkanGame();

       
    }
}
