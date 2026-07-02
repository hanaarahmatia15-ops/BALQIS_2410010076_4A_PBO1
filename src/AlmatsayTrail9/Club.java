package AlmatsayTrail9;

public class Club {
    // Atribut
    private String idClub;
    private String namaClub;
    private String asalDaerah;

    // Constructor
    public Club(String idClub, String namaClub, String asalDaerah) {
        this.idClub = idClub;
        this.namaClub = namaClub;
        this.asalDaerah = asalDaerah;
    }

    // Getter
    public String getIdClub() {
        return idClub;
    }

    public String getNamaClub() {
        return namaClub;
    }

    public String getAsalDaerah() {
        return asalDaerah;
    }

    // Setter
    public void setIdClub(String idClub) {
        this.idClub = idClub;
    }

    public void setNamaClub(String namaClub) {
        this.namaClub = namaClub;
    }

    public void setAsalDaerah(String asalDaerah) {
        this.asalDaerah = asalDaerah;
    }

    // Method menampilkan data club
    public void tampilkanClub() {
        System.out.println("==============================");
        System.out.println("ID Club      : " + idClub);
        System.out.println("Nama Club    : " + namaClub);
        System.out.println("Asal Daerah  : " + asalDaerah);
        System.out.println("==============================");
    }
}