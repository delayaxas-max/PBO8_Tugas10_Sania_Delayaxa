package Soal7;

public class MainTransportasi {
    public static void main(String[] args) {
        System.out.println("=== SISTEM INFORMASI KENDARAAN ===\n");
        
        System.out.println("1. KENDARAAN DARAT - MOBIL:");
        System.out.println("===========================");
        Mobil mobil1 = new Mobil("Toyota Avanza", 120, 7, 4, "Bensin", true);
        Mobil mobil2 = new Mobil("Honda Brio", 110, 5, 4, "Bensin", true);
        
        mobil1.info();
        mobil1.bergerak();
        mobil1.klakson();
        mobil1.nyalakanAC();
        mobil1.berhenti();
        
        System.out.println("\n");
        mobil2.info();
        mobil2.bergerak();
        
        System.out.println("\n2. KENDARAAN UDARA - PESAWAT:");
        System.out.println("============================");
        Pesawat pesawat1 = new Pesawat("Boeing 737", 850, 180, 12500, 5000, "Garuda Indonesia");
        Pesawat pesawat2 = new Pesawat("Airbus A320", 870, 150, 11800, 4500, "Lion Air");
        
        pesawat1.info();
        pesawat1.takeOff();
        pesawat1.terbang();
        pesawat1.landing();
        pesawat1.berhenti();
        
        System.out.println("\n");
        pesawat2.info();
        pesawat2.takeOff();
        
        System.out.println("\n3. KENDARAAN LAUT - KAPAL:");
        System.out.println("==========================");
        Kapal kapal1 = new Kapal("KM Lawit", 40, 500, 1500.5, 3, "Kapal Penumpang");
        Kapal kapal2 = new Kapal("MV Baruna", 35, 800, 2500.0, 4, "Kapal Ferry");
        
        kapal1.info();
        kapal1.bergerak();
        kapal1.layar();
        kapal1.tiupSirene();
        kapal1.berlabuh();
        
        System.out.println("\n");
        kapal2.info();
        kapal2.bergerak();
        
        System.out.println("\n4. POLIMORFISME KENDARAAN:");
        System.out.println("=========================");
        Kendaraan[] daftarKendaraan = new Kendaraan[6];
        
        daftarKendaraan[0] = mobil1;
        daftarKendaraan[1] = mobil2;
        daftarKendaraan[2] = pesawat1;
        daftarKendaraan[3] = pesawat2;
        daftarKendaraan[4] = kapal1;
        daftarKendaraan[5] = kapal2;
        
        System.out.println("\nMenampilkan semua kendaraan:");
        for (Kendaraan kendaraan : daftarKendaraan) {
            kendaraan.info();
        }
        
        System.out.println("\n5. MENGGUNAKAN GETTER:");
        System.out.println("======================");
        System.out.println("Nama Mobil 1: " + mobil1.getNama());
        System.out.println("Kecepatan: " + mobil1.getKecepatan() + " km/jam");
        System.out.println("Bahan Bakar: " + mobil1.getBahanBakar());
        
        System.out.println("\nNama Pesawat 1: " + pesawat1.getNama());
        System.out.println("Jarak Tempuh: " + pesawat1.getJarakTempuh() + " km");
        System.out.println("Maskapai: " + pesawat1.getMaskapai());
        
        System.out.println("\nNama Kapal 1: " + kapal1.getNama());
        System.out.println("Tonase: " + kapal1.getTonase() + " ton");
        System.out.println("Jenis: " + kapal1.getJenisKapal());
        
        System.out.println("\n6. STATISTIK KENDARAAN:");
        System.out.println("======================");
        int totalKapasitas = 0;
        int totalKecepatan = 0;
        
        for (Kendaraan kendaraan : daftarKendaraan) {
            totalKapasitas += kendaraan.getKapasitasPenumpang();
            totalKecepatan += kendaraan.getKecepatan();
        }
        
        double rataRataKecepatan = (double) totalKecepatan / daftarKendaraan.length;
        
        System.out.println("Total kendaraan: " + daftarKendaraan.length);
        System.out.println("Total kapasitas penumpang: " + totalKapasitas + " orang");
        System.out.println("Rata-rata kecepatan: " + String.format("%.2f", rataRataKecepatan) + " km/jam");
    }
}