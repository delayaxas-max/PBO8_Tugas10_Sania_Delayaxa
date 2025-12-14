package Soal5;

public class GamesDetail extends ProdukDetail {

    private int waktuMain;

    public GamesDetail(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    // Getter & Setter
    public int getWaktuMain() {
        return waktuMain;
    }

    public void setWaktuMain(int waktuMain) {
        this.waktuMain = waktuMain;
    }

    // Override method
    @Override
    public void displayInfo() {
        System.out.println("\n=== INFO GAME ===");
        System.out.println("Judul      : " + judul);
        System.out.println("Developer  : " + penulis);
        System.out.println("Waktu Main : " + waktuMain + " jam");
    }

    // Method khusus
    public void mainkanGame() {
        System.out.println("Memainkan game \"" + judul + "\"");
    }
}
