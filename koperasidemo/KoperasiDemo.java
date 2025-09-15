package koperasidemo;

import java.util.Scanner;

public class KoperasiDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Anggota donny = new Anggota("111333444", "Donny", 5000000);

        int pilihan;
        do {
            System.out.println("\n=== Menu Koperasi ===");
            System.out.println("1. Pinjam");
            System.out.println("2. Angsur");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
            case 1:
                System.out.print("Masukkan jumlah yang ingin dipinjam: ");
                double pinjam = sc.nextDouble();
                donny.pinjam(pinjam);
                System.out.println("Jumlah pinjaman saat ini: " + donny.getJumlahPinjaman());
                break;
            case 2:
                System.out.print("Masukkan jumlah angsuran: ");
                double angsur = sc.nextDouble();
                donny.angsur(angsur);
                System.out.println("Jumlah pinjaman saat ini: " + donny.getJumlahPinjaman());
                break;
            case 3:
                System.out.println("Terima kasih!");
                break;
            default:
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 3);

        sc.close();
    }
}
