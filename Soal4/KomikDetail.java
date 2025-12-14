package soal4;

public class KomikDetail extends ProdukDetail {

    private int jumlahHalaman;

    public KomikDetail(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== INFO KOMIK ===");
        System.out.println("Judul          : " + judul);     // akses protected
        System.out.println("Penulis        : " + penulis);  // akses protected
        System.out.println("Jumlah Halaman : " + jumlahHalaman);
    }

    public void bacaKomik() {
        System.out.println("Membaca komik \"" + judul + "\"");
    }
}
