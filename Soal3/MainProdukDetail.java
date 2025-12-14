package Soal3;

import java.util.ArrayList;

public class MainProdukDetail {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM INHERITANCE PRODUK DENGAN DETAIL ===\n");
        
        System.out.println("1. MEMBUAT OBJEK KOMIK DENGAN JUMLAH HALAMAN:");
        System.out.println("----------------------------------------------");
        
        // Membuat objek KomikDetail
        KomikDetail komik1 = new KomikDetail("One Piece", "Eiichiro Oda", 1085);
        KomikDetail komik2 = new KomikDetail("Naruto", "Masashi Kishimoto", 700);
        KomikDetail komik3 = new KomikDetail("Attack on Titan", "Hajime Isayama", 340);
        
        System.out.println("\n2. MENGGUNAKAN METHOD OVERRIDE displayInfo() UNTUK KOMIK:");
        komik1.displayInfo();
        komik2.displayInfo();
        komik3.displayInfo();
        
        System.out.println("\n3. MEMBUAT OBJEK GAMES DENGAN WAKTU MAIN:");
        System.out.println("------------------------------------------");
        
        // Membuat objek GamesDetail
        GamesDetail game1 = new GamesDetail("The Witcher 3: Wild Hunt", "CD Projekt Red", 120);
        GamesDetail game2 = new GamesDetail("Persona 5 Royal", "Atlus", 110);
        GamesDetail game3 = new GamesDetail("The Legend of Zelda: Tears of the Kingdom", "Nintendo", 85);
        
        System.out.println("\n4. MENGGUNAKAN METHOD OVERRIDE displayInfo() UNTUK GAMES:");
        game1.displayInfo();
        game2.displayInfo();
        game3.displayInfo();
        
        System.out.println("\n5. DEMONSTRASI POLIMORFISME DENGAN METHOD OVERRIDE:");
        System.out.println("----------------------------------------------------");
        
        // Polimorfisme: semua objek bisa dianggap sebagai ProdukDetail
        ProdukDetail produk1 = komik1; // Upcasting
        ProdukDetail produk2 = game1;  // Upcasting
        
        System.out.println("\nMenggunakan referensi ProdukDetail pada objek KomikDetail:");
        produk1.displayInfo(); // Akan memanggil displayInfo() dari KomikDetail
        
        System.out.println("\nMenggunakan referensi ProdukDetail pada objek GamesDetail:");
        produk2.displayInfo(); // Akan memanggil displayInfo() dari GamesDetail
        
        System.out.println("\n6. MENGGUNAKAN GETTER DAN SETTER:");
        System.out.println("----------------------------------");
        
        // Menggunakan getter
        System.out.println("Judul Komik 1: " + komik1.getJudul());
        System.out.println("Jumlah halaman: " + komik1.getJumlahHalaman());
        System.out.println("Waktu main Game 1: " + game1.getWaktuMain() + " jam");
        
        // Menggunakan setter
        komik3.setJudul("Attack on Titan: Final Season");
        komik3.setJumlahHalaman(350);
        System.out.println("\nSetelah diubah:");
        komik3.displayInfo();
        
        System.out.println("\n7. MENYIMPAN DALAM ARRAYLIST DENGAN POLIMORFISME:");
        System.out.println("-------------------------------------------------");
        
        // Menyimpan semua produk dalam ArrayList dengan tipe ProdukDetail
        ArrayList<ProdukDetail> daftarProduk = new ArrayList<>();
        daftarProduk.add(komik1);
        daftarProduk.add(komik2);
        daftarProduk.add(komik3);
        daftarProduk.add(game1);
        daftarProduk.add(game2);
        daftarProduk.add(game3);
        
        System.out.println("Total produk: " + daftarProduk.size());
        
        System.out.println("\nMenampilkan semua produk dengan method override:");
        System.out.println("-------------------------------------------------");
        
        // Polymorphic behavior: setiap objek akan memanggil method yang sesuai
        for (int i = 0; i < daftarProduk.size(); i++) {
            ProdukDetail produk = daftarProduk.get(i);
            System.out.println("\nProduk ke-" + (i + 1) + ":");
            produk.displayInfo(); // Akan memanggil method yang sesuai dengan tipe asli objek
        }
        
        System.out.println("\n8. MEMANGGIL METHOD TAMBAHAN KHUSUS:");
        System.out.println("------------------------------------");
        
        // Memanggil method tambahan yang spesifik
        komik1.bacaKomik();
        komik1.estimasiWaktuBaca();
        
        game1.mainkanGame();
        game1.waktuMainDalamHari();
        
        // Demonstrasi casting untuk memanggil method khusus
        System.out.println("\n\n9. TYPE CHECKING DAN CASTING:");
        System.out.println("-----------------------------");
        
        for (ProdukDetail produk : daftarProduk) {
            if (produk instanceof KomikDetail) {
                KomikDetail komik = (KomikDetail) produk; // Downcasting
                komik.bacaKomik();
            } else if (produk instanceof GamesDetail) {
                GamesDetail game = (GamesDetail) produk; // Downcasting
                game.mainkanGame();
            }
        }
    }
}