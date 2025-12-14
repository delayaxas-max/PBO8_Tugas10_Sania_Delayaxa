package Soal2;

public class MainUniversitas {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM DATA UNIVERSITAS MENGGUNAKAN INTERFACE ===\n");
        
        // Membuat objek Universitas
        Universitas univ = new Universitas(
            "Universitas Suryakancana",
            "Pasir Gede",
            "08123-3210-3123",
            "Jawa Barat",
            "Indonesia"
        );
        
        // Menampilkan data menggunakan method dari interface
        univ.tampilData();
        
        System.out.println("\n=== MENGGUNAKAN GETTER ===");
        System.out.println("Nama Universitas: " + univ.getNamaUniversitas());
        System.out.println("Alamat          : " + univ.getAlamat());
        System.out.println("Telepon         : " + univ.getTelepon());
        System.out.println("Provinsi        : " + univ.getProvinsi());
        System.out.println("Negara          : " + univ.getNegara());
        
        System.out.println("\n=== MEMBUAT OBJEK LAIN ===");
        Universitas univ2 = new Universitas(
            "Universitas Indonesia",
            "Depok",
            "021-7867222",
            "Jawa Barat",
            "Indonesia"
        );
        
        univ2.tampilData();
    }
}