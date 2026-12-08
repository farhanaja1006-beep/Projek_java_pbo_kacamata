package projek_akhir;

public class kacamata {

    private String namaBarang;
    private double harga;
    private int jumlah;

    public kacamata(String namaBarang, double harga, int jumlah) {
        if (harga <= 0 || jumlah <= 0) {
            throw new IllegalArgumentException("Harga dan jumlah harus lebih dari 0!");
        }
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    // ===== Method yang akan di-OVERRIDE subclass (dasar polymorphism) =====

    public String getJenisPembeli() {
        return "Pembeli Biasa";
    }

    public double hitungDiskon() {
        return 0;   // pembeli biasa tidak dapat diskon
    }

    public void cetakStruk() {
        System.out.println("\n=== STRUK " + getJenisPembeli().toUpperCase() + " ===");
        System.out.println("Nama Barang : " + getNamaBarang());
        System.out.println("Harga       : Rp " + getHarga());
        System.out.println("Jumlah      : " + getJumlah());
        System.out.println("Total Harga : Rp " + hitungTotalHarga());
        System.out.println("Diskon      : Rp " + hitungDiskon());
        System.out.println("Total Bayar : Rp " + hitungTotalBayar());
    }

    // ===== Method biasa (tidak di-override) =====

    public double hitungTotalHarga() {
        return harga * jumlah;
    }

    public double hitungTotalBayar() {
        return hitungTotalHarga() - hitungDiskon();
    }
}