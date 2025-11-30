class Diskon extends MenuItem {
    private double diskon;

    public Diskon(String nama, double diskon) {
        super(nama, 0.0, "Diskon");
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    public void setDiskon(double diskon) {
        this.diskon = diskon;
    }

    @Override
    void tampilMenu() {
        System.out.println("PROMO: " + getNama());
        System.out.println("DISKON: " + (int)(diskon * 100) + "%");
    }
}