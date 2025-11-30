import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap; 
import java.util.Map;   
import java.util.List;
import java.util.ArrayList;

class Pesanan {
    private final Map<MenuItem, Integer> itemPesanan;
    private final List<Diskon> diskonPesanan; 
    private double totalBiaya;
    private final LocalDateTime waktuPesan;
    private final String namaPelanggan; 

    public Pesanan(String namaPelanggan) {
        this.itemPesanan = new HashMap<>(); 
        this.diskonPesanan = new ArrayList<>();
        this.totalBiaya = 0.0;
        this.waktuPesan = LocalDateTime.now();
        this.namaPelanggan = namaPelanggan;
    }

    public void tambahItem(MenuItem item, int kuantitas) {
        if (item instanceof Diskon) {
            diskonPesanan.add((Diskon) item);
            return;
        }

        itemPesanan.merge(item, kuantitas, Integer::sum);
    }
    
    public boolean isPesananKosong() {
        return itemPesanan.isEmpty() && diskonPesanan.isEmpty();
    }

    public double hitungTotalBiaya() {
        double subtotal = 0.0;
        double diskonTotal = 0.0;

        for (Map.Entry<MenuItem, Integer> entry : itemPesanan.entrySet()) {
            MenuItem item = entry.getKey();
            int kuantitas = entry.getValue();
            subtotal += item.getHarga() * kuantitas;
        }
        
        for (Diskon d : diskonPesanan) {
            diskonTotal += d.getDiskon();
        }

        totalBiaya = subtotal * (1.0 - diskonTotal);
        return totalBiaya;
    }

    public void tampilkanStruk() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedWaktu = waktuPesan.format(formatter);
        double subtotal = 0.0;
        double diskonTotal = 0.0;
        
        System.out.println("\n=== STRUK PESANAN ===");
        System.out.println("Pelanggan: " + namaPelanggan); 
        System.out.println("Waktu: " + formattedWaktu);
        System.out.println("-------------------------------------");

        for (Map.Entry<MenuItem, Integer> entry : itemPesanan.entrySet()) {
            MenuItem item = entry.getKey();
            int kuantitas = entry.getValue();
            double hargaPerItem = item.getHarga();
            double totalHargaItem = hargaPerItem * kuantitas;

            System.out.printf("%d x %s @Rp%.0f\tRp%.0f%n", 
                              kuantitas, item.getNama(), hargaPerItem, totalHargaItem);
            subtotal += totalHargaItem;
        }
        
        for (Diskon d : diskonPesanan) {
            System.out.println("Diskon: " + d.getNama() + " (" + (int)(d.getDiskon() * 100) + "%)");
            diskonTotal += d.getDiskon();
        }
        
        System.out.println("-------------------------------------");
        System.out.println("Subtotal:\t\tRp" + String.format("%.0f", subtotal));
        System.out.println("Total Diskon:\t\t" + (int)(diskonTotal * 100) + "%");
        hitungTotalBiaya();
        System.out.println("TOTAL BAYAR:\t\tRp" + String.format("%.0f", totalBiaya));
        System.out.println("=====================================");
    }

    public void simpanStruk() {
        String namaFilePelanggan = namaPelanggan.trim().replaceAll("[^a-zA-Z0-9]+", "_").toLowerCase();
        
        DateTimeFormatter fileFormatter = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        String formattedTime = waktuPesan.format(fileFormatter);
        String namaFileStruk = "struk_" + namaFilePelanggan + "_" + formattedTime + ".txt";

        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFileStruk))) {
            DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            double subtotal = 0.0;
            double diskonTotal = 0.0;

            writer.println("=== STRUK PESANAN ===");
            writer.println("Pelanggan: " + namaPelanggan);
            writer.println("Waktu: " + waktuPesan.format(displayFormatter));
            writer.println("-------------------------------------");

            for (Map.Entry<MenuItem, Integer> entry : itemPesanan.entrySet()) {
                MenuItem item = entry.getKey();
                int kuantitas = entry.getValue(); 
                double hargaPerItem = item.getHarga();
                double totalHargaItem = hargaPerItem * kuantitas;

                writer.printf("%d x %s @Rp%.0f\tRp%.0f%n", 
                              kuantitas, item.getNama(), hargaPerItem, totalHargaItem);
                subtotal += totalHargaItem;
            }

            // Loop untuk Diskon
            for (Diskon d : diskonPesanan) {
                writer.println("Diskon: " + d.getNama() + " (" + (int)(d.getDiskon() * 100) + "%)");
                diskonTotal += d.getDiskon();
            }
            
            hitungTotalBiaya(); 

            writer.println("-------------------------------------");
            writer.println("Subtotal:\t\tRp" + String.format("%.0f", subtotal));
            writer.println("Total Diskon:\t\t" + (int)(diskonTotal * 100) + "%");
            writer.println("TOTAL BAYAR:\t\tRp" + String.format("%.0f", totalBiaya));
            writer.println("=====================================");
            
            System.out.println("Struk pesanan telah disimpan ke file: " + namaFileStruk);
            
        } catch (IOException e) {
            System.err.println("Gagal menyimpan struk ke file: " + e.getMessage());
        }
    }
}