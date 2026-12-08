//package projek_akhir;
//
//public class KacamataMember extends kacamata {
//
//    private String namaMember;
//
//    public KacamataMember(String namaBarang, double harga, int jumlah, String namaMember) {
//        super(namaBarang, harga, jumlah);
//        this.namaMember = namaMember;
//    }
//
//    public String getNamaMember() {
//        return namaMember;
//    }
//
//    public void setNamaMember(String namaMember) {
//        this.namaMember = namaMember;
//    }
//
//    @Override
//    public double hitungDiskon() {
//        return hitungTotalHarga() * 20 / 100;
//    }
//
//    @Override
//    public void cetakStruk() {
//        System.out.println("\n=== HASIL PENJUALAN MEMBER ===");
//        System.out.println("Nama Member : " + getNamaMember());
//        System.out.println("Nama Barang : " + getNamaBarang());
//        System.out.println("Harga       : Rp " + getHarga());
//        System.out.println("Jumlah      : " + getJumlah());
//        System.out.println("Total Harga : Rp " + hitungTotalHarga());
//        System.out.println("Diskon      : Rp " + hitungDiskon());
//        System.out.println("Total Bayar : Rp " + hitungTotalBayar());
//    }
//}