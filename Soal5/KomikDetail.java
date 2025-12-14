package Soal5;

public class KomikDetail extends ProdukDetail {

    private int jumlahHalaman;

    public KomikDetail(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    // Getter & Setter
    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }

    // Override method
    @Override
    public void displayInfo() {
        System.out.println("\n=== INFO KOMIK ===");
        System.out.println("Judul          : " + judul);
        System.out.println("Penulis        : " + penulis);
        System.out.println("Jumlah Halaman : " + jumlahHalaman);
    }

    // Method khusus
    public void bacaKomik() {
        System.out.println("Membaca komik \"" + judul + "\"");
    }
}
