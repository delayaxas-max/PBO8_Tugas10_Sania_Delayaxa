package Soal1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Bentuk> daftarBentuk = new ArrayList<>();
        
        System.out.println("====================================");
        System.out.println("PROGRAM POLIMORFISME BENTUK GEOMETRI");
        System.out.println("====================================\n");
        
        // Membuat objek dari setiap kelas turunan
        // 1. Persegi Panjang
        System.out.println("INPUT DATA PERSEGI PANJANG");
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();
        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();
        Bentuk persegiPanjang = new PersegiPanjang(panjang, lebar);
        daftarBentuk.add(persegiPanjang);
        
        // 2. Bujur Sangkar
        System.out.println("\nINPUT DATA BUJUR SANGKAR");
        System.out.print("Masukkan sisi: ");
        double sisi = input.nextDouble();
        Bentuk bujurSangkar = new BujurSangkar(sisi);
        daftarBentuk.add(bujurSangkar);
        
        // 3. Segitiga
        System.out.println("\nINPUT DATA SEGITIGA");
        System.out.print("Masukkan alas: ");
        double alas = input.nextDouble();
        System.out.print("Masukkan tinggi: ");
        double tinggi = input.nextDouble();
        Bentuk segitiga = new Segitiga(alas, tinggi);
        daftarBentuk.add(segitiga);
        
        // 4. Lingkaran
        System.out.println("\nINPUT DATA LINGKARAN");
        System.out.print("Masukkan jari-jari: ");
        double jariJari = input.nextDouble();
        Bentuk lingkaran = new Lingkaran(jariJari);
        daftarBentuk.add(lingkaran);
        
        input.close();
        
        System.out.println("\n====================================");
        System.out.println("HASIL PERHITUNGAN LUAS");
        System.out.println("====================================\n");
        
        // Demonstrasi polimorfisme
        for (Bentuk bentuk : daftarBentuk) {
            bentuk.tampil(); // Akan memanggil method tampil() sesuai dengan objek sebenarnya
        }
        
        // Menghitung total luas semua bentuk
        double totalLuas = 0;
        for (Bentuk bentuk : daftarBentuk) {
            totalLuas += bentuk.luas(); // Memanggil method luas() sesuai dengan objek
        }
        
        System.out.println("====================================");
        System.out.printf("TOTAL LUAS SEMUA BENTUK: %.2f\n", totalLuas);
        System.out.println("====================================\n");
        
        // Contoh penggunaan instanceof
        System.out.println("INFORMASI TIPE SETIAP BENTUK:");
        System.out.println("====================================");
        for (Bentuk bentuk : daftarBentuk) {
            if (bentuk instanceof PersegiPanjang) {
                System.out.println("- Persegi Panjang");
            } else if (bentuk instanceof BujurSangkar) {
                System.out.println("- Bujur Sangkar");
            } else if (bentuk instanceof Segitiga) {
                System.out.println("- Segitiga");
            } else if (bentuk instanceof Lingkaran) {
                System.out.println("- Lingkaran");
            }
        }
    }
}