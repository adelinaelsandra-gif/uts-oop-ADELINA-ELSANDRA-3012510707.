class Mobil extends Kendaraan {
    private int jumlahKursi;
    private String transmisi;

    public Mobil(String nama, double hargaSewaPerHari, int jumlahUnit, String kondisi, String transmisi){
        super
        (nama, hargaSewaPerHari, jumlahUnit, kondisi);
        this.jumlahKursi = jumlahKursi;
        this.transmisi = transmisi;
    }
    @Override
    public double hitungBiayaSewa(int hariSewa) {
        double total = getHargaSewaPerHari() * hariSewa;
        if (jumlahKursi > 5) {
        total += 100000;
        return total Biaya;
    }
        @Override
    public void tampilInfo();
        System.out.println("Jumlah Kursi : " + transmisi);
        System.out.println("Transmisi : ");
    }
}
// penggunaan override