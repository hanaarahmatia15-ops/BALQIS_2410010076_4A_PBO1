package AlmatsayTrail9;

public class Kategori {
    protected String namaKategori;
    protected double biaya;

    public Kategori(String namaKategori, double biaya) {
        this.namaKategori = namaKategori;
        this.biaya = biaya;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public double getBiaya() {
        return biaya;
    }

    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }

    public double hitungBiaya() {
        return biaya;
    }

    public void tampilkanKategori() {
        System.out.println("Kategori : " + namaKategori);
        System.out.println("Biaya    : Rp" + hitungBiaya());
    }
}