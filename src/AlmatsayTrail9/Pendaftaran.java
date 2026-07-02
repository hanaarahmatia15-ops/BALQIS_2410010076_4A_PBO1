package AlmatsayTrail9;

public class Pendaftaran {

    private static int counter = 1;

    private String noPendaftaran;
    private Rider rider;
    private Event event;
    private Kategori kategori;
    private String statusPembayaran;

    public Pendaftaran(Rider rider, Event event, Kategori kategori, String statusPembayaran) {
        this.noPendaftaran = String.format("DF%03d", counter++);
        this.rider = rider;
        this.event = event;
        this.kategori = kategori;
        this.statusPembayaran = statusPembayaran;

        // Rider otomatis menjadi sudah terdaftar
        rider.setSudahDaftar(true);
    }

    public String getNoPendaftaran() {
        return noPendaftaran;
    }

    public Rider getRider() {
        return rider;
    }

    public Event getEvent() {
        return event;
    }

    public Kategori getKategori() {
        return kategori;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public void tampilkanPendaftaran() {
        System.out.println("==========================================");
        System.out.println("        DATA PENDAFTARAN EVENT");
        System.out.println("==========================================");
        System.out.println("No Pendaftaran : " + noPendaftaran);
        System.out.println("No Rider       : " + rider.getNoRider());
        System.out.println("Nama Rider     : " + rider.getNamaRider());
        System.out.println("Club           : " + rider.getClub().getNamaClub());
        System.out.println("Motor          : " + rider.getMotor());
        System.out.println("Ukuran Jersey  : " + rider.getukuranJersey());
        System.out.println("Kategori       : " + kategori.getNamaKategori());
        System.out.println("Biaya          : Rp" + kategori.hitungBiaya());
        System.out.println("Status Bayar   : " + statusPembayaran);
        System.out.println("Event          : " + event.getNamaEvent());
        System.out.println("Lokasi         : " + event.getLokasi());
        System.out.println("Tanggal        : " + event.getTanggal());
        System.out.println("==========================================");
    }
}