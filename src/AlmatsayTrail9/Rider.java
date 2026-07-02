package AlmatsayTrail9;

public class Rider {

    private static int counter = 1;

    private String noRider;
    private String namaRider;
    private int umur;
    private String noHp;
    private String motor;
    private String ukuranJersey;
    private Club club;
    private boolean sudahDaftar;

    public Rider(String namaRider, int umur, String noHp, String motor, String ukuranJersey, Club club) {
        this.noRider = String.format("RD%03d", counter++);
        this.namaRider = namaRider;
        this.umur = umur;
        this.noHp = noHp;
        this.motor = motor;
        this.ukuranJersey = ukuranJersey;
        this.club = club;
        this.sudahDaftar = false;
    }
    
    public String getukuranJersey() {
    return ukuranJersey;
    }

    public String getNoRider() {
        return noRider;
    }

    public String getNamaRider() {
        return namaRider;
    }

    public void setNamaRider(String namaRider) {
        this.namaRider = namaRider;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }
    
    public void setUkuranJersey(String ukuranJersey){
        this.ukuranJersey = ukuranJersey;
    }

    public Club getClub() {
        return club;
    }

    public void setClub(Club club) {
        this.club = club;
    }

    public boolean isSudahDaftar() {
        return sudahDaftar;
    }

    public void setSudahDaftar(boolean sudahDaftar) {
        this.sudahDaftar = sudahDaftar;
    }

    public void tampilkanRider() {
        System.out.println("==============================");
        System.out.println("No Rider     : " + noRider);
        System.out.println("Nama Rider   : " + namaRider);
        System.out.println("Umur         : " + umur + " Tahun");
        System.out.println("No HP        : " + noHp);
        System.out.println("Motor        : " + motor);
        System.out.println("Ukuran Jersey: " + ukuranJersey);
        System.out.println("Club         : " + club.getNamaClub());
        System.out.println("==============================");
    }
}