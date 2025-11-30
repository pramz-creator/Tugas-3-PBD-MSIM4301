class Makanan extends MenuItem {
    public Makanan(String nama, double harga) {
        super(nama, harga, "Makanan");
    }

    @Override
    void tampilMenu() {
        System.out.println("NAMA: " + getNama());
        System.out.println("HARGA: Rp" + String.format("%.0f", getHarga()));
    }
}