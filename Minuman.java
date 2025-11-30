class Minuman extends MenuItem {
    public Minuman(String nama, double harga) {
        super(nama, harga, "Minuman");
    }

    @Override
    void tampilMenu() {
        System.out.println("NAMA: " + getNama());
        System.out.println("HARGA: Rp" + String.format("%.0f", getHarga()));
    }
}