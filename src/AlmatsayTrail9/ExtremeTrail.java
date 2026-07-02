package AlmatsayTrail9;

public class ExtremeTrail extends Kategori {

    public ExtremeTrail() {
        super("Extreme Trail", 250000);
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