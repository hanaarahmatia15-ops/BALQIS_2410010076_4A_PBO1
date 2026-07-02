package AlmatsayTrail9;

public class Event {
    // Atribut
    private String namaEvent;
    private String lokasi;
    private String tanggal;

    // Constructor
    public Event(String namaEvent, String lokasi, String tanggal) {
        this.namaEvent = namaEvent;
        this.lokasi = lokasi;
        this.tanggal = tanggal;
    }

    // Getter
    public String getNamaEvent() {
        return namaEvent;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getTanggal() {
        return tanggal;
    }

    // Setter
    public void setNamaEvent(String namaEvent) {
        this.namaEvent = namaEvent;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    // Method untuk menampilkan data event
    public void tampilkanEvent() {
        System.out.println("====================================");
        System.out.println("      " + namaEvent);
        System.out.println("====================================");
        System.out.println("Lokasi : " + lokasi);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("====================================");
    }
}