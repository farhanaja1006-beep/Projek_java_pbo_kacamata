package projek_akhir;

public class KacamataMember extends kacamata {

    private String namaMember;

    public KacamataMember(String namaBarang, double harga, int jumlah, String namaMember) {
        super(namaBarang, harga, jumlah);
        this.namaMember = namaMember;
    }

    public String getNamaMember() {
        return namaMember;
    }

    public void setNamaMember(String namaMember) {
        this.namaMember = namaMember;
    }

    // OVERRIDE 1: jenis pembeli berbeda
    @Override
    public String getJenisPembeli() {
        return "Member";
    }

    // OVERRIDE 2: diskon berbeda (20%)
    @Override
    public double hitungDiskon() {
        return hitungTotalHarga() * 20 / 100;
    }

    // OVERRIDE 3: struk ditambah nama member, isi lainnya memakai versi induk
    @Override
    public void cetakStruk() {
        super.cetakStruk();
        System.out.println("Nama Member : " + getNamaMember());
    }
}