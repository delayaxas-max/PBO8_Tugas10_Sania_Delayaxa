package Soal3;

public class ProdukDetail {
    protected String judul;
    protected String penulis;
    
    // Constructor dengan parameter judul dan penulis
    public ProdukDetail(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        System.out.println("Produk \"" + judul + "\" telah dibuat.");
    }
    
    // Getter untuk judul
    public String getJudul() {
        return judul;
    }
    
    // Getter untuk penulis
    public String getPenulis() {
        return penulis;
    }
    
    // Setter untuk judul
    public void setJudul(String judul) {
        this.judul = judul;
    }
    
    // Setter untuk penulis
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    // Method yang akan dioverride oleh subclass
    public void displayInfo() {
        System.out.println("\n=== INFO PRODUK ===");
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}