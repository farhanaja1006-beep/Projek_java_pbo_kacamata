package projek_akhir;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Projek_Akhir {

    // Parameter bertipe SUPERCLASS, tapi bisa menerima objek subclass apa pun
    public static void prosesTransaksi(kacamata k) {
        k.cetakStruk();   // POLYMORPHISM: versi method mengikuti objek asli
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            // Satu list bertipe superclass, isinya objek dari kelas yang berbeda
            ArrayList<kacamata> daftarTransaksi = new ArrayList<>();

            System.out.print("Berapa transaksi yang ingin diinput? ");
            int banyak = input.nextInt();
            input.nextLine();

            for (int i = 1; i <= banyak; i++) {
                System.out.println("\n--- Transaksi ke-" + i + " ---");

                while (true) {   // ulangi terus sampai input valid
                    try {
                        System.out.print("Masukkan nama kacamata: ");
                        String nama = input.nextLine();

                        System.out.print("Masukkan harga kacamata: Rp ");
                        double harga = input.nextDouble();

                        System.out.print("Masukkan jumlah beli: ");
                        int jumlah = input.nextInt();
                        input.nextLine();

                        System.out.print("Apakah pembeli member? (y/n): ");
                        String jawab = input.nextLine();

                        kacamata pembeli;   // variabel bertipe superclass

                        if (jawab.equalsIgnoreCase("y")) {
                            System.out.print("Masukkan nama member: ");
                            String namaMember = input.nextLine();
                            pembeli = new KacamataMember(nama, harga, jumlah, namaMember); // UPCASTING
                        } else {
                            pembeli = new kacamata(nama, harga, jumlah);
                        }

                        daftarTransaksi.add(pembeli);
                        break;   // input valid, keluar dari while

                    } catch (InputMismatchException e) {
                        System.out.println("Error: harga dan jumlah harus berupa angka!");
                        input.nextLine();   // buang sisa input yang salah
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }

            // ===== BAGIAN POLYMORPHISM =====
            System.out.println("\n########## HASIL SEMUA TRANSAKSI ##########");

            double totalPendapatan = 0;
            double totalDiskon = 0;

            for (kacamata k : daftarTransaksi) {
                prosesTransaksi(k);
                totalDiskon += k.hitungDiskon();
                totalPendapatan += k.hitungTotalBayar();
            }

            System.out.println("\n========== RINGKASAN ==========");
            System.out.println("Jumlah transaksi : " + daftarTransaksi.size());
            System.out.println("Total diskon     : Rp " + totalDiskon);
            System.out.println("Total pendapatan : Rp " + totalPendapatan);

        } catch (Exception e) {
            // menangkap semua exception lain, misalnya salah input di jumlah transaksi
            System.out.println("Terjadi kesalahan: input tidak valid. Program dihentikan.");

        } finally {
            // selalu dijalankan, baik terjadi error maupun tidak
            input.close();
            System.out.println("\nProgram selesai. Terima kasih!");
        }
    }
}