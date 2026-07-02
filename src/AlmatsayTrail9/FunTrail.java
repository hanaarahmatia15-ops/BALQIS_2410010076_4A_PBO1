package AlmatsayTrail9;

public class FunTrail extends Kategori {

    public FunTrail() {
        super("Fun Trail", 150000);
    }

    @Override
    public double hitungBiaya() {
        return biaya;
    }

    @Override
    public void tampilkanKategori() {
        System.out.println("Kategori : " + namaKategori);
        System.out.println("Biaya    : Rp" + hitungBiaya());
    }
}