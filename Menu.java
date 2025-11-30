import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Menu {
    private List<MenuItem> daftarMenu;
    private static final String FILE_MENU = "daftar_menu.txt";

    public Menu() {
        this.daftarMenu = new ArrayList<>();
        muatMenu();
    }

    public List<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
        simpanMenu();
    }

    public void tampilkanMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu restoran masih kosong.");
            return;
        }
        System.out.println("\n=== MENU RESTORAN ===");
        int i = 1;
        for (MenuItem item : daftarMenu) {
            System.out.println("\nItem No. " + i++);
            item.tampilMenu();
        }
        System.out.println("=====================\n");
    }

    public MenuItem cariItem(String namaItem) throws ItemTidakDitemukanException {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(namaItem)) {
                return item;
            }
        }
        throw new ItemTidakDitemukanException("Item '" + namaItem + "' tidak ditemukan dalam menu.");
    }

    private void simpanMenu() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_MENU))) {
            for (MenuItem item : daftarMenu) {
                String baris = "";
                if (item instanceof Makanan) {
                    Makanan m = (Makanan) item;
                    baris = "Makanan," + m.getNama() + "," + m.getHarga();
                } else if (item instanceof Minuman) {
                    Minuman mn = (Minuman) item;
                    baris = "Minuman," + mn.getNama() + "," + mn.getHarga();
                } else if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    baris = "Diskon," + d.getNama() + "," + d.getDiskon();
                }
                writer.println(baris);
            }
        } catch (IOException e) {
            System.err.println("Gagal menyimpan menu ke file: " + e.getMessage());
        }
    }

    private void muatMenu() {
        try (Scanner scanner = new Scanner(new File(FILE_MENU))) {
            while (scanner.hasNextLine()) {
                String baris = scanner.nextLine();
                String[] parts = baris.split(",");
                if (parts.length >= 3) { 
                    String tipe = parts[0];
                    String nama = parts[1];
                    
                    if (tipe.equals("Makanan") && parts.length == 3) {
                        double harga = Double.parseDouble(parts[2]);
                        Makanan m = new Makanan(nama, harga);
                        daftarMenu.add(m);
                    } else if (tipe.equals("Minuman") && parts.length == 3) {
                        double harga = Double.parseDouble(parts[2]);
                        Minuman mn = new Minuman(nama, harga);
                        daftarMenu.add(mn);
                    } else if (tipe.equals("Diskon") && parts.length == 3) {
                        double diskon = Double.parseDouble(parts[2]);
                        Diskon d = new Diskon(nama, diskon);
                        daftarMenu.add(d);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File menu tidak ditemukan. Membuat daftar menu baru.");
        } catch (Exception e) {
            System.err.println("Gagal memuat menu dari file: " + e.getMessage());
        }
    }
}

class ItemTidakDitemukanException extends Exception {
    public ItemTidakDitemukanException(String message) {
        super(message);
    }
}