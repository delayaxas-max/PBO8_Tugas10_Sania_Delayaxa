package Soal3;

public class KomikDetail extends ProdukDetail {
    
    private int jumlahHalaman;
    
    public KomikDetail(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis); 
        this.jumlahHalaman = jumlahHalaman;
        System.out.println("Jumlah halaman: " + jumlahHalaman);
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }

    // Method override yang menampilkan semua property
    @Override
    public void displayInfo() {
        // Memanggil method dari superclass untuk menampilkan property dari ProdukDetail
        System.out.println("\n=== INFO KOMIK DETAIL ===");
        System.out.println("Judul           : " + judul);
        System.out.println("Penulis         : " + penulis);
        System.out.println("Jumlah Halaman  : " + jumlahHalaman + " halaman");
        System.out.println("Tipe            : Komik");
        System.out.println("--------------------------");
    }

    // Method khusus untuk KomikDetail
    public void bacaKomik() {
        System.out.println("Membaca komik \"" + judul + "\" (" + jumlahHalaman + " halaman)");
    }
    
    public void estimasiWaktuBaca() {
        int estimasiMenit = jumlahHalaman * 2; 
        int jam = estimasiMenit / 60;
        int menit = estimasiMenit % 60;
        
        if (jam > 0) {
            System.out.println("Estimasi waktu baca: " + jam + " jam " + menit + " menit");
        } else {
            System.out.println("Estimasi waktu baca: " + menit + " menit");
        }
    }
    
    // Method getInfoProduk yang sebelumnya bisa tetap ada atau dihapus
    public void getInfoProduk() {
        displayInfo(); // Memanggil method override
    }
}