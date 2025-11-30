import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ManajemenRestoran {
    private static final Menu menuRestoran = new Menu();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        tampilkanMenuUtama();
    }

    private static void tampilkanMenuUtama() {
        int pilihan;
        do {
            try {
                System.out.println("\n=== MANAJEMEN RESTORAN ===");
                System.out.println("1. Tambah Item Menu");
                System.out.println("2. Tampilkan Menu Restoran");
                System.out.println("3. Buat Pesanan Baru");
                System.out.println("4. Muat dan Tampilkan Struk Pesanan");
                System.out.println("5. Keluar");
                System.out.print("Pilih opsi: ");
                pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1 -> tambahItemMenu();
                    case 2 -> menuRestoran.tampilkanMenu();
                    case 3 -> buatPesanan(); 
                    case 4 -> muatDanTampilkanStruk();
                    case 5 -> System.out.println("Terima kasih. Program selesai.");
                    default -> System.out.println("Pilhan tidak valid. Silakan coba lagi.");
                }
            } catch (InputMismatchException e) {
                System.err.println("Input tidak valid. Harap masukkan angka.");
                scanner.nextLine();
                pilihan = 0;
            }
        } while (pilihan != 5);
    }

    private static void tambahItemMenu() {
        try {
            System.out.println("\n--- TAMBAH ITEM MENU ---");
            System.out.println("1. Makanan");
            System.out.println("2. Minuman");
            System.out.println("3. Diskon");
            System.out.print("Pilih tipe item: ");
            int tipe = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nama Item: ");
            String nama = scanner.nextLine();

            switch (tipe) {
                case 1 -> {
                    System.out.print("Harga Makanan (contoh: 50000): ");
                    double hargaM = scanner.nextDouble();
                    scanner.nextLine();
                    Makanan makanan = new Makanan(nama, hargaM); 
                    menuRestoran.tambahItem(makanan);
                }
                case 2 -> {
                    System.out.print("Harga Minuman (contoh: 15000): ");
                    double hargaMn = scanner.nextDouble();
                    scanner.nextLine();

                    Minuman minuman = new Minuman(nama, hargaMn); 
                    menuRestoran.tambahItem(minuman);
                }
                case 3 -> {
                    System.out.print("Persentase Diskon (contoh: 0.1 untuk 10%): ");
                    double diskon = scanner.nextDouble();
                    scanner.nextLine();

                    Diskon diskonItem = new Diskon(nama, diskon); 
                    menuRestoran.tambahItem(diskonItem);
                }
                default -> System.out.println("Tipe item tidak valid.");
            }
        } catch (InputMismatchException e) {
            System.err.println("Input harga/diskon tidak valid. Harap masukkan angka.");
            scanner.nextLine();
        }
    }

    private static void buatPesanan() {
        System.out.print("\nMasukkan Nama Pelanggan untuk Pesanan ini: ");
        String namaPelanggan = scanner.nextLine().trim();

        Pesanan pesanan = new Pesanan(namaPelanggan); 
        String namaItem;

        menuRestoran.tampilkanMenu();

        System.out.println("\n--- BUAT PESANAN (Ketik 'selesai' untuk mengakhiri) ---");

        do {
            System.out.print("Masukkan nama menu yang dipesan: ");
            namaItem = scanner.nextLine();
            if (namaItem.equalsIgnoreCase("selesai")) {
                break;
            }

            try {
                MenuItem item = menuRestoran.cariItem(namaItem); 
                
                int kuantitas = 1;
                if (!(item instanceof Diskon)) {
                    System.out.print("Jumlah yang dipesan: ");
                    try {
                        kuantitas = scanner.nextInt();
                        if (kuantitas <= 0) kuantitas = 1; 
                    } catch (InputMismatchException e) {
                        kuantitas = 1; 
                        System.err.println("Input kuantitas tidak valid, dihitung 1.");
                    }
                    scanner.nextLine(); 
                }
                
                pesanan.tambahItem(item, kuantitas); 
                System.out.println(">> " + item.getNama() + " (" + kuantitas + "x) ditambahkan ke pesanan.");
                
            } catch (Exception e) { 
                System.err.println(e.getMessage());
            }

        } while (true);
        
        if (pesanan.isPesananKosong()) {
            System.out.println("Pesanan dibatalkan karena kosong.");
            return;
        }

        pesanan.hitungTotalBiaya();
        pesanan.tampilkanStruk();
        pesanan.simpanStruk();
    }

    private static void muatDanTampilkanStruk() {
        System.out.print("Masukkan nama file struk yang akan dimuat (Contoh: struk_pak_budi_29112025_090000.txt): ");
        String namaFile = scanner.nextLine();

        try (Scanner fileScanner = new Scanner(new File(namaFile))) {
            System.out.println("\n=== ISI STRUK DARI FILE: " + namaFile + " ===");
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
            System.out.println("========================================");
        } catch (FileNotFoundException e) {
            System.err.println("Error: File struk '" + namaFile + "' tidak ditemukan.");
        }
    }
}