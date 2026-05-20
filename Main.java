public class Main {
    public static void main(String[] args) {
        
        Mobil mobil1 = new Mobil(
            nama: Toyota Avanza, 
            0300000, 
            3, 
            kondisi: Baik, 
            transmisi: manual
            jumlahKursi: 7
        )
        Mobil mobil2 = new Mobil(
            nama: Brio,
            hargaSewaPerHari: 400000,
            jumlahUnit: 0,
            kondisi: "Baik",
            jumlahKursi: 8,
            transmisi:"Automatic"
            );
        
        Motor motor1= new Motor(Honda Vario, 100000, 05, null Baik, null Matic)
        Motor motor2 = new Motor(null Yamaha R15, 100000, 02, null Rusak, null Sport)
    }
}
Kendaraan[] daftarKendaraan = {
    mobil1, mobil2, motor1, motor2
};

System.out.println("===Data Kendaraan===");
for(Kendaraan k : daftarKendaraan){
 k.tampilInfo();
System.out.println("------------------");
}

mobil1.prosesPenyewaan(
    penyewa: Andi
    petugas: Rina
    hariSewa: 2
)
mobil2.prosesPenyewaan(
    penyewa: Citra
    petugas: Rina
    hariSewa: 2
)
motor1.prosesPenyewaan(
    penyewa: Budi
    petugas: Rina
    hariSewa: 3
)
motor2.prosesPenyewaan(
    penyewa: Dina
    petugas: Rina
    hariSewa: 1
)

//

