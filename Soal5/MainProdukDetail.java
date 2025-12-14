package Soal5;

import java.util.ArrayList;

public class MainProdukDetail {
    public static void main(String[] args) {

        System.out.println("=== PROGRAM PRODUK DETAIL ===");

        // Membuat objek
        KomikDetail komik1 = new KomikDetail("One Piece", "Eiichiro Oda", 1085);
        KomikDetail komik2 = new KomikDetail("Naruto", "Masashi Kishimoto", 700);

        GamesDetail game1 = new GamesDetail("The Witcher 3", "CD Projekt Red", 120);
        GamesDetail game2 = new GamesDetail("Persona 5 Royal", "Atlus", 110);

        // Menampilkan info
        komik1.displayInfo();
        komik2.displayInfo();

        game1.displayInfo();
        game2.displayInfo();

        System.out.println("\n=== POLIMORFISME ===");

        ProdukDetail produk1 = komik1;
        ProdukDetail produk2 = game1;

        produk1.displayInfo();
        produk2.displayInfo();

        System.out.println("\n=== ARRAYLIST ===");

        ArrayList<ProdukDetail> daftarProduk = new ArrayList<>();
        daftarProduk.add(komik1);
        daftarProduk.add(komik2);
        daftarProduk.add(game1);
        daftarProduk.add(game2);

        for (ProdukDetail produk : daftarProduk) {
            produk.displayInfo();
        }

        System.out.println("\n=== METHOD KHUSUS ===");

        komik1.bacaKomik();
        game1.mainkanGame();
    }
}
