class Motor extends Kendaraan {
    private String jenisMotor;

public Motor(String nama, double hargaSewaPerHari, int jumlahUnit, String kondisi, String jenisMotor) {
    super(nama, hargaSewaPerHari,jumlahUnit,kondisi);
    this.jenisMotor = jenisMotor;
}
@Override
public double hitungBiayaSewa(int hariSewa){
    double total; = getHargaSewaPerHari() * hariSewa;
    if(p.jenisMotor("Sport"))
        total += 50000;
}
    return total;

@Override
public void tampilInfo(){
    super.tampilInfo();
    System.out.println("Jenis Motor: ");
}
}
