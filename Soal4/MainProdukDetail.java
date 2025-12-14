package soal4;

import java.util.ArrayList;

public class MainProdukDetail {
    public static void main(String[] args) {

        System.out.println("=== PROGRAM PRODUK DETAIL (PROTECTED PROPERTY) ===\n");

        // Membuat objek KomikDetail
        KomikDetail komik1 = new KomikDetail("One Piece", "Eiichiro Oda", 1085);
        KomikDetail komik2 = new KomikDetail("Naruto", "Masashi Kishimoto", 700);

        // Membuat objek GamesDetail
        GamesDetail game1 = new GamesDetail("The Witcher 3", "CD Projekt Red", 120);
        GamesDetail game2 = new GamesDetail("Persona 5 Royal", "Atlus", 110);

        System.out.println("\n=== MENAMPILKAN INFO PRODUK (METHOD OVERRIDE) ===");

        // Method override dipanggil sesuai objek
        komik1.displayInfo();
        komik2.displayInfo();

        game1.displayInfo();
        game2.displayInfo();

        System.out.println("\n=== POLIMORFISME (UPCASTING) ===");

        // Upcasting
        ProdukDetail produk1 = komik1;
        ProdukDetail produk2 = game1;

        produk1.displayInfo(); // KomikDetail
        produk2.displayInfo(); // GamesDetail

        System.out.println("\n=== ARRAYLIST + POLIMORFISME ===");

        ArrayList<ProdukDetail> daftarProduk = new ArrayList<>();
        daftarProduk.add(komik1);
        daftarProduk.add(komik2);
        daftarProduk.add(game1);
        daftarProduk.add(game2);

        for (int i = 0; i < daftarProduk.size(); i++) {
            System.out.println("\nProduk ke-" + (i + 1));
            daftarProduk.get(i).displayInfo();
        }

        System.out.println("\n=== TYPE CHECKING & DOWNCASTING ===");

        for (ProdukDetail produk : daftarProduk) {
            if (produk instanceof KomikDetail) {
                KomikDetail komik = (KomikDetail) produk;
                komik.bacaKomik();
            } else if (produk instanceof GamesDetail) {
                GamesDetail game = (GamesDetail) produk;
                game.mainkanGame();
            }
        }
    }
}
