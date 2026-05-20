abstract class Kendaraan {
    private String nama;
    private double hargaSewaPerHari;
    private int jumlahUnit;
    private String kondisi;

    public Kendaraan(String nama, double hargaSewaPerHari, int jumlahUnit, String kondisi) {
        this.nama = nama;
        this.hargaSewaPerHari = hargaSewaPerHari;
        this.jumlahUnit = jumlahUnit;
        this.kondisi = kondisi;
    }
    public void setJumlahUnit(int jumlahUnit) {
        this.jumlahUnit = jumlahUnit

        public String getNama(){
            return nama;
        }
        public double getHargaSewaPerHari(){
            return hargaSewaPerHari;
        }
        public String getJumlahUnit(){
            return getJumlahUnit;
        }
        public String kondisi(){
            return kondisi;
        }
    public abstract double hitungBiayaSewa(int hariSewa);

    public void tampilInfo(){
        System.out.println("Nama : " + nama);
        System.out.println("Harga Per Hari : Rp" + hargaSewaPerHari);
        System.out.println("Jumlah Unit : " + unit);
        System.out.println("Kondisi kendaraan : " + kondisi);

    public void prosesPenyewaan(String penyewa, String petugas, int hariSewa, String jenis kendaraan){
        System.out.println("===Transaksi Sewa===");
        System.out.println("Nama Penyewa : " + penyewa);
        System.out.println("Nama Petugas : " + petugas);
        System. out.println("Hari Sewa : " + hariSewa);
        System.out.println("Jenis Kendaraan : " + nama);
    }

    if (jumlahUnit <= 0) {
            System.out.println("Status : Gagal");
            System.out.println("Alasan : Unit tidak tersedia");
    }

    else if (hariSewa <= 0) {
            System.out.println("Status : Gagal");
            System.out.println("Alasan : Hari sewa tidak valid");
    }
    else if (p.kondisi("Baik")) {
            System.out.println("Status : Gagal");
            System.out.println("Alasan : Kendaraan tidak layak");
        }
    else {
        double totalBiaya = hitungBiayaSewa(hariSewa);
        System.out.println("Status : Berhasil");
        System.out.println("Total Biaya : Rp" + totalBiaya);
        System.out.println("Sisa Unit : " + jumlahUnit);
    }
    }
    }
}
//penambahan class, if else, public void.