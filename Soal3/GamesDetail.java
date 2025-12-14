package Soal3;

public class GamesDetail extends ProdukDetail {

    private int waktuMain;
    
    public GamesDetail(String judul, String penulis, int waktuMain) {
        super(judul, penulis); // Memanggil constructor parent class
        this.waktuMain = waktuMain;
        System.out.println("Waktu main: " + waktuMain + " jam");
    }

    public int getWaktuMain() {
        return waktuMain;
    }
    
    public void setWaktuMain(int waktuMain) {
        this.waktuMain = waktuMain;
    }

    // Method override yang menampilkan semua property
    @Override
    public void displayInfo() {
        // Memanggil method dari superclass untuk menampilkan property dari ProdukDetail
        System.out.println("\n=== INFO GAMES DETAIL ===");
        System.out.println("Judul               : " + judul);
        System.out.println("Penulis/Developer   : " + penulis);
        System.out.println("Waktu Main          : " + waktuMain + " jam");
        System.out.println("Tipe                : Game");
        System.out.println("--------------------------");
    }

    // Method khusus untuk GamesDetail
    public void mainkanGame() {
        System.out.println("Memainkan game \"" + judul + "\" (waktu main: " + waktuMain + " jam)");
    }

    public void waktuMainDalamHari() {
        double hari = (double) waktuMain / 24;
        System.out.println("Waktu main " + waktuMain + " jam = " + String.format("%.2f", hari) + " hari");
    }
    
    // Method getInfoProduk yang sebelumnya bisa tetap ada atau dihapus
    public void getInfoProduk() {
        displayInfo(); // Memanggil method override
    }
}