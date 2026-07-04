package AlmatsayTrail9;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Event event = new Event(
                "Almatsay 9 Trail Adventure",
                "Kiram Park, Kalimantan Selatan",
                "20 September 2026");
        
        // Mutator
        event.setLokasi("Kiram Park, Kalimantan Selatan");

        Club[] daftarClub = new Club[100];
        Rider[] daftarRider = new Rider[100];
        Pendaftaran[] daftarPendaftaran = new Pendaftaran[100];

        int jumlahClub = 0;
        int jumlahRider = 0;
        int jumlahPendaftaran = 0;

        int pilihan;

        do {

            System.out.println("\n======================================");
            System.out.println("     ALMATSAY 9 TRAIL ADVENTURE");
            System.out.println("======================================");
            System.out.println("1. Data Club");
            System.out.println("2. Data Rider");
            System.out.println("3. Pendaftaran Event");
            System.out.println("4. Daftar Peserta");
            System.out.println("5. Keluar");
            System.out.println("======================================");
            try {
                System.out.print("Pilih Menu : ");
                pilihan = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("\nInput harus berupa angka!");
                input.nextLine(); // membersihkan input yang salah
                pilihan = 0;
                continue;
            }

            switch (pilihan) {

                case 1:

                    System.out.println("\n===== TAMBAH CLUB =====");

                    System.out.print("ID Club        : ");
                    String idClub = input.nextLine();

                    System.out.print("Nama Club      : ");
                    String namaClub = input.nextLine();

                    System.out.print("Asal Daerah    : ");
                    String asal = input.nextLine();

                    daftarClub[jumlahClub] = new Club(idClub, namaClub, asal);
                    jumlahClub++;

                    System.out.println("\nData Club berhasil ditambahkan.");
                    break;

                case 2:

                    if (jumlahClub == 0) {
                        System.out.println("\nBelum ada data club.");
                        break;
                    }

                    System.out.println("\n===== TAMBAH RIDER =====");

                    System.out.print("Nama Rider : ");
                    String nama = input.nextLine();

                    System.out.print("Umur : ");
                    int umur = input.nextInt();
                    input.nextLine();

                    System.out.print("No HP : ");
                    String noHp = input.nextLine();

                    System.out.print("Motor : ");
                    String motor = input.nextLine();

                    // Input Ukuran Jersey
                    System.out.println("\nUkuran Jersey");
                    System.out.println("1. S");
                    System.out.println("2. M");
                    System.out.println("3. L");
                    System.out.println("4. XL");
                    System.out.println("5. XXL");
                    System.out.print("Pilih : ");

                    int pilihJersey = input.nextInt();
                    input.nextLine();

                    String ukuranJersey;

                    switch (pilihJersey) {
                        case 1:
                            ukuranJersey = "S";
                            break;
                        case 2:
                            ukuranJersey = "M";
                            break;
                        case 3:
                            ukuranJersey = "L";
                            break;
                        case 4:
                            ukuranJersey = "XL";
                            break;
                        case 5:
                            ukuranJersey = "XXL";
                            break;
                        default:
                            ukuranJersey = "L";
                            break;
                    }

                    System.out.println("\nDaftar Club");

                    for (int i = 0; i < jumlahClub; i++) {
                        System.out.println((i + 1) + ". "
                                + daftarClub[i].getNamaClub());
                    }

                    int pilihClub;
                        try {
                            System.out.print("Pilih Club : ");
                            pilihClub = input.nextInt();
                            input.nextLine();

                            if (pilihClub < 1 || pilihClub > jumlahClub) {
                                throw new Exception("Pilihan club tidak tersedia.");
                            }

                        } catch (Exception e) {
                            System.out.println("Error : " + e.getMessage());
                            break;
                        }

                    Rider rider = new Rider(
                            nama,
                            umur,
                            noHp,
                            motor,
                            ukuranJersey,
                            daftarClub[pilihClub - 1]);

                    daftarRider[jumlahRider] = rider;
                    jumlahRider++;

                    System.out.println("\nData Rider berhasil ditambahkan.");
                    break;

                case 3:
                    if (jumlahRider == 0) {
                        System.out.println("\nBelum ada data rider.");
                        break;
                    }

                    System.out.println("\n===== PENDAFTARAN EVENT =====");

                    for (int i = 0; i < jumlahRider; i++) {
                        System.out.println((i + 1) + ". "
                                + daftarRider[i].getNoRider()
                                + " - "
                                + daftarRider[i].getNamaRider());
                    }

                    int pilihRider;
                        try {
                            System.out.print("Pilih Rider : ");
                            pilihRider = input.nextInt();
                            input.nextLine();

                            if (pilihRider < 1 || pilihRider > jumlahRider) {
                                throw new Exception("Rider tidak ditemukan.");
                            }

                        } catch (Exception e) {
                            System.out.println("Error : " + e.getMessage());
                            break;
                        }

                    Rider riderPilih = daftarRider[pilihRider - 1];

                    if (riderPilih.isSudahDaftar()) {
                        System.out.println("\nRider sudah terdaftar!");
                        break;
                    }

                    System.out.println("\nKategori");
                    System.out.println("1. Fun Trail");
                    System.out.println("2. Extreme Trail");
                    System.out.print("Pilih : ");

                    int pilihKategori;
                        try {
                            pilihKategori = input.nextInt();
                            input.nextLine();

                            if (pilihKategori != 1 && pilihKategori != 2) {
                                throw new Exception("Kategori tidak tersedia.");
                            }

                        } catch (Exception e) {
                            System.out.println("Error : " + e.getMessage());
                            break;
                        }

                    Kategori kategori;

                    if (pilihKategori == 1) {
                        kategori = new FunTrail();
                    } else {
                        kategori = new ExtremeTrail();
                    }

                    System.out.println("\nStatus Pembayaran");
                    System.out.println("1. Lunas");
                    System.out.println("2. Belum Lunas");
                    System.out.print("Pilih : ");

                    int bayar;
                        try {
                            bayar = input.nextInt();
                            input.nextLine();

                            if (bayar != 1 && bayar != 2) {
                                throw new Exception("Status pembayaran tidak valid.");
                            }

                        } catch (Exception e) {
                            System.out.println("Error : " + e.getMessage());
                            break;
                        }

                    String status;

                    if (bayar == 1) {
                        status = "Lunas";
                    } else {
                        status = "Belum Lunas";
                    }

                    daftarPendaftaran[jumlahPendaftaran] =
                            new Pendaftaran(
                                    riderPilih,
                                    event,
                                    kategori,
                                    status);

                    jumlahPendaftaran++;

                    System.out.println("\nPendaftaran berhasil.");
                    break;

                case 4:

                    if (jumlahPendaftaran == 0) {
                        System.out.println("\nBelum ada peserta.");
                        break;
                    }

                    System.out.println("\n===== DAFTAR PESERTA =====");

                    for (int i = 0; i < jumlahPendaftaran; i++) {

                        daftarPendaftaran[i].tampilkanPendaftaran();

                    }

                    break;

                case 5:

                    System.out.println("\nTerima kasih telah menggunakan");
                    System.out.println("ALMATSAY 9 TRAIL ADVENTURE");

                    break;

                default:

                    System.out.println("\nMenu tidak tersedia.");

            }

        } while (pilihan != 5);

        input.close();

    }

}