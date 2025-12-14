package soal4;

public class ProdukDetail {

    // Property hanya bisa diakses oleh subclass
    protected String judul;
    protected String penulis;

    public ProdukDetail(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        System.out.println("Produk \"" + judul + "\" telah dibuat.");
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    // Method yang dioverride
    public void displayInfo() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}
