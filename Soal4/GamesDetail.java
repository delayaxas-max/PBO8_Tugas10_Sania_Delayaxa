package soal4;

public class GamesDetail extends ProdukDetail {

    private int waktuMain;

    public GamesDetail(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== INFO GAME ===");
        System.out.println("Judul             : " + judul);     // akses protected
        System.out.println("Developer         : " + penulis);  // akses protected
        System.out.println("Waktu Main        : " + waktuMain + " jam");
    }

    public void mainkanGame() {
        System.out.println("Memainkan game \"" + judul + "\"");
    }
}
