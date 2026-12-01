package utspemrog;

import java.util.Scanner;
public class uts1 arkana&fajar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=========================================");
        System.out.println("          TOKO BUKU PUSTAKA UISI");
        System.out.println("=========================================");

        System.out.printf("Nama Pembeli: ");
        String nama = scanner.nextLine();

        System.out.printf("status mahasiswa atau umum: ");
        String status = scanner.nextLine();
        System.out.println();

        System.out.println("=== DAFTAR BUKU ===");
        System.out.println("1. Dasar Pemrograman Java\tRp85.000");
        System.out.println("2. Struktur Data\t\tRp95.000");
        System.out.println("3. Basis Data\t\t\tRp78.000");
        System.out.println("4. Jaringan Komputer\t\tRp90.000");

        int subtotal = 0;
        int totalbuku = 0;
        String struk = "";

        for (int i=1; i<=10; i++) {
            int pilih = 0;
            for (int j=1;j <= 10; j++){
                System.out.print("Pilih buku (1-4) :");
                pilih = scanner.nextInt();

                if (pilih >= 1 && pilih <= 4){
                    break;
                } else {
                        System.out.println("kode buku tidak valid, ulangi.");
            }
        }
            
        System.out.print("Jumlah\t: ");
        int jumlah = scanner.nextInt();

        String namabuku = "";
        int hargabuku = 0;
        switch (pilih) {
            case 1:
                namabuku = "Dasar Pemrograman Java";
                hargabuku = 85000;
                break;
            case 2:
                namabuku = "Struktur Data";
                hargabuku = 95000;
                break;
            case 3:
                namabuku = "Basis Data";
                hargabuku = 78000;
                break;
            case 4:
                namabuku = "Jaringan Komputer";
                hargabuku = 90000;
                break;
        }
        int totalharga = hargabuku * jumlah;
        subtotal = subtotal + totalharga;
        totalbuku = totalbuku + jumlah;

        struk = struk + namabuku + " " + jumlah + " = " + totalharga + "\n";
        
        System.out.println("Tambah Buku lagi?");
        String tambah = scanner.next();
        if (tambah.equalsIgnoreCase("NO")) {
            break;
        }
    }
    System.out.print("Bugkus Kado?");
    String kado = scanner.next();

    boolean pakaikado = false;
    if (kado.equalsIgnoreCase("YES")) {
        pakaikado = true;
    }
    int biayakado = 0;
    if (pakaikado) {
        biayakado = totalbuku * 5000;
    }
    int diskon = 0;
    int ongkir = 5000;
    boolean gratisongkir = false;

    if (status.equalsIgnoreCase("mahasiswa")) {
        diskon = subtotal * 10 / 100;
        if (subtotal >= 200000) {
            ongkir = 0;
            gratisongkir = true;
        } else {
            ongkir = 5000;
        } } else {
        diskon = 0;
        if (subtotal >= 200000) {
            ongkir = 0;
            gratisongkir = true;
        } else {
            ongkir = 5000;
        }
    }
    int totalbayar = subtotal - diskon + biayakado + ongkir;
    System.out.println();
    System.out.println("----------------------------------------");
    System.out.println("          STRUK PEMBELIAN BUKU");
    System.out.println("----------------------------------------");
    System.out.println("Nama Pembeli    : " + nama);
    System.out.println("Status          : " + status);
    System.out.println("----------------------------------------");
    System.out.print(struk);
    System.out.println("----------------------------------------");
    System.out.println("Subtotal: Rp" + subtotal);
    System.out.println("Diskon Mahsiswa (10%): Rp" + diskon);
    System.out.println("Bungkus kado (" + totalbuku + " buku)\t: Rp" + biayakado);
    if (gratisongkir) {
        System.out.println("Ongkos kirim : Rp0  (Gratis)");
    } else {
        System.out.println("Ongkos kirim : Rp" + ongkir);
    }
    System.out.println("----------------------------------------");
    System.out.println("Total Bayar: Rp" + totalbayar);
    int uang = 0;
    for (int k =1;k<=10;k++){
        System.out.print("Masukan Uang Bayar = Rp");
        uang = scanner.nextInt();
        if (uang >= totalbayar){
            break;
        } else {
            System.out.println("Uang bayar kurang, ulangi.");
        }
    }
    int kembalian = 0;
    kembalian = uang - totalbayar;
    System.out.println("Kembalian: Rp" + kembalian);
    System.out.println("----------------------------------------");
    System.out.print("Terima kasih sudah berbelanja! ");

    scanner.close();
}
}
